"""Filename in the Source column -> path on disk. Built once, used by every re-extraction."""
import os

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(
    os.path.abspath(__file__)))))  # ME FILES V2

_DIRS = ['DONE/MATH Reviewer', 'DONE/MD Reviewer/MDSP', 'DONE/MD Reviewer/Practice Problems',
         'DONE/PIPE Reviewer/BLUEBOOK', 'DONE/PIPE Reviewer/IPE', 'DONE/PIPE Reviewer/PIPE',
         'DONE/PIPE Reviewer/REFRI', 'DONE/PIPE Reviewer', 'DONE/MD Reviewer', 'DONE']

_MAP = None


def build():
    global _MAP
    if _MAP is not None:
        return _MAP
    _MAP = {}
    for d in _DIRS:
        full = os.path.join(ROOT, d)
        if not os.path.isdir(full):
            continue
        for f in os.listdir(full):
            p = os.path.join(full, f)
            if os.path.isfile(p):
                _MAP.setdefault(f, p)
    # anything else anywhere under the project, first hit wins
    for dirpath, dirnames, filenames in os.walk(ROOT):
        dirnames[:] = [x for x in dirnames if not x.startswith(('_Merged', '.', 'QBank App'))]
        for f in filenames:
            _MAP.setdefault(f, os.path.join(dirpath, f))
    return _MAP


def resolve(source_cell):
    """'IBONG TIRIRIT (PIPE 8).pdf p3' -> (path, 3). Page is None when not given."""
    import re
    s = str(source_cell or '').strip()
    m = re.match(r'^(.*?)(?:\s+p(\d+)(?:-\d+)?)?$', s)
    name, page = m.group(1).strip(), m.group(2)
    m2 = re.match(r'^(.*?)\s+(?:row|slide)\d+$', name)
    if m2:
        name = m2.group(1).strip()
    path = build().get(name)
    return path, (int(page) if page else None)


if __name__ == '__main__':
    import sys
    print(resolve(sys.argv[1]))
