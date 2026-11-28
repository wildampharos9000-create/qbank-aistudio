#!/usr/bin/env python
"""Markdown copy of a lesson drill, for Obsidian.

A lesson drill is `<id>.drill.json`: the app's Drill tab draws fresh numbers from it
every time. This program writes the paper version beside it, `<Title> - Drill.md`:
recall items as folded questions, and every numeric problem with ONE draw of the
numbers (the same engine rules as `QBank App\\web\\js\\drill.js`), its hint, its
worked steps and its answers in folded callouts.

  py drill_to_md.py "<id>.drill.json" [more.drill.json ...]
  py drill_to_md.py --all [--vault "<READINGS folder>"]     every drill (QBank App/study, and any left in the vault)
  py drill_to_md.py --all --check                          list copies missing or out of date

The draw is fixed by the item id, so running again gives the same numbers and an
unchanged copy. A note that exists and was not written by this program (no
`generated: drill_to_md` in its frontmatter) is never overwritten.
The note has `type: drill-set`: the app does not list it on the Review tab (the
interactive drill is already there); it is for reading and printing in Obsidian.
Exit code 1 when a problem could not draw numbers or a `{{...}}` is left over.
"""
import argparse
import json
import math
import random
import re
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
DEFAULT_VAULT = HERE.parents[3].parent / "READINGS"      # ...\Desktop\ME REVIEW\READINGS
STUDY = HERE.parents[2] / "study"                         # ...\QBank App\study: drills and their copies (2026-11-24)

FUNCS = {
    "sqrt": math.sqrt, "ln": math.log, "log": math.log10, "exp": math.exp, "abs": abs,
    "sin": math.sin, "cos": math.cos, "tan": math.tan, "asin": math.asin, "acos": math.acos,
    "atan": math.atan, "sind": lambda x: math.sin(math.radians(x)),
    "cosd": lambda x: math.cos(math.radians(x)), "tand": lambda x: math.tan(math.radians(x)),
    "min": min, "max": max, "round": lambda x, dp=0: math.floor(x * 10 ** dp + 0.5) / 10 ** dp,
}
GROUP_BOARD = {"Machine design": "MD", "Mathematics": "MESL", "Power and Industrial Plant Engineering": "PIPE",
               "Machine Design, Materials and Shop Practice": "MD",
               "Mathematics, Engineering Economics and Basic Engineering Sciences": "MESL"}


def calc(src, env):
    """The drill engine's formula language (+ - * / ^ ( ), functions, < > <= >=). None if it fails."""
    src = str(src)
    if not re.fullmatch(r"[\sA-Za-z0-9_.+\-*/^(),<>=]*", src):
        return None
    unknown = []

    def rename(m):
        name = m.group(0)
        if name in env:
            return "v_" + name            # drill names such as `del` are Python keywords
        if name in FUNCS or name == "pi":
            return name
        if re.fullmatch(r"[eE]\d*", name):        # exponent of a number: 1e3
            return name
        unknown.append(name)
        return name
    py = re.sub(r"(?<![\w.])[A-Za-z_]\w*", rename, src.replace("^", "**"))
    if unknown:
        return None
    try:
        v = eval(py, {"__builtins__": {}}, {**FUNCS, "pi": math.pi, **{"v_" + k: x for k, x in env.items()}})
    except Exception:
        return None
    v = float(v)
    return v if math.isfinite(v) else None


def draw(spec, rnd):
    if isinstance(spec, (int, float)):
        return spec
    if spec.get("pick"):
        return spec["pick"][int(rnd.random() * len(spec["pick"]))]
    step = spec.get("step", 1)
    n = int(math.floor((spec["max"] - spec["min"]) / step + 1e-9))
    return float("%.12g" % (spec["min"] + step * int(rnd.random() * (n + 1))))


def fmt_plain(v):
    s = "%.10g" % v
    return s


def fmt_dp(v, dp):
    return f"{v:,.{int(dp)}f}"


def fill(txt, env):
    if not isinstance(txt, str):
        return txt

    def sub(m):
        name, dp = m.group(1), m.group(2)
        if name not in env:
            return m.group(0)
        return fmt_dp(env[name], dp) if dp is not None else fmt_plain(env[name])
    return re.sub(r"\{\{\s*([A-Za-z_]\w*)\s*(?::\s*(\d+))?\s*\}\}", sub, txt)


def instantiate(item, rnd):
    """(env, ok). Items without vars use their fixed numbers."""
    if not item.get("vars"):
        return {}, True
    for _ in range(200):
        env = {k: draw(v, rnd) for k, v in item["vars"].items()}
        ok = True
        for k, f in (item.get("calc") or {}).items():
            env[k] = calc(f, env)
            if env[k] is None:
                ok = False
        for c in item.get("ensure") or []:
            r = calc(c, env) if ok else None
            if not (r is not None and r > 0):
                ok = False
        if ok:
            return env, True
    return {}, False


def answer_text(a, env):
    v = a.get("value")
    if isinstance(v, str):
        v = calc(v, env)
    if v is None:
        return None
    if a.get("int"):
        shown = str(int(round(v)))
    else:
        dp = a.get("dp")
        if dp is None:
            shown = fmt_plain(v)
        else:
            if v:
                dp = min(8, max(dp, 3 - math.floor(math.log10(abs(v)))))
            shown = fmt_dp(v, dp)
    label = a.get("label") or ""
    unit = (" " + a["unit"]) if a.get("unit") else ""
    return (f"${label} = {shown}$" if label else shown) + unit


def quote(text):
    return "\n".join(("> " + ln) if ln.strip() else ">" for ln in str(text).split("\n"))


def render(d, area, semester=""):
    problems = []
    out = []
    board = GROUP_BOARD.get(area, "")
    fm = ["---", "type: drill-set", "generated: drill_to_md", f"drill: {d['id']}",
          f"area: {area}" if area else None, f"subject: {d.get('subject', '')}",
          f"semester: {semester}" if semester else None,
          f"topic: \"{d.get('lesson', d.get('title', ''))}\"",
          f"companion: \"[[{d['reviewer']}]]\"" if d.get("reviewer") else None,
          f"board-subject: {board}" if board else None,
          "tags:", "  - drill", "---"]
    out += [ln for ln in fm if ln is not None]
    out.append(f"# {d['title']} - Drill")
    out.append("")
    out.append("> [!abstract] How to use this")
    out.append("> - Open the question folds only after you have written your own answer.")
    out.append("> - Recall items: write the formula or the sentence first, then check.")
    out.append("> - Problems: one set of numbers is printed here. The Drill tab of the app draws new numbers each time; use it to practise.")
    if d.get("reviewer"):
        out.append(f"> - Read first: [[{d['reviewer']}]].")
    for sec in d["sections"]:
        out += ["", f"## {sec['title']}", ""]
        for it in sec["items"]:
            if it["type"] == "recall":
                out.append(f"> [!question]- {it['id']}. {it['ask']}")
                out.append(quote(it["reveal"]))
                out.append("")
                continue
            env, ok = instantiate(it, random.Random(f"{d['id']}/{it['id']}"))
            if not ok:
                problems.append(f"{it['id']}: could not draw numbers")
                continue
            out.append(f"### {it['id']}" + (f". {it['title']}" if it.get("title") else ""))
            out.append("")
            out.append(fill(it.get("stem", ""), env))
            if it.get("given"):
                out += ["", fill(it["given"], env)]
            out.append("")
            for n, pt in enumerate(it.get("parts") or [], 1):
                body = []
                if pt.get("hint"):
                    body.append("**Hint**\n\n" + fill(pt["hint"], env))
                if pt.get("work"):
                    body.append("**Work**\n\n" + fill(pt["work"], env))
                ans = [answer_text(a, env) for a in pt.get("answers") or []]
                if any(a is None for a in ans):
                    problems.append(f"{it['id']} part {n}: an answer did not work out")
                    ans = [a for a in ans if a]
                if ans:
                    body.append("**Answer:** " + "; ".join(ans))
                out.append(f"> [!question]- Part {n}. {fill(pt.get('ask', ''), env)}")
                out.append(quote("\n\n".join(body)))
                out.append("")
    text = "\n".join(out).rstrip() + "\n"
    if "{{" in text:
        problems.append("a {{...}} is left in the text")
    return text, problems


def target_of(json_path, d):
    name = re.sub(r'[\\/:*?"<>|]', "-", d["title"]) + " - Drill.md"
    return json_path.with_name(name)


def vault_course(json_path, vault):
    """(group name, course folder) in the vault for a drill file. Drills kept in
    QBank App/study/<course> (since 2026-11-24) are matched to the vault course of the same name."""
    try:
        parts = json_path.relative_to(vault).parts
        return (parts[0], vault / parts[0] / parts[1]) if len(parts) >= 3 else ("", None)
    except ValueError:
        pass
    hits = sorted(vault.glob("*/" + json_path.parent.name))
    return (hits[0].parent.name, hits[0]) if hits else ("", None)


def semester_of(json_path, vault):
    """Year and semester of the drill's course, from the course folder's notes (READINGS layout, 2026-11-24)."""
    course = vault_course(json_path, vault)[1]
    if course is None:
        return ""
    for note in sorted(course.glob("*.md")):
        m = re.search(r'^semester:[ \t]*"?([^"\r\n]+)', note.read_text(encoding="utf-8", errors="ignore")[:1500], re.M)
        if m:
            return m.group(1).strip()
    return ""


def area_of(json_path, vault):
    return vault_course(json_path, vault)[0]


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("files", nargs="*")
    ap.add_argument("--all", action="store_true")
    ap.add_argument("--vault", default=str(DEFAULT_VAULT))
    ap.add_argument("--check", action="store_true", help="only report copies that are missing or out of date")
    a = ap.parse_args()
    vault = Path(a.vault)
    files = [Path(f) for f in a.files]
    if a.all:
        files += sorted(STUDY.rglob("*.drill.json")) + sorted(vault.rglob("*.drill.json"))
    if not files:
        ap.error("give a .drill.json file or --all")
    bad = 0
    stats = {"written": 0, "same": 0, "skipped": 0, "stale": 0, "missing": 0}
    for jp in files:
        d = json.loads(jp.read_text(encoding="utf-8"))
        text, problems = render(d, area_of(jp.resolve(), vault.resolve()), semester_of(jp.resolve(), vault.resolve()))
        tp = target_of(jp, d)
        for p in problems:
            print(f"  PROBLEM {jp.name}: {p}")
        bad += bool(problems)
        old = tp.read_text(encoding="utf-8") if tp.exists() else None
        if old is not None and "generated: drill_to_md" not in old[:600]:
            print(f"  skipped (a note by hand is there): {tp.name}")
            stats["skipped"] += 1
            continue
        if a.check:
            if old is None:
                stats["missing"] += 1
                print(f"  missing: {tp.name}")
            elif old.replace("\r\n", "\n") != text:
                stats["stale"] += 1
                print(f"  out of date: {tp.name}")
            else:
                stats["same"] += 1
            continue
        if old is not None and old.replace("\r\n", "\n") == text:
            stats["same"] += 1
            continue
        tp.write_text(text, encoding="utf-8", newline="\n")
        stats["written"] += 1
        print(f"  wrote {tp.name}")
    print("Drill copies: " + ", ".join(f"{k} {v}" for k, v in stats.items() if v) + (f"; {bad} with problems" if bad else ""))
    sys.exit(1 if bad else 0)


if __name__ == "__main__":
    main()
