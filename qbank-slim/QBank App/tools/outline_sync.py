#!/usr/bin/env python3
"""Keep TOPIC OUTLINE.md in step with the workbook.

The outline is the closed vocabulary: the audit asks whether each card's Topic belongs to
its Subject Area, and it asks the outline. So a topic invented in the app has to be
registered here, or every card filed under it reads as a leak.

    python3 outline_sync.py                 # report what is missing, and refresh the counts
    python3 outline_sync.py --write         # rewrite the file

What it does, and does not do:
  * ADDS a topic or subtopic that the workbook uses and the outline lacks, under the right
    subject area, at the end of that area's list. New entries are marked so they can be
    reviewed and moved into the right order by hand.
  * REFRESHES the (n) counts on every line.
  * NEVER removes a course, topic or subtopic. An entry that has dropped to zero questions
    is kept and shown as (0) - the Differential Equations course sat at zero for months and
    deleting it would have quietly narrowed the vocabulary.
  * NEVER invents a subject area. A card whose Subject Area is not a course in the outline
    is reported and left alone: the course list is the curriculum, not something a tagging
    mistake gets to extend.
"""
import argparse
import collections
import os
import re
import shutil
import sys
from datetime import datetime

import openpyxl

MASTER = "MASTER Question Bank.xlsx"
OUTLINE = "TOPIC OUTLINE.md"
SHEET = "Questions"
NEW_MARK = "  <!-- added by outline_sync -->"


def read_outline(path):
    """-> (lines, structure) where structure is [(kind, semester, course, topic, sub, name, idx)]."""
    lines = open(path, encoding="utf-8").read().split("\n")
    struct, sem, course, topic, sub = [], None, None, None, None
    for k, ln in enumerate(lines):
        m = re.match(r"^##\s+(?!#)(.+?)\s*$", ln)
        if m:
            sem = m.group(1).strip(); course = topic = sub = None
            struct.append(("sem", sem, None, None, None, sem, k)); continue
        m = re.match(r"^###\s+(.+?)\s*(?:\((\d+)\))?\s*$", ln)
        if m:
            course = m.group(1).strip(); topic = sub = None
            struct.append(("course", sem, course, None, None, course, k)); continue
        m = re.match(r"^-\s+\*\*(.+?)\*\*", ln)
        if m and course:
            topic = m.group(1).strip(); sub = None
            struct.append(("topic", sem, course, topic, None, topic, k)); continue
        m = re.match(r"^ {2,6}-\s+(.+?)\s*(?:\((\d+)\))?\s*(?:<!--.*-->)?\s*$", ln)
        if m and topic:
            sub = m.group(1).strip()
            struct.append(("sub", sem, course, topic, sub, sub, k)); continue
        m = re.match(r"^ {7,}-\s+(.+?)\s*(?:\((\d+)\))?\s*(?:<!--.*-->)?\s*$", ln)
        if m and sub:
            struct.append(("subsub", sem, course, topic, sub, m.group(1).strip(), k))
    return lines, struct


def bank_counts(xl):
    """Return (subsub_counts, sub_counts, topic_counts, course_counts, total_q) with unique cards per parent."""
    ws = openpyxl.load_workbook(xl, read_only=True, data_only=True)[SHEET]
    rows = ws.iter_rows(values_only=True)
    head = next(rows)
    i = {n: k for k, n in enumerate(head)}
    has_ss = "Sub-subtopic" in i
    c_ss = collections.Counter()
    c_sub = collections.Counter()
    c_top = collections.Counter()
    c_area = collections.Counter()
    total_q = 0
    for r in rows:
        if not r[i["Question"]]:
            continue
        total_q += 1
        area = str(r[i["Subject Area"]] or "").strip()
        topic = str(r[i["Topic"]] or "").strip()
        subs = [x.strip() for x in str(r[i["Subtopic"]] or "").split(";") if x.strip()] or [""]
        subsubs = [x.strip() for x in str(r[i["Sub-subtopic"]] or "").split(";") if x.strip()] if has_ss else []
        if area:
            c_area[area] += 1
        if area and topic:
            c_top[(area, topic)] += 1
        seen_sub = set()
        for sub in subs:
            if sub and sub not in seen_sub:
                seen_sub.add(sub)
                c_sub[(area, topic, sub)] += 1
            elif not sub:
                c_sub[(area, topic, "")] += 1
            seen_ss = set()
            for ss in subsubs:
                if ss not in seen_ss:
                    seen_ss.add(ss)
                    c_ss[(area, topic, sub, ss)] += 1
    return c_ss, c_sub, c_top, c_area, total_q


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--folder", default=".")
    ap.add_argument("--write", action="store_true")
    a = ap.parse_args()

    xl = os.path.join(a.folder, MASTER)
    ol = os.path.join(a.folder, OUTLINE)
    for p in (xl, ol):
        if not os.path.exists(p):
            sys.exit("FAIL: %r not found." % p)

    c_ss, c_sub, c_top, c_area, total_q = bank_counts(xl)
    lines, struct = read_outline(ol)

    have_courses = {c for k, s, c, t, sb, n, i in struct if k == "course"}
    have_topics = {(c, n) for k, s, c, t, sb, n, i in struct if k == "topic"}
    have_subs = {(c, t, n) for k, s, c, t, sb, n, i in struct if k == "sub"}
    have_subsubs = {(c, t, sb, n) for k, s, c, t, sb, n, i in struct if k == "subsub"}

    used_topics = {(a_, t) for (a_, t) in c_top if t}
    used_subs = {(a_, t, s_) for (a_, t, s_) in c_sub if s_}
    used_subsubs = {(a_, t, s_, ss_) for (a_, t, s_, ss_) in c_ss if s_ and ss_}
    used_areas = set(c_area)

    unknown_areas = sorted(used_areas - have_courses)
    new_topics = sorted(t for t in used_topics if t[0] in have_courses and t not in have_topics)
    new_subs = sorted(s for s in used_subs if (s[0], s[1]) in have_topics | set(new_topics)
                      and s not in have_subs)
    new_subsubs = sorted(ss for ss in used_subsubs
                         if (ss[0], ss[1], ss[2]) in have_subs | set(new_subs)
                         and ss not in have_subsubs)

    print("subject areas in the workbook that the outline does not define: %d" % len(unknown_areas))
    for x in unknown_areas:
        print("   !! %s  (cards filed here are invisible to the topic check)" % x)
    print("topics to add       : %d" % len(new_topics))
    for c, t in new_topics:
        print("   + %s > %s" % (c, t))
    print("subtopics to add    : %d" % len(new_subs))
    for c, t, s in new_subs:
        print("   + %s > %s > %s" % (c, t, s))
    print("sub-subtopics to add: %d" % len(new_subsubs))
    for c, t, s, ss in new_subsubs:
        print("   + %s > %s > %s > %s" % (c, t, s, ss))

    # ---- rebuild the file ----
    out = []
    idx_by_line = {i: (k, s, c, t, sb, n) for k, s, c, t, sb, n, i in struct}
    pending_subsub = collections.defaultdict(list) # (course, topic, sub) -> [names]
    for c, t, s, ss in new_subsubs:
        pending_subsub[(c, t, s)].append(ss)
    pending_sub = collections.defaultdict(list)    # (course, topic) -> [names]
    for c, t, s in new_subs:
        pending_sub[(c, t)].append(s)
    pending_topic = collections.defaultdict(list)  # course -> [names]
    for c, t in new_topics:
        pending_topic[c].append(t)

    def n_ss(c, t, s, ss):
        return c_ss[(c, t, s, ss)]

    def n_sub(c, t, s):
        return c_sub[(c, t, s)]

    def n_topic(c, t):
        return c_top[(c, t)]

    def n_course(c):
        return c_area[c]

    cur_course = cur_topic = cur_sub = None
    tot_c = len(have_courses)
    tot_t = len(have_topics) + len(new_topics)
    tot_s = len(have_subs) + len(new_subs)
    tot_ss = len(have_subsubs) + len(new_subsubs)

    for k, ln in enumerate(lines):
        if ln.startswith("**Totals:"):
            out.append("**Totals: %d subject areas / %d topics / %d subtopics / %d sub-subtopics / %d questions.**"
                       % (tot_c, tot_t, tot_s, tot_ss, total_q))
            continue
        info = idx_by_line.get(k)
        if info and info[0] == "course":
            if cur_course:
                out.extend(flush_sub(cur_course, cur_topic, cur_sub, pending_subsub, n_ss))
                out.extend(flush_topic(cur_course, cur_topic, pending_sub, pending_subsub, n_sub, n_ss))
                out.extend(flush_course(cur_course, pending_topic, pending_sub, pending_subsub, n_topic, n_sub, n_ss))
            cur_course = info[5]; cur_topic = cur_sub = None
            out.append("### %s  (%d)" % (cur_course, n_course(cur_course)))
            continue
        if info and info[0] == "topic":
            out.extend(flush_sub(cur_course, cur_topic, cur_sub, pending_subsub, n_ss))
            out.extend(flush_topic(cur_course, cur_topic, pending_sub, pending_subsub, n_sub, n_ss))
            cur_topic = info[5]; cur_sub = None
            out.append("- **%s** (%d)" % (cur_topic, n_topic(cur_course, cur_topic)))
            continue
        if info and info[0] == "sub":
            out.extend(flush_sub(cur_course, cur_topic, cur_sub, pending_subsub, n_ss))
            cur_sub = info[5]
            out.append("    - %s (%d)" % (cur_sub, n_sub(cur_course, cur_topic, cur_sub)))
            continue
        if info and info[0] == "subsub":
            out.append("        - %s (%d)" % (info[5], n_ss(cur_course, cur_topic, cur_sub, info[5])))
            continue
        if info and info[0] == "sem":
            out.extend(flush_sub(cur_course, cur_topic, cur_sub, pending_subsub, n_ss))
            out.extend(flush_topic(cur_course, cur_topic, pending_sub, pending_subsub, n_sub, n_ss))
            out.extend(flush_course(cur_course, pending_topic, pending_sub, pending_subsub, n_topic, n_sub, n_ss))
            cur_course = cur_topic = cur_sub = None
            out.append(ln)
            continue
        out.append(ln)
    out.extend(flush_sub(cur_course, cur_topic, cur_sub, pending_subsub, n_ss))
    out.extend(flush_topic(cur_course, cur_topic, pending_sub, pending_subsub, n_sub, n_ss))
    out.extend(flush_course(cur_course, pending_topic, pending_sub, pending_subsub, n_topic, n_sub, n_ss))

    text = "\n".join(out)
    if not a.write:
        print("\nDry run. Re-run with --write to rewrite %s." % OUTLINE)
        return
    with open(ol, encoding="utf-8") as f:
        if f.read() == text:                     # nothing new: no rewrite, no backup folder
            print("\n%s already holds every topic in the workbook; not rewritten." % OUTLINE)
            return
    stamp = datetime.now().strftime("%Y%m%d-%H%M%S")
    bak = os.path.join(a.folder, "QBank App", "backups", "outline-%s" % stamp)
    os.makedirs(bak, exist_ok=True)
    shutil.copy(ol, os.path.join(bak, OUTLINE))
    with open(ol + ".saving", "w", encoding="utf-8") as f:   # swap in whole, so a stopped sync never leaves half an outline
        f.write(text)
    os.replace(ol + ".saving", ol)
    print("\nRewrote %s. Backup: %s" % (OUTLINE, bak))


def flush_sub(course, topic, sub, pending_subsub, n_ss):
    """Sub-subtopics owed to the subtopic we are leaving."""
    if not course or not topic or not sub:
        return []
    owed = pending_subsub.pop((course, topic, sub), [])
    return ["        - %s (%d)%s" % (ss, n_ss(course, topic, sub, ss), NEW_MARK) for ss in owed]


def flush_topic(course, topic, pending_sub, pending_subsub, n_sub, n_ss):
    """Subtopics (and their sub-subtopics) owed to the topic we are leaving."""
    if not course or not topic:
        return []
    out = []
    for s in pending_sub.pop((course, topic), []):
        out.append("    - %s (%d)%s" % (s, n_sub(course, topic, s), NEW_MARK))
        for ss in pending_subsub.pop((course, topic, s), []):
            out.append("        - %s (%d)%s" % (ss, n_ss(course, topic, s, ss), NEW_MARK))
    return out


def flush_course(course, pending_topic, pending_sub, pending_subsub, n_topic, n_sub, n_ss):
    """Topics owed to the course we are leaving, with their subtopics and sub-subtopics."""
    if not course:
        return []
    out = []
    for t in pending_topic.pop(course, []):
        out.append("- **%s** (%d)%s" % (t, n_topic(course, t), NEW_MARK))
        for s in pending_sub.pop((course, t), []):
            out.append("    - %s (%d)%s" % (s, n_sub(course, t, s), NEW_MARK))
            for ss in pending_subsub.pop((course, t, s), []):
                out.append("        - %s (%d)%s" % (ss, n_ss(course, t, s, ss), NEW_MARK))
    return out


if __name__ == "__main__":
    main()
