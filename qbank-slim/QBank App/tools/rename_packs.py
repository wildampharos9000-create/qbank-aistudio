#!/usr/bin/env python
"""Rename reading packs from ladder codes to plain topic names (topic web, 2026-12-06).

  py rename_packs.py "Calculus 1" "Thermodynamics 1"      dry run for these courses
  py rename_packs.py --all                                 dry run for every course
  py rename_packs.py ... --apply                           do it

For every course folder named (a folder under READINGS whose name is the course):
  <Code>.<n> <Title>.md        ->  <Title>.md
  <Code>.0 Course Overview.md  ->  <Course> Overview.md

Then, in every .md under READINGS and QBank App\\study and every .drill.json under
QBank App\\study:
  - wikilinks and embeds to an old name point to the new name ([[old]], [[old|x]],
    [[old#h]], [[folder/old|x]], ![[old]]);
  - a table row that starts "| <Code>.<n> | [[" gets the pack number <n> in that cell;
  - any other bare pack code (e.g. "P3A.1") becomes a link to the new name;
  - a drill's "reviewer" field naming an old pack gets the new name.

Before anything changes, every file that will be renamed or edited is copied to
Desktop\\ME REVIEW\\_Archive\\topic-web-rename-<time>\\ (same relative paths). Nothing
is deleted. Every rename is added to QBank App\\topic-web\\renames.json (old stem,
new stem, course), which build-data.js hands to the phone app so reading places and
pins move to the new names.

Stops without changing anything if a new name would clash with any other note in
the vault (names are compared without case, as Obsidian does).
"""
import json
import re
import shutil
import sys
from datetime import datetime
from pathlib import Path

HERE = Path(__file__).resolve().parent
APP = HERE.parent
ROOT = APP.parent.parent                          # ...\Desktop\ME REVIEW
VAULT = ROOT / "READINGS"
STUDY = APP / "study"
ARCHIVE = ROOT / "_Archive"
RENAMES = APP / "topic-web" / "renames.json"

CODED = re.compile(r"^([MPD]\d+[A-Z]?)\.(\d+) (.+)$")


def course_folders():
    """course name -> folder, for every folder that holds a coded note."""
    out = {}
    for p in VAULT.rglob("*.md"):
        if any(part.startswith((".", "_")) for part in p.relative_to(VAULT).parts):
            continue
        if CODED.match(p.stem):
            out.setdefault(p.parent.name, p.parent)
    return out


def plan(courses):
    rows = []
    for course, folder in courses.items():
        for p in sorted(folder.glob("*.md")):
            m = CODED.match(p.stem)
            if not m:
                continue
            code, n, title = m.group(1), int(m.group(2)), m.group(3)
            new = f"{course} Overview" if n == 0 and title == "Course Overview" else title
            rows.append({"old": p.stem, "new": new, "code": f"{code}.{n}", "n": n,
                         "course": course, "path": p})
    return rows


def clashes(rows):
    renamed = {r["path"].resolve() for r in rows}
    taken = {}
    for p in VAULT.rglob("*.md"):
        if ".obsidian" in p.parts or p.resolve() in renamed:
            continue
        taken.setdefault(p.stem.lower(), []).append(p)
    bad, seen = [], {}
    for r in rows:
        k = r["new"].lower()
        if k in taken:
            bad.append((r, taken[k][0]))
        if k in seen:
            bad.append((r, seen[k]["path"]))
        seen[k] = r
    return bad


def text_files():
    for top in (VAULT, STUDY):
        if not top.exists():
            continue
        for p in top.rglob("*"):
            if ".obsidian" in p.parts or not p.is_file():
                continue
            if p.suffix == ".md" or p.name.endswith(".drill.json"):
                yield p


def rewrite(text, rows, is_drill):
    by_old = {r["old"]: r for r in rows}
    by_code = {r["code"]: r for r in rows if r["n"] > 0}
    if is_drill:
        def fix_field(m):
            r = by_old.get(m.group(2))
            return m.group(1) + (r["new"] if r else m.group(2)) + '"'
        return re.sub(r'("reviewer"\s*:\s*")([^"]*)"', fix_field, text)

    # 1. wikilinks and embeds: [[ (folder/)old (|#]) ]]
    def fix_link(m):
        inner = m.group(1)
        target, sep, rest = re.match(r"([^|#\]]*)([|#]?)(.*)", inner, re.S).groups()
        folder, _, stem = target.rpartition("/")
        stem_clean = stem.replace("\\", "").strip()
        r = by_old.get(stem_clean)
        if not r:
            return m.group(0)
        new_target = (folder + "/" if folder else "") + r["new"]
        # keep an escaped pipe (tables) as it was
        tail = stem[len(stem.rstrip("\\")):] if stem.endswith("\\") else ""
        return "[[" + new_target + tail + sep + rest + "]]"
    text = re.sub(r"\[\[([^\]]+)\]\]", fix_link, text)

    if not by_code:
        return text
    codes = "|".join(re.escape(c) for c in sorted(by_code, key=len, reverse=True))

    # 2. table rows "| P3A.1 | [[...": the cell becomes the pack number
    text = re.sub(r"(?m)^\|\s*(" + codes + r")\s*\|(?=\s*\[\[)",
                  lambda m: f"| {by_code[m.group(1)]['n']} |", text)

    # 3. other bare codes, outside front matter, links and inline code, become links
    fm = re.match(r"---\r?\n.*?\r?\n---\r?\n", text, re.S)
    head, text = (fm.group(0), text[fm.end():]) if fm else ("", text)
    out, i = [head], 0
    for m in re.finditer(r"\[\[[^\]]*\]\]|`[^`\n]*`", text):
        out.append(_bare(text[i:m.start()], codes, by_code))
        out.append(m.group(0))
        i = m.end()
    out.append(_bare(text[i:], codes, by_code))
    return "".join(out)


def _bare(chunk, codes, by_code):
    return re.sub(r"(?<![\w.\[/\\])(" + codes + r")(?![\d\w])",
                  lambda m: "[[" + by_code[m.group(1)]["new"] + "]]", chunk)


def main():
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    apply = "--apply" in sys.argv
    folders = course_folders()
    if "--all" in sys.argv:
        chosen = folders
    else:
        missing = [a for a in args if a not in folders]
        if missing or not args:
            print("Courses with coded notes:", ", ".join(sorted(folders)))
            if missing:
                print("Not found (or already renamed):", ", ".join(missing))
            sys.exit(1)
        chosen = {a: folders[a] for a in args}

    rows = plan(chosen)
    for r in rows:
        print(f"  {r['course']:<28} {r['old']}  ->  {r['new']}")
    bad = clashes(rows)
    if bad:
        print("\nStopped: these new names clash with notes already in the vault:")
        for r, other in bad:
            print(f"  {r['new']}  (clashes with {other.relative_to(VAULT)})")
        sys.exit(2)

    edits = {}
    for p in text_files():
        if p.resolve() in {r["path"].resolve() for r in rows}:
            continue
        old = p.read_text(encoding="utf-8")
        new = rewrite(old, rows, p.name.endswith(".drill.json"))
        if new != old:
            edits[p] = new
    # the renamed files themselves may link to each other
    for r in rows:
        old = r["path"].read_text(encoding="utf-8")
        new = rewrite(old, rows, False)
        if new != old:
            edits[r["path"]] = new

    print(f"\n{len(rows)} files to rename; {len(edits)} files with links to update.")
    if not apply:
        for p in sorted(edits):
            print("  edit:", p.relative_to(ROOT))
        print("\nDry run. Add --apply to do it.")
        return

    stamp = datetime.now().strftime("%Y%m%d-%H%M%S")
    backup = ARCHIVE / f"topic-web-rename-{stamp}"
    for p in set(edits) | {r["path"] for r in rows}:
        dest = backup / p.relative_to(ROOT)
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(p, dest)
    for p, text in edits.items():
        p.write_text(text, encoding="utf-8")
    for r in rows:
        r["path"].rename(r["path"].with_name(r["new"] + ".md"))

    log = json.loads(RENAMES.read_text(encoding="utf-8")) if RENAMES.exists() else {"renames": []}
    for r in rows:
        log["renames"].append({"old": r["old"], "new": r["new"], "course": r["course"],
                               "date": stamp[:8]})
    RENAMES.parent.mkdir(parents=True, exist_ok=True)
    RENAMES.write_text(json.dumps(log, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"Done. Backup of every touched file: {backup}")
    print(f"Rename list: {RENAMES}")


if __name__ == "__main__":
    main()
