"""Put the files prepared in the cloud (QBANK\\_CONTEXT\\PC-PENDING) in their places on the PC.

While John's PC was away (from 2026-11-29), cloud threads made files that belong outside the Git
checkout: reading packs, figures and Course Overviews for READINGS, and a new AGENTS.md for the
workspace folder. They wait in _CONTEXT\\PC-PENDING\\ME REVIEW\\, laid out exactly as they go under
Desktop\\ME REVIEW\\. MANIFEST.json lists each file with its size and SHA-256.

What this does, file by file:
  - the target does not exist          -> copy it there (new file)
  - the target exists and is the same  -> nothing to do
  - the target exists and differs      -> move the old file to
        Desktop\\ME REVIEW\\_Archive\\PC-PENDING replaced <date>\\<same sub-path>
    then copy the new one in (nothing is ever deleted)
It also moves the dated Drive-only copies named under archive_after in MANIFEST.json
(AGENTS-2026-12-01.md and the like) to the same _Archive folder.
Then it writes _CONTEXT\\PC-PENDING\\APPLIED.md (what it did) and rebuilds WRITING-LADDER.md.
When APPLIED.md exists, running it again does nothing unless --again is given.

Usage (from anywhere; it finds the folders from its own place):
  py apply_pc_pending.py              check only: list what would happen, change nothing
  py apply_pc_pending.py --apply      do it
  py apply_pc_pending.py --apply --again   do it again even though APPLIED.md exists
  --root "<Desktop\\ME REVIEW>"        another workspace folder (for tests)
Run it by hand (or let an AI run it) before the first sync on the PC; see _CONTEXT\\PC-PENDING\\PC-PENDING-APPLY.md.
"""
import argparse
import datetime
import hashlib
import json
import os
import shutil
import subprocess
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
APP = os.path.dirname(HERE)                      # QBANK\QBank App
QBANK = os.path.dirname(APP)                     # QBANK
PENDING = os.path.join(QBANK, '_CONTEXT', 'PC-PENDING')
SOURCE = os.path.join(PENDING, 'ME REVIEW')
MANIFEST = os.path.join(PENDING, 'MANIFEST.json')
APPLIED = os.path.join(PENDING, 'APPLIED.md')


def sha256(path):
    h = hashlib.sha256()
    with open(path, 'rb') as f:
        for block in iter(lambda: f.read(1 << 20), b''):
            h.update(block)
    return h.hexdigest()


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--apply', action='store_true')
    ap.add_argument('--again', action='store_true')
    ap.add_argument('--root', default=os.path.dirname(QBANK))   # Desktop\ME REVIEW
    a = ap.parse_args()

    if not os.path.exists(MANIFEST):
        print('No PC-PENDING manifest; nothing to do.')
        return 0
    if os.path.exists(APPLIED) and not a.again:
        print('Already applied (see _CONTEXT\\PC-PENDING\\APPLIED.md). Use --again to redo.')
        return 0
    root = os.path.abspath(a.root)
    if not os.path.isdir(os.path.join(root, 'READINGS')):
        print('Stopped: no READINGS folder in ' + root + '. Is this the ME REVIEW folder?')
        return 1

    items = json.load(open(MANIFEST, encoding='utf-8'))['files']
    stamp = datetime.datetime.now().strftime('%Y-%m-%d %H%M')
    archive = os.path.join(root, '_Archive', 'PC-PENDING replaced ' + stamp)
    counts = {'new': 0, 'same': 0, 'replaced': 0, 'bad': 0}
    lines = []
    for it in items:
        rel = it['path']
        src = os.path.join(SOURCE, *rel.split('/'))
        dst = os.path.join(root, *rel.split('/'))
        if not os.path.exists(src) or sha256(src) != it['sha256']:
            counts['bad'] += 1
            lines.append('- MISSING OR CHANGED IN PC-PENDING, skipped: ' + rel)
            continue
        if os.path.exists(dst):
            if sha256(dst) == it['sha256']:
                counts['same'] += 1
                continue
            counts['replaced'] += 1
            old = os.path.join(archive, *rel.split('/'))
            lines.append('- replaced: ' + rel + '  (old copy in _Archive\\PC-PENDING replaced ' + stamp + ')')
            if a.apply:
                os.makedirs(os.path.dirname(old), exist_ok=True)
                shutil.move(dst, old)
        else:
            counts['new'] += 1
            if not rel.split('/')[-2] == 'Images':
                lines.append('- new: ' + rel)
        if a.apply:
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.copy2(src, dst)

    # Drive-only notes made in the cloud (dated names, outside QBANK): once the files above are in
    # place they are redundant, so they go to _Archive too (never deleted).
    for name in json.load(open(MANIFEST, encoding='utf-8')).get('archive_after', []):
        p = os.path.join(root, *name.split('/'))
        if os.path.exists(p):
            lines.append('- Drive copy moved to _Archive: ' + name)
            if a.apply and counts['bad'] == 0:
                dest = os.path.join(archive, *name.split('/'))
                os.makedirs(os.path.dirname(dest), exist_ok=True)
                shutil.move(p, dest)

    verb = 'Done' if a.apply else 'Check only (nothing changed)'
    summary = ('%s: %d new, %d replaced (old copies archived), %d already in place, %d problems.'
               % (verb, counts['new'], counts['replaced'], counts['same'], counts['bad']))
    print(summary)
    for l in lines:
        print(l)
    if not a.apply:
        print('Run again with --apply to do it.')
        return 1 if counts['bad'] else 0

    if counts['bad'] == 0:
        with open(APPLIED, 'w', encoding='utf-8') as f:
            f.write('# PC-PENDING applied\n\n')
            f.write('Applied on the PC at ' + stamp + ' by tools\\apply_pc_pending.py into ' + root + '.\n\n')
            f.write(summary + '\n\n' + '\n'.join(lines) + '\n')
        print('Wrote ' + APPLIED)
        ladder = os.path.join(HERE, 'writing_ladder.py')
        if os.path.exists(ladder):
            subprocess.call([sys.executable, ladder])
    else:
        print('Some files were skipped; APPLIED.md was not written. Fix the problem and run it again.')
    return 1 if counts['bad'] else 0


if __name__ == '__main__':
    sys.exit(main())
