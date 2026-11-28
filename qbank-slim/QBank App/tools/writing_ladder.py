#!/usr/bin/env python
"""Writing ladder: which course gets its reading packs next.

Reads the course order from QBANK\\TOPIC OUTLINE.md (1st Year 1st Semester up to
4th Year 2nd Semester, with each course's NEUST label and card count), counts the
reading packs and lesson drills the vault already holds for each course, and writes
QBANK\\_CONTEXT\\WRITING-LADDER.md. Writes nothing else; changes no note.

  py writing_ladder.py            write the ladder file and print a short summary
  py writing_ladder.py --print    print the summary only

A course counts as "has packs" when at least one note with `type: reading-pack`
names it in `subject:` (or sits in a folder named like it). Whether the packs
cover EVERY lesson of the course is not known to this program: it shows the pack
count and the topics of the outline, and the writer compares them with the
lesson sources.
"""
import json
import re
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
QBANK = HERE.parent.parent                      # ...\QBANK
ROOT = QBANK.parent                             # ...\Desktop\ME REVIEW
OUTLINE = QBANK / "TOPIC OUTLINE.md"
VAULT = ROOT / "READINGS"
STUDY = QBANK / "QBank App" / "study"     # reviewers and drills, outside the vault since 2026-11-24
LADDER = QBANK / "_CONTEXT" / "WRITING-LADDER.md"

# Old or alternate names a note's `subject:` may carry -> the outline's course name.
ALIASES = {
    "power plant engineering": "Power Plant Design with Renewable Energy",
    "physics 1": "Physics for Engineers",
    "physics 2": "Physics for Engineers",
    "physics for engineers 1": "Physics for Engineers",
    "physics for engineers 2": "Physics for Engineers",
    "advanced engineering mathematics": "Advanced Mathematics for ME",
    "air conditioning and ventilation": "Air-conditioning and Ventilation Systems",
    "materials science and engineering": "Materials Science and Engineering for ME",
    "instrumentation and control": "Control Engineering",
    "mechatronics": "Mechatronics Engineering",
    "me elective 2 mechatronics engineering": "Mechatronics Engineering",
    "me elective 1 energy engineering and management": "Renewable Energy and Energy Management",
}


def norm(s):
    return re.sub(r"[^a-z0-9]+", " ", s.lower()).strip()


def read_outline():
    """[(semester, course, cards, neust, [topics])] in curriculum order."""
    sem, rows, cur = "", [], None
    for line in OUTLINE.read_text(encoding="utf-8").splitlines():
        m = re.match(r"## (\d)\w\w Year - (\d)\w\w Semester", line)
        if m:
            sem = f"Year {m.group(1)}, semester {m.group(2)}"
            continue
        m = re.match(r"### (.+?)\s+\((\d[\d,]*)\)\s*$", line)
        if m and sem:
            cur = {"sem": sem, "course": m.group(1), "cards": int(m.group(2).replace(",", "")),
                   "neust": "", "topics": []}
            rows.append(cur)
            continue
        if cur is None:
            continue
        m = re.match(r"> NEUST: (.+)", line)
        if m and not cur["neust"]:
            cur["neust"] = re.sub(r"\s*\(.*$", "", m.group(1)).strip()
            continue
        m = re.match(r"- \*\*(.+?)\*\*\s+\((\d+)\)", line)
        if m:
            cur["topics"].append(m.group(1))
    return rows


def frontmatter(text):
    m = re.match(r"---\n(.*?)\n---", text.replace("\r\n", "\n"), re.S)
    if not m:
        return {}
    return {k: v.strip().strip('"') for k, v in re.findall(r"^([\w-]+):\s*(.*)$", m.group(1), re.M)}


def scan_vault(courses):
    """course name -> {'packs': n, 'reviewers': n, 'drills': n, 'drillmd': n}"""
    by_norm = {norm(c): c for c in courses}
    for a, c in ALIASES.items():
        by_norm.setdefault(a, c)
    tally = {c: {"packs": 0, "reviewers": 0, "drills": 0, "drillmd": 0} for c in courses}
    unplaced = []

    def course_of(subject, path, top=VAULT):
        c = by_norm.get(norm(subject))
        if c:
            return c
        for part in reversed(path.relative_to(top).parts[:-1]):
            c = by_norm.get(norm(part))
            if c:
                return c
        return None

    for top, p in [(t, q) for t in (VAULT, STUDY) if t.exists() for q in t.rglob("*")]:
        if p.suffix == ".md":
            fm = frontmatter(p.read_text(encoding="utf-8", errors="ignore"))
            kind = {"reading-pack": "packs", "reviewer": "reviewers", "drill-set": "drillmd"}.get(fm.get("type"))
            if fm.get("generated") == "drill_to_md":
                kind = "drillmd"
            if not kind or re.search(r"\b(Day|Night)\b", p.stem, re.I):
                continue
            c = course_of(fm.get("subject", ""), p, top)
            (tally[c].__setitem__(kind, tally[c][kind] + 1) if c else unplaced.append(p.name))
        elif p.name.endswith(".drill.json"):
            try:
                subj = json.loads(p.read_text(encoding="utf-8")).get("subject", "")
            except Exception:
                subj = ""
            c = course_of(subj, p, top)
            (tally[c].__setitem__("drills", tally[c]["drills"] + 1) if c else unplaced.append(p.name))
    return tally, unplaced


def main():
    rows = read_outline()
    tally, unplaced = scan_vault([r["course"] for r in rows])
    nxt = None
    lines = [
        "# Writing ladder",
        "",
        "Order of writing: reading packs, course by course, in the order of the curriculum "
        "(1st Year 1st Semester first). Reviewers wait until next semester. Rebuilt by "
        "`QBank App\\tools\\writing_ladder.py`; do not edit by hand.",
        "",
        "A course is **next** when it is the first one in this order with no reading pack at all "
        "and its lesson sources are on hand (ask `qbank-sorter` for the sources of that course). "
        "Courses with some packs may still lack lessons: compare the pack list with the lesson "
        "sources before moving on.",
        "",
        "| # | Semester | Course (NEUST name) | Bank cards | Packs | Lesson drills | Drill copies (.md) | Status |",
        "|---|---|---|---|---|---|---|---|",
    ]
    for i, r in enumerate(rows, 1):
        t = tally[r["course"]]
        if t["packs"] == 0 and nxt is None:
            nxt = r
            status = "**next**"
        elif t["packs"] == 0:
            status = "no pack yet"
        else:
            status = f"{t['packs']} pack(s) written"
        label = r["course"] + (f" ({r['neust']})" if r["neust"] and norm(r["neust"]) != norm(r["course"]) else "")
        lines.append(f"| {i} | {r['sem']} | {label} | {r['cards']} | {t['packs']} | {t['drills']} | "
                     f"{t['drillmd']} | {status} |")
    lines += ["", f"Written packs: {sum(t['packs'] for t in tally.values())}; "
              f"lesson drills: {sum(t['drills'] for t in tally.values())}; "
              f"reviewers (on hold): {sum(t['reviewers'] for t in tally.values())}."]
    if unplaced:
        lines += ["", "Notes whose subject names no outline course (not counted): " + ", ".join(sorted(set(unplaced))[:12])]
    if nxt:
        lines += ["", f"## Next course: {nxt['course']} ({nxt['sem']})", "",
                  "No pack exists for this course yet. Topics of the outline to cover:", ""]
        lines += [f"- {t}" for t in nxt["topics"]]
    text = "\n".join(lines) + "\n"
    if "--print" not in sys.argv:
        LADDER.write_text(text, encoding="utf-8")
    print(f"Courses: {len(rows)}; with packs: {sum(1 for r in rows if tally[r['course']]['packs'])}; "
          f"next: {nxt['course'] + ' (' + nxt['sem'] + ')' if nxt else 'none'}; "
          + ("not written (--print)" if "--print" in sys.argv else f"written: {LADDER}"))


if __name__ == "__main__":
    main()
