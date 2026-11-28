"""
gemini_draft.py - first draft of teaching notes from a lesson source, written by Google Gemini (free key).

The study-writer helper starts from this draft instead of writing from a blank page. Gemini reads the pages
and writes plain teaching notes in Markdown (formulas as $...$ LaTeX, every section tagged with its page,
a list of the diagrams it saw). The draft is a FIRST PASS: the helper checks every number and formula
against the page pictures, writes the final pack in the vault, and runs the lints.

Usage (from QBank App\\tools):
  py gemini_draft.py "<lesson.pdf>" --title "Lesson 4 - Pumps" --dry-run          how many calls, no Gemini
  py gemini_draft.py "<lesson.pdf>" --title "Lesson 4 - Pumps"                    write the draft
  py gemini_draft.py "<lesson.pdf>" --title "..." --pages 10-60                  only some pages
  py gemini_draft.py "<folder of photos or PDFs>" --title "..."                  photos / several small files as one lesson
  --subject "Machine Design"  gives Gemini the subject (default: Mechanical Engineering)
  --mode textbook|fragments   textbook = keep chapter flow in pack skeleton (default); fragments = tag scattered materials
  --model, --rpm, --pages-per-call, --daily-cap, --redo  work as in gemini_parse.py

The draft is written to  To extract\\_READ\\gemini\\_drafts\\<title>.md  (finished parts are kept in a .parts folder,
so a run that stopped on a free limit carries on from the same place the next day).
The key is read the same way as in gemini_parse.py. It is never printed.
"""
import argparse, os, sys, time

import gemini_parse as gp

DRAFT_ROOT = os.path.join(gp.OUT_ROOT, '_drafts')

PROMPT_TEXTBOOK = """You are helping a Mechanical Engineering student who is preparing for the Philippine ME board exam.
Read the attached pages ({what} "{source}", pages {first}-{last} of {total}; the attachment's page 1 is page {first}).
Subject: {subject}. Lesson: "{title}". This is part {part} of {parts} of the lesson. Mode: Textbook-Anchored (preserve chapter flow).

Write a first-draft READING PACK SKELETON in Markdown, keeping the source's exact section hierarchy and teaching order:
- Use "##" / "###" headings matching the source sections. End each heading line with its page tag [p.NN] (use the attachment page numbering above). Do not add an introduction or conclusion for the whole lesson.
- Explain mechanisms plainly in full sentences (no fluff or AI-style openers). Define every symbol and unit right after a formula.
- Format definitions as callouts:
  > [!info] <Term>
  > <Definition and one-line physical meaning.>
  > Formula: $<...>$ | Units: <...> [p.NN]
- Format exam-ready rules, empirical ranges, or board-ready facts as:
  > [!tip] Quick fact
  > <Fact> [p.NN]
- Keep every worked example in full, with exact printed numbers and step-by-step substitution:
  > [!example] Worked Example (<label>) [p.NN]
  > <Problem statement and Basis>
  > **Step 1.** ...
  > > [!success] Answer: $<...>$
- Formulas in LaTeX: inline $...$, display $$...$$.
- Where a page has a diagram, chart, table, or figure, insert "FIGURE p.NN: <what it shows, labels, and values>".
- Where a source states a local convention, empirical constant, or property-table basis (e.g., Keenan-Keyes vs. IAPWS, English vs. SI constants), mark "[CONVENTION/FLAG p.NN: <detail>]".
- Where something is unreadable or cut off, write "[UNCLEAR p.NN: <what>]". Never guess a number.
- Use only what is on these pages. Do not invent facts or comment on the task."""

PROMPT_FRAGMENTS = """You are helping a Mechanical Engineering student who is preparing for the Philippine ME board exam.
Read the attached pages ({what} "{source}", pages {first}-{last} of {total}; the attachment's page 1 is page {first}).
Subject: {subject}. Lesson: "{title}". This is part {part} of {parts} of the lesson. Mode: Fragment-Assembled (scattered/review sources).

Extract and tag the material cleanly in Markdown so a writer can assemble a cohesive reading pack without losing anything:
- Group items under the topic/slide headings you see, tagging each heading or item with its page [p.NN] (attachment page numbering above).
- Tag each piece naturally with its content type—for example [Concept], [Definition], [Quick Fact], [Standard/Convention], [Formula], [Worked Example], [Table/Figure], or a plain descriptive tag (such as [Troubleshooting] or [Design Loop]) if a new kind of material appears. Do not force items into an ill-fitting tag.
- Formulas in LaTeX ($...$ / $$...$$), with every symbol and unit defined.
- Keep every worked example and sample problem with exact printed numbers, steps, and printed answer.
- Insert "FIGURE p.NN: <what it shows, labels, and values>" for every diagram, chart, or figure.
- Mark any empirical rule, code reference, or convention that could differ between sources with "[CONVENTION/FLAG p.NN: <detail>]".
- Mark unreadable parts with "[UNCLEAR p.NN: <what>]". Never guess a number.
- Use only what is on these pages. Do not praise, apologise, or comment on the task."""


def main():
    ap = argparse.ArgumentParser(description='Gemini first draft of teaching notes (see the top of this file).')
    ap.add_argument('source', nargs='?')
    ap.add_argument('--title', help='lesson title (also the draft file name)')
    ap.add_argument('--subject', default='Mechanical Engineering')
    ap.add_argument('--mode', choices=['textbook', 'fragments'], default='textbook',
                    help='textbook = keep chapter flow in pack skeleton; fragments = tag scattered sources')
    ap.add_argument('--pages')
    ap.add_argument('--pages-per-call', type=int, default=20)
    ap.add_argument('--model', default=gp.DEFAULT_MODEL)
    ap.add_argument('--rpm', type=float, default=4)
    ap.add_argument('--daily-cap', type=int, default=0)
    ap.add_argument('--redo', action='store_true')
    ap.add_argument('--dry-run', action='store_true')
    a = ap.parse_args()
    if not a.source or not a.title:
        ap.error('give the lesson source and --title')
    src = os.path.abspath(a.source)
    if not os.path.exists(src):
        sys.exit('File not found: ' + src)
    files = gp.list_sources(src)
    if not files:
        sys.exit('No PDF or picture files found.')
    fitz = gp.need_fitz()
    if len(files) == 1 and files[0].lower().endswith('.pdf'):
        doc, names = fitz.open(files[0]), None
    else:
        doc, names = gp.build_doc(fitz, files)
    total = doc.page_count
    first, last = gp.parse_range(a.pages, total)
    step = max(1, a.pages_per_call)
    pieces = [(p, min(p + step - 1, last)) for p in range(first, last + 1, step)]
    stem = gp.slug(a.title)
    parts_dir = os.path.join(DRAFT_ROOT, stem + '.parts')
    os.makedirs(parts_dir, exist_ok=True)

    def part_file(pc):
        return os.path.join(parts_dir, 'p%04d-%04d.md' % pc)
    todo = [pc for pc in pieces if a.redo or not os.path.exists(part_file(pc))]
    print('%s: %d pages, drafting %d-%d in %d parts; %d still to draft.'
          % (os.path.basename(src), total, first, last, len(pieces), len(todo)))
    cap = a.daily_cap or gp.default_cap(a.model)
    if a.dry_run:
        print('Calls needed: %d. Used today on %s: %d (own safety limit %d). Draft file: %s'
              % (len(todo), a.model, gp.calls_today(a.model), cap, os.path.join(DRAFT_ROOT, stem + '.md')))
        return

    key = gp.get_key()
    wait = 60.0 / a.rpm if a.rpm > 0 else 0
    used, stopped = 0, ''
    for i, pc in enumerate(todo):
        x, y = pc
        if gp.calls_today(a.model) >= cap:
            stopped = 'own daily safety limit reached (%d calls today on %s) - run the same command tomorrow' % (cap, a.model)
            break
        t0 = time.time()
        data = gp.piece_pdf(fitz, doc, x, y)
        if len(data) > 19e6:
            stopped = 'pages %d-%d are too big for one call; use --pages-per-call 10' % (x, y)
            break
        prompt_tpl = PROMPT_TEXTBOOK if a.mode == 'textbook' else PROMPT_FRAGMENTS
        prompt = prompt_tpl.format(what='set of files' if names else 'file', source=os.path.basename(src), first=x, last=y,
                                   total=total, subject=a.subject, title=a.title,
                                   part=pieces.index(pc) + 1, parts=len(pieces))
        print('  pages %d-%d ...' % (x, y), end=' ', flush=True)
        try:
            res = gp.ask_text(key, a.model, data, prompt, wait)
        except gp.QuotaUsedUp:
            print('the free daily limit is used up.')
            stopped = 'daily limit used up - run the same command tomorrow and it carries on'
            break
        except RuntimeError as e:
            print('failed: %s' % e)
            stopped = 'error on pages %d-%d' % (x, y)
            break
        used += 1
        if res['_finish'] not in ('STOP', ''):
            print('(finish: %s - part may be cut short; try --pages-per-call 10)' % res['_finish'], end=' ')
        with open(part_file(pc), 'w', encoding='utf-8') as f:
            f.write(res['text'].strip() + '\n')
        print('%d words' % len(res['text'].split()), flush=True)
        rest = wait - (time.time() - t0)
        if rest > 0 and i < len(todo) - 1:
            time.sleep(rest)

    missing = [pc for pc in pieces if not os.path.exists(part_file(pc))]
    out = os.path.join(DRAFT_ROOT, stem + '.md')
    body = ['# %s - Gemini first draft' % a.title, '',
            '> FIRST PASS by Gemini (mode: %s) from "%s", pages %d-%d. Not checked: verify every number and formula against the '
            'page pictures, then write the real note. FIGURE lines are the diagrams to carry over; UNCLEAR lines need a '
            'look at the page.' % (a.mode, os.path.basename(src), first, last), '']
    if names:
        body += ['Pages are numbered across the files in name order: ' + ', '.join(
            '%d = %s' % (n + 1, names[n]) for n in range(first - 1, min(last, first + 29))) +
            (' ...' if last - first >= 30 else ''), '']
    for pc in pieces:
        if os.path.exists(part_file(pc)):
            with open(part_file(pc), encoding='utf-8') as f:
                body += [f.read().strip(), '']
        else:
            body += ['<!-- pages %d-%d not drafted yet -->' % pc, '']
    with open(out, 'w', encoding='utf-8') as f:
        f.write('\n'.join(body))
    print('Calls this run: %d. Parts still to draft: %d.%s' % (used, len(missing), (' ' + stopped) if stopped else ''))
    print('Draft written: ' + out)


if __name__ == '__main__':
    main()
