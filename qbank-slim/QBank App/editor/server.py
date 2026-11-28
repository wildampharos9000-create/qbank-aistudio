#!/usr/bin/env python3
"""QBank Editor - a desktop editor for MASTER Question Bank.xlsx.

Every save goes straight into the workbook. The editor never holds the only copy of a
change: each edit is first appended to editor/edit-journal.jsonl, then written into the
workbook by a background saver a couple of seconds later. If the workbook cannot be
written (Excel has it open), the change waits in the journal and is written as soon as
the file is free; if the editor is closed before that, the next start writes it.

    python server.py                 # find the workbook two folders up, open the window
    python server.py --root PATH     # PATH = the folder holding MASTER Question Bank.xlsx
    python server.py --no-window     # serve only (http://127.0.0.1:<port>/)

Only the standard library and openpyxl are needed.
"""
import argparse
import json
import os
import re
import shutil
import subprocess
import sys
import threading
import time
import traceback
import urllib.request
import zipfile
from datetime import datetime
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.parse import parse_qs, urlparse

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

import openpyxl  # noqa: E402
from openpyxl.styles import Alignment  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)                       # QBank App
MASTER_NAME = "MASTER Question Bank.xlsx"
SHEET = "Questions"
OUTLINE_NAME = "TOPIC OUTLINE.md"
WRAP = Alignment(wrap_text=True, vertical="top")

# Columns the editor may change. CardID, No., Group, Sheet and Orig Q# identify the card
# and where it came from; the app's progress is keyed on CardID, so they stay fixed.
EDITABLE = ["Question", "A", "B", "C", "D", "Answer", "Answer text", "Type",
            "Subject Area", "Topic", "Subtopic", "Flag", "MY NOTES", "Status",
            "Basis", "Correction", "Source"]
STATUSES = ["CONFIRMED", "UNCHECKED", "UNKNOWN"]
WARNINGS = ["KEY WRONG AS PRINTED", "KEY DISPUTED", "SOURCE DEFECTIVE", "STEM DAMAGED",
            "STEM VALUE WRONG", "SOURCES DISAGREE", "DUPLICATE OPTION IN SOURCE"]
TYPES = ["Theory", "Problem solving", "Direct answer"]

# phone app field names -> workbook columns (for importing edits made on the phone)
APP_FIELD = {"q": "Question", "A": "A", "B": "B", "C": "C", "D": "D", "answer": "Answer",
             "answerText": "Answer text", "type": "Type", "subjectArea": "Subject Area",
             "topic": "Topic", "subtopic": "Subtopic", "source": "Source", "flag": "Flag",
             "myNotes": "MY NOTES", "status": "Status", "basis": "Basis",
             "correction": "Correction"}


def s(v):
    """Cell value as the editor sees it: text, never None."""
    if v is None:
        return ""
    if isinstance(v, float) and v.is_integer():
        return str(int(v))
    return str(v)


def now_iso():
    return datetime.now().isoformat(timespec="seconds")


# ======================================================================================
#  The workbook
# ======================================================================================
class Book:
    def __init__(self, root):
        self.root = root
        self.path = os.path.join(root, MASTER_NAME)
        self.outline_path = os.path.join(root, OUTLINE_NAME)
        self.journal_path = os.path.join(HERE, "edit-journal.jsonl")
        self.state_path = os.path.join(HERE, "journal-state.json")
        self.backup_dir = os.path.join(APP, "backups")
        self.lock = threading.RLock()          # guards cache, pending, journal
        self.save_lock = threading.Lock()      # one save at a time
        self.wb = None
        self.ws = None
        self.headers = []
        self.col = {}
        self.cards = {}                        # CardID -> {header: text}
        self.order = []                        # CardIDs in sheet order
        self.rowof = {}                        # CardID -> sheet row
        self.pending = []                      # journal entries not yet in the file
        self.seq = 0
        self.version = 0                       # bumps when the cache is reloaded from disk
        self.mtime = None
        self.last_saved = None
        self.error = ""
        self.notice = ""
        self.backed_up = False
        self.dirty_since = None
        self.saving = False
        self.recent = []                       # (time written, entry) for clobber checks
        self.loading = False

    # ---------- load ----------
    def load(self):
        self.loading = True
        try:
            m = os.path.getmtime(self.path)
            wb = openpyxl.load_workbook(self.path)
            ws = wb[SHEET]
            headers = [s(c.value) for c in ws[1]]
            col = {h: i + 1 for i, h in enumerate(headers) if h}
            missing = [h for h in ["CardID"] + EDITABLE if h not in col]
            if missing:
                raise RuntimeError("The Questions sheet has no column " + ", ".join(missing))
            cards, order, rowof = {}, [], {}
            for r, row in enumerate(ws.iter_rows(min_row=2, values_only=True), start=2):
                cid = s(row[col["CardID"] - 1]).strip()
                if not cid:
                    continue
                cards[cid] = {h: s(row[i]) for i, h in enumerate(headers) if h}
                order.append(cid)
                rowof[cid] = r
            with self.lock:
                self.wb, self.ws, self.headers, self.col = wb, ws, headers, col
                self.cards, self.order, self.rowof = cards, order, rowof
                self.mtime = m
                self.version += 1
        finally:
            self.loading = False

    # ---------- journal ----------
    def _journal_append(self, entry):
        with open(self.journal_path, "a", encoding="utf-8") as f:
            f.write(json.dumps(entry, ensure_ascii=False) + "\n")

    def journal(self, card_id=None, limit=300):
        if not os.path.exists(self.journal_path):
            return []
        out = []
        with open(self.journal_path, encoding="utf-8") as f:
            for line in f:
                try:
                    e = json.loads(line)
                except ValueError:
                    continue
                if card_id and e.get("id") != card_id:
                    continue
                out.append(e)
        return out[-limit:]

    def _flushed_seq(self):
        try:
            return json.load(open(self.state_path, encoding="utf-8")).get("flushed", 0)
        except (OSError, ValueError):
            return 0

    def _set_flushed(self, seq):
        tmp = self.state_path + ".tmp"
        with open(tmp, "w", encoding="utf-8") as f:
            json.dump({"flushed": seq, "at": now_iso()}, f)
        os.replace(tmp, self.state_path)

    def recover(self):
        """Re-queue journal entries that never reached the workbook (editor closed early)."""
        entries = self.journal(limit=10 ** 9)
        self.seq = max([e.get("seq", 0) for e in entries] + [0])
        done = self._flushed_seq()
        redo, skipped = [], 0
        for e in entries:
            if e.get("seq", 0) <= done:
                continue
            card = self.cards.get(e["id"])
            if not card:
                skipped += 1
                continue
            ok = True
            for h, (old, new) in e["changes"].items():
                if card.get(h, "") not in (old, new):
                    ok = False
            if not ok:
                skipped += 1
                continue
            for h, (old, new) in e["changes"].items():
                card[h] = new
            redo.append(e)
        if redo:
            self.pending.extend(redo)
            self.dirty_since = time.time()
            self.notice = ("%d change(s) from the last session had not reached the workbook "
                           "and are being written now." % len(redo))
        if skipped:
            self.notice += (" %d unsaved change(s) from the last session were skipped because "
                            "the workbook has changed since." % skipped)

    # ---------- edits ----------
    def apply(self, card_id, changes, expect=None, why=""):
        """changes {header: new text}; expect {header: text the editor showed}.
        Returns (entry, conflicts). Nothing is written when there is a conflict."""
        with self.lock:
            card = self.cards.get(card_id)
            if card is None:
                raise KeyError("No card " + card_id)
            for h in changes:
                if h not in EDITABLE:
                    raise ValueError("Column '%s' cannot be edited" % h)
            conflicts = {}
            for h, was in (expect or {}).items():
                if card.get(h, "") != (was or ""):
                    conflicts[h] = card.get(h, "")
            if conflicts:
                return None, conflicts
            diff = {}
            for h, new in changes.items():
                new = clean_value(h, new)
                old = card.get(h, "")
                if new != old:
                    diff[h] = [old, new]
            if not diff:
                return None, {}
            self.seq += 1
            entry = {"seq": self.seq, "at": now_iso(), "id": card_id, "changes": diff}
            if why:
                entry["why"] = why
            self._journal_append(entry)
            for h, (old, new) in diff.items():
                card[h] = new
            self.pending.append(entry)
            if self.dirty_since is None:
                self.dirty_since = time.time()
            return entry, {}

    def undo(self, seq):
        entry = next((e for e in self.journal(limit=10 ** 9) if e.get("seq") == seq), None)
        if not entry:
            raise KeyError("No change #%s" % seq)
        back = {h: old for h, (old, new) in entry["changes"].items()}
        expect = {h: new for h, (old, new) in entry["changes"].items()}
        return self.apply(entry["id"], back, expect, why="undo of change #%d" % seq)

    # ---------- saving ----------
    def save_pending(self):
        """Write queued edits into the workbook file. Safe to call repeatedly."""
        with self.save_lock:
            with self.lock:
                batch = list(self.pending)
            if not batch:
                return True
            self.saving = True
            try:
                if os.path.getmtime(self.path) != self.mtime:
                    self._reload_under_pending(batch)
                with self.lock:
                    for e in batch:
                        r = self.rowof[e["id"]]
                        for h, (old, new) in e["changes"].items():
                            c = self.ws.cell(r, self.col[h])
                            c.value = new if new != "" else None
                            if new and ("\n" in new or len(new) > 60):
                                c.alignment = WRAP
                if not self.backed_up:
                    os.makedirs(self.backup_dir, exist_ok=True)
                    stamp = datetime.now().strftime("%Y%m%d-%H%M%S")
                    shutil.copy2(self.path, os.path.join(
                        self.backup_dir, "master-pre-editor-%s.xlsx" % stamp))
                    self.backed_up = True
                tmp = os.path.join(self.root, "~qbank-editor-saving.xlsx")
                self.wb.save(tmp)
                os.replace(tmp, self.path)
                with self.lock:
                    self.mtime = os.path.getmtime(self.path)
                    done = {e["seq"] for e in batch}
                    t_now = time.time()
                    self.recent = [x for x in self.recent if t_now - x[0] < 900] + [(t_now, e) for e in batch]
                    self.pending = [e for e in self.pending if e["seq"] not in done]
                    if not self.pending:
                        self.dirty_since = None
                    self.last_saved = now_iso()
                    self.error = ""
                self._set_flushed(max(done) if not self.pending
                                  else min(e["seq"] for e in self.pending) - 1)
                return True
            except PermissionError:
                self.error = ("The workbook is open in another program (probably Excel). "
                              "Close it there; your changes are kept and will be written "
                              "the moment it is free.")
                try:
                    os.remove(os.path.join(self.root, "~qbank-editor-saving.xlsx"))
                except OSError:
                    pass
                return False
            except Exception as ex:  # keep the editor alive; the journal still has the edit
                self.error = "Could not write the workbook: %s" % ex
                traceback.print_exc()
                return False
            finally:
                self.saving = False

    def _reload_under_pending(self, batch):
        """The file changed on disk (another tool wrote it). Reload it, then lay the
        unsaved edits back on top. An edit whose cell has also changed on disk keeps the
        editor's value, and the clash is reported."""
        self.load()
        clashes = []
        with self.lock:
            for e in list(self.pending):
                card = self.cards.get(e["id"])
                if card is None:
                    clashes.append(e["id"] + " (no longer in the workbook)")
                    continue
                for h, (old, new) in e["changes"].items():
                    if card.get(h, "") not in (old, new):
                        clashes.append("%s / %s" % (e["id"], h))
                    card[h] = new
        if clashes:
            self.notice = ("The workbook was changed by another program while you were "
                           "editing. Your edits were kept, overriding these cells: "
                           + "; ".join(clashes[:8]) + ("..." if len(clashes) > 8 else ""))
        else:
            self.notice = "The workbook was changed by another program; reloaded it."
        self._restore_clobbered()

    def _restore_clobbered(self):
        """Another program that loaded the workbook before our save and wrote it after
        silently undoes our edit. Spot that (the cell is back to exactly its old value,
        within a few minutes of our write) and write the edit again."""
        latest = {}                            # only the newest write to a cell counts
        with self.lock:
            for t, e in self.recent:
                for h, (old, new) in e["changes"].items():
                    latest[(e["id"], h)] = (old, new, e)
            byentry = {}
            for (cid, h), (old, new, e) in latest.items():
                card = self.cards.get(cid)
                if card is not None and old != new and card.get(h, "") == old:
                    byentry.setdefault(e["seq"], (e, {}))[1][h] = new
            redo = list(byentry.values())
        n = 0
        for e, back in redo:
            entry, conflicts = self.apply(e["id"], back, why="written again: another program "
                                          "overwrote change #%d" % e["seq"])
            if entry:
                n += 1
        if n:
            self.notice = ("Another program wrote the workbook over %d of your recent edits; "
                           "they have been written again." % n)
        return n

    def _reapply_pending(self):
        """After a reload, edits made meanwhile must still show in the cache."""
        with self.lock:
            for e in self.pending:
                card = self.cards.get(e["id"])
                if card is not None:
                    for h, (old, new) in e["changes"].items():
                        card[h] = new

    def watch(self):
        """Background loop: write pending edits a moment after the last change, and pick
        up changes another program makes to the file while the editor is idle."""
        while True:
            time.sleep(1.0)
            try:
                with self.lock:
                    has_pending = bool(self.pending)
                    since = self.dirty_since
                if has_pending:
                    if since and time.time() - since >= 1.5:
                        if not self.save_pending():
                            time.sleep(4)
                    continue
                if self.mtime and os.path.exists(self.path) \
                        and os.path.getmtime(self.path) != self.mtime and not self.saving:
                    time.sleep(2)            # let the other program finish writing
                    self.load()
                    self._reapply_pending()
                    self.notice = "The workbook was changed by another program; reloaded it."
                    self._restore_clobbered()
            except Exception:
                traceback.print_exc()

    def status(self):
        with self.lock:
            return {"pending": len(self.pending), "saving": self.saving,
                    "lastSaved": self.last_saved, "error": self.error,
                    "notice": self.notice, "version": self.version,
                    "loading": self.loading}

    # ---------- taxonomy ----------
    def taxonomy(self):
        """Subject areas in curriculum order, each with its topics and subtopics: the
        outline's vocabulary merged with what the workbook actually uses, with counts."""
        areas, order = {}, []

        def area(name):
            if name not in areas:
                areas[name] = {"name": name, "count": 0, "inOutline": False, "topics": {}, "torder": []}
                order.append(name)
            return areas[name]

        def topic(a, name):
            if name not in a["topics"]:
                a["topics"][name] = {"name": name, "count": 0, "inOutline": False, "subs": {}, "sorder": []}
                a["torder"].append(name)
            return a["topics"][name]

        def sub(t, name):
            if name not in t["subs"]:
                t["subs"][name] = {"name": name, "count": 0, "inOutline": False}
                t["sorder"].append(name)
            return t["subs"][name]

        if os.path.exists(self.outline_path):
            a = t = None
            for raw in open(self.outline_path, encoding="utf-8"):
                line = re.sub(r"<!--.*?-->", "", raw).rstrip()
                m = re.match(r"^###\s+(.+?)\s*(?:\(\d+\))?\s*$", line)
                if m:
                    a = area(m.group(1).strip()); a["inOutline"] = True; t = None
                    continue
                if line.startswith("## "):
                    a = t = None
                    continue
                m = re.match(r"^-\s+\*\*(.+?)\*\*", line)
                if m and a:
                    t = topic(a, m.group(1).strip()); t["inOutline"] = True
                    continue
                m = re.match(r"^\s{2,}-\s+(.+?)\s*(?:\(\d+\))?\s*$", line)
                if m and t:
                    sub(t, m.group(1).strip())["inOutline"] = True
        with self.lock:
            for c in self.cards.values():
                an, tn, sn = c.get("Subject Area", "").strip(), c.get("Topic", "").strip(), c.get("Subtopic", "").strip()
                if not an:
                    continue
                a = area(an); a["count"] += 1
                if tn:
                    t = topic(a, tn); t["count"] += 1
                    if sn:
                        sub(t, sn)["count"] += 1
        out = []
        for an in order:
            a = areas[an]
            out.append({"name": a["name"], "count": a["count"], "inOutline": a["inOutline"],
                        "topics": [{"name": t["name"], "count": t["count"], "inOutline": t["inOutline"],
                                    "subs": [t["subs"][x] for x in t["sorder"]]}
                                   for t in (a["topics"][x] for x in a["torder"])]})
        return out


def clean_value(h, v):
    v = "" if v is None else str(v)
    v = v.replace("\r\n", "\n").replace("\r", "\n")
    if h not in ("Question", "MY NOTES", "Basis", "Correction", "Flag"):
        v = v.strip()
    else:
        v = v.rstrip()
    if h == "Answer":
        v = "".join(sorted(set(re.sub(r"[^A-D]", "", v.upper()))))
    if h == "Status":
        v = v.upper()
        if v and v not in STATUSES:
            raise ValueError("Status must be CONFIRMED, UNCHECKED or UNKNOWN")
    return v


# ======================================================================================
#  Phone imports
# ======================================================================================
def import_preview(book, payload):
    """Turn a file exported by the phone app into a list of proposed cell changes."""
    edits = (payload or {}).get("edits") or {}
    out = []
    for cid, rec in edits.items():
        card = book.cards.get(cid)
        if not isinstance(rec, dict):
            continue
        if "fields" in rec:                      # card edits made in the phone's editor
            for f, new in (rec.get("fields") or {}).items():
                h = APP_FIELD.get(f)
                if not h:
                    continue
                was = (rec.get("original") or {}).get(f, "")
                if h == "Status":
                    new, was = (new or "").upper(), (was or "").upper()
                out.append({"id": cid, "column": h, "new": s(new), "expect": s(was),
                            "current": card.get(h, "") if card else None, "mode": "replace"})
        else:                                    # notes exported for the spreadsheet
            for h, text in rec.items():
                text = s(text).strip()
                if h not in EDITABLE or not text:
                    continue
                cur = card.get(h, "") if card else None
                if cur is not None and text in cur:
                    continue                    # already there
                new = text if not cur else cur.rstrip() + "\n\n" + text
                out.append({"id": cid, "column": h, "new": new, "expect": cur or "",
                            "current": cur, "mode": "append" if cur else "replace",
                            "added": text})
    for c in out:
        if c["current"] is None:
            c["problem"] = "This card is not in the workbook."
        elif c["mode"] == "replace" and c["current"] != c["expect"] and c["current"] != c["new"]:
            c["problem"] = "The workbook has changed since this edit was made on the phone."
    return out


# ======================================================================================
#  Rebuilding the phone app's data
# ======================================================================================
NODE_VER = "v20.18.0"


class Rebuild:
    def __init__(self, book):
        self.book = book
        self.running = False
        self.log = []
        self.ok = None

    def say(self, msg):
        self.log.append(msg)
        print("[rebuild] " + msg, flush=True)

    def find_node(self):
        local = os.path.join(APP, "buildtools", "node", "node.exe")
        if os.path.exists(local):
            return local
        n = shutil.which("node")
        if n:
            return n
        if os.name != "nt":
            return None
        self.say("Node.js not found - downloading a private copy into buildtools (about 30 MB, once).")
        url = "https://nodejs.org/dist/%s/node-%s-win-x64.zip" % (NODE_VER, NODE_VER)
        dest = os.path.join(APP, "buildtools")
        os.makedirs(dest, exist_ok=True)
        zpath = os.path.join(dest, "node.zip")
        urllib.request.urlretrieve(url, zpath)
        with zipfile.ZipFile(zpath) as z:
            z.extractall(dest)
        os.remove(zpath)
        os.replace(os.path.join(dest, "node-%s-win-x64" % NODE_VER), os.path.join(dest, "node"))
        return local

    def run(self):
        self.running, self.ok, self.log = True, None, []
        try:
            self.say("Writing any unsaved edits into the workbook...")
            for _ in range(30):
                if self.book.save_pending() and not self.book.pending:
                    break
                time.sleep(2)
            if self.book.pending:
                raise RuntimeError("Edits could not be written to the workbook: " + self.book.error)
            self.say("Registering new topics and subtopics in TOPIC OUTLINE.md...")
            r = subprocess.run([sys.executable, os.path.join(APP, "tools", "outline_sync.py"),
                                "--folder", self.book.root, "--write"],
                               capture_output=True, text=True, cwd=os.path.join(APP, "tools"))
            for line in (r.stdout or "").strip().splitlines()[-6:]:
                self.say("    " + line)
            if r.returncode != 0:
                raise RuntimeError("outline_sync failed: " + (r.stderr or "")[-400:])
            node = self.find_node()
            if not node:
                raise RuntimeError("Node.js is needed to rebuild the app data and was not found.")
            self.say("Building the app data from the workbook...")
            env = dict(os.environ, NODE_PATH=os.path.join(APP, "node_modules"))
            r = subprocess.run([node, os.path.join(APP, "tools", "build-data.js")],
                               capture_output=True, text=True, cwd=APP, env=env)
            for line in (r.stdout or "").strip().splitlines()[-6:]:
                self.say("    " + line)
            if r.returncode != 0:
                raise RuntimeError("build-data.js failed: " + (r.stderr or "")[-600:])
            assets = os.path.join(APP, "android", "app", "src", "main", "assets", "www", "data")
            if os.path.isdir(assets):
                for fn in os.listdir(os.path.join(APP, "web", "data")):
                    src = os.path.join(APP, "web", "data", fn)
                    if os.path.isfile(src):
                        shutil.copy2(src, os.path.join(assets, fn))
                self.say("Copied the new data into the Android project.")
            self.say("Done. Run BUILD-APK.bat (or press 'Build the APK') to put it on your phone.")
            self.ok = True
        except Exception as ex:
            self.say("FAILED: %s" % ex)
            self.ok = False
        finally:
            self.running = False


# ======================================================================================
#  HTTP
# ======================================================================================
class Handler(BaseHTTPRequestHandler):
    book = None
    rebuild = None
    last_seen = time.time()
    MIME = {".html": "text/html; charset=utf-8", ".js": "text/javascript; charset=utf-8",
            ".css": "text/css; charset=utf-8", ".svg": "image/svg+xml", ".ico": "image/x-icon",
            ".png": "image/png", ".json": "application/json"}

    def log_message(self, fmt, *args):  # quiet console
        pass

    def send_json(self, obj, code=200):
        body = json.dumps(obj, ensure_ascii=False).encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Cache-Control", "no-store")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def body(self):
        n = int(self.headers.get("Content-Length") or 0)
        return json.loads(self.rfile.read(n).decode("utf-8") or "{}") if n else {}

    def do_GET(self):
        Handler.last_seen = time.time()
        u = urlparse(self.path)
        q = parse_qs(u.query)
        b = self.book
        try:
            if u.path == "/api/cards":
                with b.lock:
                    hs = [h for h in b.headers if h]
                    rows = [[b.cards[c].get(h, "") for h in hs] for c in b.order]
                    # the built-in types first, then any type created in the editor
                    used = {b.cards[c].get("Type", "").strip() for c in b.order} - set(TYPES) - {""}
                    types = TYPES + sorted(used, key=str.lower)
                    return self.send_json({"headers": hs, "rows": rows, "version": b.version,
                                           "editable": EDITABLE, "statuses": STATUSES,
                                           "warnings": WARNINGS, "types": types,
                                           "workbook": b.path})
            if u.path == "/api/taxonomy":
                return self.send_json(b.taxonomy())
            if u.path == "/api/status":
                st = b.status()
                st["rebuild"] = {"running": self.rebuild.running, "ok": self.rebuild.ok,
                                 "log": self.rebuild.log[-40:]}
                return self.send_json(st)
            if u.path == "/api/history":
                cid = (q.get("id") or [None])[0]
                return self.send_json(b.journal(cid, limit=int((q.get("limit") or [300])[0])))
            return self.static(u.path)
        except Exception as ex:
            traceback.print_exc()
            return self.send_json({"error": str(ex)}, 500)

    def do_POST(self):
        Handler.last_seen = time.time()
        u = urlparse(self.path)
        b = self.book
        try:
            data = self.body()
            if u.path == "/api/save":
                results = []
                for item in data.get("items", []):
                    try:
                        entry, conflicts = b.apply(item["id"], item.get("changes", {}),
                                                   item.get("expect"), item.get("why", ""))
                        results.append({"id": item["id"], "entry": entry, "conflicts": conflicts})
                    except (KeyError, ValueError) as ex:
                        results.append({"id": item.get("id"), "error": str(ex)})
                return self.send_json({"results": results, "status": b.status()})
            if u.path == "/api/undo":
                entry, conflicts = b.undo(int(data["seq"]))
                return self.send_json({"entry": entry, "conflicts": conflicts})
            if u.path == "/api/import/preview":
                return self.send_json({"changes": import_preview(b, data)})
            if u.path == "/api/rebuild":
                if not self.rebuild.running:
                    threading.Thread(target=self.rebuild.run, daemon=True).start()
                return self.send_json({"started": True})
            if u.path == "/api/build-apk":
                bat = os.path.join(APP, "BUILD-APK.bat")
                if os.name == "nt" and os.path.exists(bat):
                    subprocess.Popen(["cmd", "/c", "start", "QBank APK build", bat], cwd=APP)
                    return self.send_json({"started": True})
                return self.send_json({"error": "BUILD-APK.bat can only be started on Windows."}, 400)
            if u.path == "/api/dismiss":
                b.notice = ""
                return self.send_json({"ok": True})
            if u.path == "/api/flush":
                ok = b.save_pending()
                return self.send_json({"ok": ok, "status": b.status()})
            return self.send_json({"error": "not found"}, 404)
        except Exception as ex:
            traceback.print_exc()
            return self.send_json({"error": str(ex)}, 500)

    def static(self, path):
        if path in ("", "/"):
            path = "/index.html"
        full = os.path.normpath(os.path.join(HERE, "ui", path.lstrip("/")))
        if not full.startswith(os.path.join(HERE, "ui")) or not os.path.isfile(full):
            self.send_response(404)
            self.end_headers()
            return
        with open(full, "rb") as f:
            data = f.read()
        self.send_response(200)
        self.send_header("Content-Type", self.MIME.get(os.path.splitext(full)[1], "application/octet-stream"))
        self.send_header("Cache-Control", "no-store")
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)


def find_browser():
    cands = []
    for base in (os.environ.get("ProgramFiles(x86)"), os.environ.get("ProgramFiles"),
                 os.environ.get("LOCALAPPDATA")):
        if base:
            cands += [os.path.join(base, "Microsoft", "Edge", "Application", "msedge.exe"),
                      os.path.join(base, "Google", "Chrome", "Application", "chrome.exe")]
    for c in cands:
        if os.path.exists(c):
            return c
    for n in ("msedge", "google-chrome", "chromium", "chrome"):
        p = shutil.which(n)
        if p:
            return p
    return None


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--root", default=os.path.dirname(APP))
    ap.add_argument("--port", type=int, default=8765)
    ap.add_argument("--no-window", action="store_true")
    args = ap.parse_args()

    # One editor at a time: if one is already running, just bring up a window on it.
    for port in range(args.port, args.port + 20):
        try:
            with urllib.request.urlopen("http://127.0.0.1:%d/api/status" % port, timeout=1) as r:
                if "pending" in json.loads(r.read().decode("utf-8")):
                    url = "http://127.0.0.1:%d/" % port
                    print("QBank Editor is already running at " + url)
                    br = find_browser()
                    if br and not args.no_window:
                        subprocess.Popen([br, "--app=" + url,
                                          "--user-data-dir=" + os.path.join(HERE, ".window-profile")])
                    return
        except Exception:
            continue

    book = Book(os.path.abspath(args.root))
    if not os.path.exists(book.path):
        print("Cannot find " + book.path)
        sys.exit(1)
    print("Loading " + book.path + " ...", flush=True)
    t = time.time()
    book.load()
    book.recover()
    print("Loaded %d cards in %.1fs" % (len(book.order), time.time() - t), flush=True)
    threading.Thread(target=book.watch, daemon=True).start()

    Handler.book = book
    Handler.rebuild = Rebuild(book)
    srv = None
    for port in range(args.port, args.port + 20):
        try:
            srv = ThreadingHTTPServer(("127.0.0.1", port), Handler)
            break
        except OSError:
            continue
    if not srv:
        print("No free port")
        sys.exit(1)
    url = "http://127.0.0.1:%d/" % srv.server_address[1]
    threading.Thread(target=srv.serve_forever, daemon=True).start()
    print("QBank Editor running at " + url, flush=True)

    win = None
    if not args.no_window:
        br = find_browser()
        if br:
            profile = os.path.join(HERE, ".window-profile")
            win = subprocess.Popen([br, "--app=" + url, "--user-data-dir=" + profile,
                                    "--no-first-run", "--no-default-browser-check",
                                    "--window-size=1500,950"])
        else:
            import webbrowser
            webbrowser.open(url)

    # Stay up while the window is open. With our own window we know when it closes;
    # otherwise stop after ten minutes without a request.
    try:
        while True:
            time.sleep(1)
            if win is not None and win.poll() is not None:
                time.sleep(3)                  # Edge may hand off and exit at once
                if time.time() - Handler.last_seen > 8:
                    break
                win = None
            if win is None and not args.no_window and time.time() - Handler.last_seen > 600:
                break
    except KeyboardInterrupt:
        pass
    print("Closing - writing any unsaved edits...", flush=True)
    for _ in range(20):
        if book.save_pending() and not book.pending:
            break
        print(book.error, flush=True)
        time.sleep(3)
    srv.shutdown()


if __name__ == "__main__":
    main()
