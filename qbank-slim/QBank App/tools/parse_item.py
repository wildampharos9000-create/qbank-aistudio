"""Split a printed reviewer item into stem, options and key - verbatim, no composition.

Everything returned is a slice of the source text with line breaks turned into spaces. If a
part cannot be located the function returns None for it rather than guessing; a None must
never be written to the workbook as if it were a reading.
"""
import re

NUMBER = re.compile(r'^\s*\d{1,4}\s*[.)]\s*')
# 'A. text' / 'a) text' / 'A text' at a line start, and the run-together 'a) x b) y c) z d) w'
OPT_LINE = re.compile(r'(?m)^\s*([A-Ha-h])\s*[.)]\s*(?=\S)')
INLINE_OPTS = re.compile(r'([A-Ha-h])\s*[.)]\s*')
KEY_LINE = re.compile(r'(?im)^\s*(?:answer|ans|sagot)\s*[:.\-]?\s*([A-Ha-h])\b')
KEY_STAR = re.compile(r'\*\s*$')
STOP = re.compile(r'(?im)^\s*(solution|answer|ans|sagot|note)\b')
LETTERS = 'ABCDEFGH'


def _flat(s):
    return re.sub(r'\s+', ' ', (s or '').replace('\n', ' ')).strip()


def parse(item):
    """-> dict(stem, options{A..D}, key, key_text, layout)"""
    lines = [l for l in item.split('\n') if l.strip()]
    if not lines:
        return None

    # where do the options start?
    first_opt = None
    for k, l in enumerate(lines):
        if OPT_LINE.match(l) and k > 0:
            first_opt = k
            break
    if first_opt is None:
        # options may be run together on one line: 'a) 21 b) 18 c) 25 d) 9'
        for k, l in enumerate(lines):
            if k and len(INLINE_OPTS.findall(l)) >= 3:
                first_opt = k
                break

    stop = None
    for k, l in enumerate(lines):
        if STOP.match(l):
            stop = k
            break

    end_stem = first_opt if first_opt is not None else (stop if stop is not None else len(lines))
    stem = _flat(' '.join(lines[:end_stem]))
    stem = NUMBER.sub('', stem)

    opts, key = {}, None
    if first_opt is not None:
        block_end = stop if (stop is not None and stop > first_opt) else len(lines)
        block = lines[first_opt:block_end]
        joined = ' '.join(block)
        marks = list(INLINE_OPTS.finditer(joined))
        for j, m in enumerate(marks):
            letter = m.group(1).upper()
            text = joined[m.end():(marks[j + 1].start() if j + 1 < len(marks) else len(joined))]
            text = _flat(text)
            if KEY_STAR.search(text):                 # some pages mark the key with a trailing *
                key = letter
                text = KEY_STAR.sub('', text).strip()
            if letter not in opts:
                opts[letter] = text
    m = KEY_LINE.search(item)
    if m:
        key = m.group(1).upper()

    # E,F,G,H labelling is positional: map it onto A,B,C,D
    if opts and set(opts) <= set('EFGH'):
        opts = {LETTERS[LETTERS.index(k) - 4]: v for k, v in opts.items()}
    opts = {k: v for k, v in opts.items() if k in 'ABCD'}
    return dict(stem=stem, options=opts, key=key,
                key_text=opts.get(key) if key in opts else None,
                layout=('mcq' if opts else 'direct'))
