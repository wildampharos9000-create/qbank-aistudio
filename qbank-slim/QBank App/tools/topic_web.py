#!/usr/bin/env python
"""Topic web: the study roadmap built from what each topic needs (2026-12-06).

Every reading pack lists the packs it builds on in a `needs:` property:

    needs:
      - "[[Limits and Continuity]]"
      - "[[Plane and Spherical Trigonometry]]"

(`needs: []` means it needs nothing in the vault.) Topics that have no pack yet are
listed in QBANK\\TOPIC WEB.md, one per line:

    - **First-Order ODEs** | Differential Equations | needs: [[Techniques of Integration]], [[Partial Differentiation]]

This program reads both and writes:
  READINGS\\Topic Web Roadmap.md     every topic by level (level 0 needs nothing; a topic's
                                     level is one more than the highest level it needs),
                                     with what it needs and whether a pack exists, and the
                                     next topics to write
  QBank App\\topic-web\\order.json   written packs in roadmap order (build-data.js sorts
                                     the app's pack lists with it)

  py topic_web.py                     write both files and print a summary
  py topic_web.py --check             print the summary only
  py topic_web.py --set-needs F.json  write `needs:` into packs from {"Pack title": ["Needed title", ...]}

Names are matched without case and without old ladder codes, so a need can name a
pack that still carries its code. Writes nothing else; changes no note except with
--set-needs.
"""
import json
import re
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
APP = HERE.parent
QBANK = APP.parent
ROOT = QBANK.parent
VAULT = ROOT / "READINGS"
PLANNED = QBANK / "TOPIC WEB.md"
OUT_MD = VAULT / "Topic Web Roadmap.md"
OUT_JSON = APP / "topic-web" / "order.json"

CODE = re.compile(r"^[MPD]\d+[A-Z]?\.\d+ ")
GROUPS = {"MESL": "MESL", "PIPE": "PIPE", "MD": "MDSP", "MDSP": "MDSP"}


def key(name):
    return CODE.sub("", name.strip()).replace(":", "-").lower()


def split_fm(text):
    m = re.match(r"---\r?\n(.*?)\r?\n---\r?\n?", text, re.S)
    return (m.group(1), m.end()) if m else ("", 0)


def fm_value(fm, name):
    m = re.search(r"^" + name + r":\s*(.*)$", fm, re.M)
    return m.group(1).strip().strip('"') if m else ""


def fm_needs(fm):
    """list of names, or None when the note has no needs: property."""
    m = re.search(r"^needs:[ \t]*(.*)$", fm, re.M)
    if not m:
        return None
    inline = m.group(1).strip()
    if inline:
        return re.findall(r"\[\[([^\]|#]+)", inline)
    items = []
    for line in fm[m.end():].splitlines()[1:] if fm[m.end():].startswith("\n") else fm[m.end():].splitlines():
        if not re.match(r"^\s+-", line):
            if line.strip():
                break
            continue
        items += re.findall(r"\[\[([^\]|#]+)", line)
    return items


def group_of(fm):
    g = fm_value(fm, "board-subject")
    if g in GROUPS:
        return GROUPS[g]
    area = fm_value(fm, "area")
    for word, g in (("Power", "PIPE"), ("Machine Design", "MDSP"), ("Mathematics", "MESL")):
        if area.startswith(word):
            return g
    return "Other"


def scan():
    packs, course_group = [], {}
    for p in VAULT.rglob("*.md"):
        rel = p.relative_to(VAULT).parts
        if any(x.startswith((".", "_")) for x in rel):
            continue
        fm, _ = split_fm(p.read_text(encoding="utf-8", errors="ignore"))
        subj = fm_value(fm, "subject")
        if subj:
            course_group.setdefault(subj, group_of(fm))
        if fm_value(fm, "type") != "reading-pack" or re.search(r"\b(Day|Night)\b", p.stem, re.I):
            continue
        m = re.match(r"^[MPD]\d+[A-Z]?\.(\d+) ", p.stem)
        packs.append({"stem": p.stem, "title": CODE.sub("", p.stem), "course": subj or p.parent.name,
                      "group": group_of(fm), "needs": fm_needs(fm), "num": int(m.group(1)) if m else 0,
                      "written": True, "path": p})
    return packs, course_group


def read_planned(course_group):
    out = []
    if not PLANNED.exists():
        return out
    for line in PLANNED.read_text(encoding="utf-8").splitlines():
        m = re.match(r"^- \*\*(.+?)\*\*\s*\|\s*(.+?)\s*\|\s*needs:\s*(.*)$", line)
        if m:
            out.append({"stem": m.group(1), "title": m.group(1), "course": m.group(2),
                        "group": course_group.get(m.group(2), "Other"),
                        "needs": re.findall(r"\[\[([^\]|#]+)", m.group(3)), "num": 0,
                        "written": False, "path": None})
    return out


def build(nodes):
    by_key = {}
    for n in nodes:
        k = key(n["title"])
        if k in by_key and by_key[k]["written"] and not n["written"]:
            continue                      # a planned entry whose pack now exists
        by_key[k] = n
    placed = {k: n for k, n in by_key.items() if n["needs"] is not None}
    missing, level, cycle = [], {}, set()

    def lv(k, stack=()):
        if k in level:
            return level[k]
        if k in stack:
            cycle.update(stack[stack.index(k):])
            return 0
        best = 0
        for need in placed[k]["needs"]:
            nk = key(need)
            if nk not in placed:
                if nk not in by_key:
                    missing.append((placed[k]["title"], need))
                continue
            best = max(best, lv(nk, stack + (k,)) + 1)
        level[k] = best
        return best

    for k in placed:
        lv(k)
    order = sorted(placed, key=lambda k: (level[k], placed[k]["group"], placed[k]["course"],
                                          placed[k]["num"], placed[k]["title"].lower()))
    unplaced = [n for k, n in by_key.items() if n["needs"] is None]
    return by_key, placed, level, order, missing, cycle, unplaced


def link(n):
    return f"[[{n['stem']}]]" if n["written"] else n["title"]


def render(by_key, placed, level, order, missing, cycle, unplaced):
    nxt = [k for k in order if not placed[k]["written"]
           and all(key(x) in by_key and by_key[key(x)]["written"] for x in placed[k]["needs"])]
    L = ["---", "type: index", "generated: topic_web", "---", "", "# Topic Web Roadmap", "",
         "Every topic placed after the topics it needs. Built by `QBank App\\tools\\topic_web.py` "
         "from the `needs:` list in each reading pack and from `QBANK\\TOPIC WEB.md` (topics with "
         "no pack yet). Do not edit by hand: change a pack's `needs:` and run the program again.", "",
         "Level 0 needs nothing in the vault. A topic's level is one more than the highest level "
         "among the topics it needs, so anything on one level can be read once the levels above "
         "it are done. Board groups (MESL, PIPE, MDSP) are shown only for grouping.", ""]
    written = sum(1 for k in placed if placed[k]["written"])
    L += [f"Placed: {len(placed)} topics ({written} with a pack, {len(placed) - written} planned). "
          f"Packs not placed yet (no `needs:`): {len(unplaced)}.", ""]
    if nxt:
        L += ["## Next to write", "", "Planned topics whose needs all have packs:", ""]
        L += [f"- **{placed[k]['title']}** ({placed[k]['course']})" for k in nxt[:10]] + [""]
    cur = None
    for k in order:
        n = placed[k]
        if level[k] != cur:
            cur = level[k]
            L += [f"## Level {cur}", "", "| Topic | Course | Group | Needs | Pack |", "|---|---|---|---|---|"]
        needs = ", ".join(link(by_key[key(x)]) if key(x) in by_key else f"{x} (not found)"
                          for x in n["needs"]) or "nothing"
        L.append(f"| {link(n)} | {n['course']} | {n['group']} | {needs} | {'yes' if n['written'] else 'planned'} |")
        if k == order[-1] or level[order[order.index(k) + 1]] != cur:
            L.append("")
    if unplaced:
        L += ["## Not placed yet", "", "Packs with no `needs:` list yet, by course:", ""]
        by_c = {}
        for n in unplaced:
            by_c.setdefault(n["course"], []).append(n)
        for c in sorted(by_c):
            L.append(f"- **{c}**: " + ", ".join(link(n) for n in sorted(by_c[c], key=lambda n: (n["num"], n["title"]))))
        L.append("")
    if missing or cycle:
        L += ["## Problems", ""]
        L += [f"- {t} needs {x}, which is neither a pack nor a planned topic" for t, x in missing]
        L += [f"- Loop in needs: {placed[k]['title']}" for k in sorted(cycle)]
        L.append("")
    return "\n".join(L), nxt


def set_needs(path):
    want = json.loads(Path(path).read_text(encoding="utf-8"))
    packs, cg = scan()
    by_key = {key(n["title"]): n for n in packs}
    planned = {key(n["title"]): n for n in read_planned(cg)}
    bad = [t for t in want if key(t) not in by_key]
    bad += [f"{t} -> {x}" for t, xs in want.items() for x in xs if key(x) not in by_key and key(x) not in planned]
    if bad:
        print("Stopped, not found as a pack or planned topic:\n  " + "\n  ".join(bad))
        sys.exit(2)
    for t, xs in want.items():
        n = by_key[key(t)]
        names = [by_key[key(x)]["stem"] if key(x) in by_key else planned[key(x)]["title"] for x in xs]
        block = "needs: []" if not names else "needs:\n" + "\n".join(f'  - "[[{s}]]"' for s in names)
        text = n["path"].read_text(encoding="utf-8")
        fm, end = split_fm(text)
        if not end:
            print("  no front matter, skipped:", n["stem"])
            continue
        fm2 = re.sub(r"^needs:.*?(?=^\S|\Z)", "", fm + "\n", flags=re.M | re.S).rstrip("\n")
        nl = "\r\n" if "\r\n" in text[:end] else "\n"
        new = "---" + nl + (fm2 + "\n" + block).replace("\n", nl) + nl + "---" + nl + text[end:]
        n["path"].write_text(new, encoding="utf-8", newline="")
        print(f"  {n['stem']}: {len(names)} need(s)")


def main():
    if "--set-needs" in sys.argv:
        set_needs(sys.argv[sys.argv.index("--set-needs") + 1])
        return
    packs, cg = scan()
    res = build(packs + read_planned(cg))
    text, nxt = render(*res)
    by_key, placed, level, order, missing, cycle, unplaced = res
    if "--check" not in sys.argv:
        OUT_MD.write_text(text + "\n", encoding="utf-8")
        OUT_JSON.parent.mkdir(parents=True, exist_ok=True)
        OUT_JSON.write_text(json.dumps({"order": [placed[k]["stem"] for k in order if placed[k]["written"]]},
                                       indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"Placed {len(placed)} topics on {max(level.values()) + 1 if level else 0} levels; "
          f"unplaced packs {len(unplaced)}; missing needs {len(missing)}; loops {len(cycle)}; "
          f"next: {', '.join(placed[k]['title'] for k in nxt[:3]) or 'none'}")
    for t, x in missing:
        print(f"  missing: {t} needs {x}")


if __name__ == "__main__":
    main()
