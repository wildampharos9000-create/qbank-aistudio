# Gemini setup for big books

The program `tools\gemini_parse.py` sends a textbook to Google Gemini 20 pages at a time. Gemini says what each page is (lesson, questions, answer key, solutions, formulas), which chapter and topic it belongs to, and copies out the questions. The helper `qbank-textbook` runs it, checks a sample of pages, and plans the work for the extractor and the writer.

## What it costs

Nothing. It uses a free key from Google AI Studio. Your Google AI Plus plan is for the Gemini app on your phone and the web; it does not cover this kind of key and is not needed. Google AI Pro is not needed either.

What the free key gives (Google changes these numbers often; the live numbers are on the AI Studio "Rate limit" page):
- Gemini Flash-Lite, which this program uses by default: a few hundred calls a day. One call reads 20 pages, so a 500-page book takes 25 calls.
- Gemini Flash (better on hard scans; add `--model gemini-flash-latest`): only about 20 calls a day lately, so about 400 pages a day.
- Gemini Pro: not available on free keys.
When the day's calls run out, the program stops and says so. The same command the next day carries on where it stopped.

One thing to know: on free keys, Google may use what you send to improve its products. Your reviewer books are fine to send. Do not send anything private.

## Make the key (one time, about 3 minutes)

1. Open aistudio.google.com and sign in with your Google account.
2. Click "Get API key", then "Create API key". Let it make a new project if it asks.
3. Copy the key (a long line of letters and numbers).
4. In Notepad, paste it as the only line and save the file as
   `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK\QBank App\gemini-key.txt`
   (in the Save dialog, choose "All files" so Notepad does not add another .txt).
   This file stays on the PC. It is listed in `.gitignore`, so the save job never uploads it.
5. Test it: in PowerShell, in the `QBank App\tools` folder, run `py gemini_parse.py --check`. It should say "Key works" and list the models.

Do not paste the key into the chat with Claude.

## Using it

Tell Claude: "map this book with the textbook helper: <file>". Or run it yourself:
- `py gemini_parse.py "<book.pdf>" --dry-run` shows how many calls the book needs
- `py gemini_parse.py "<book.pdf>" --split` maps the book and writes two page files, REVIEW and LESSON
The results are in `SOURCES\To extract\_READ\gemini\<book name>\`. Start with `MAP.md` (page ranges by kind and chapter). `PLAN.md` is written by the helper.

Since 2026-11-19 (batch W2) the same program also reads:
- a folder of phone photos, screenshots or small PDFs, as one set: `py gemini_parse.py "<folder>"` (pages are numbered in file-name order and `MAP.md` names the files; add `--each` to read every file on its own)
- one picture: `py gemini_parse.py "<photo.jpg>"`

First drafts of notes: `py gemini_draft.py "<lesson.pdf or folder>" --title "<lesson>" --subject "<subject>"` writes `SOURCES\To extract\_READ\gemini\_drafts\<lesson>.md` (page tags, formulas, a list of diagrams). The `study-writer` helper starts from it and checks it against the source.

Free limits: both programs count the day's calls (`SOURCES\To extract\_READ\gemini\_usage.json`) and stop at a careful safety number (200 a day for Flash-Lite, 20 for other models; `--daily-cap N` changes it). If Google's own limit hits first, the program stops and the same command carries on the next day.

The Gemini command-line tool (`gemini` in PowerShell, installed 2026-11-19) is separate and not used by any program, helper or skill. Its "Sign in with Google" no longer works for personal accounts: on 2026-11-19 it answered that this client is no longer supported for Gemini Code Assist for individuals and pointed to Google's Antigravity products. Nothing depends on it. If it is ever wanted, choose "Use Gemini API Key" in it and paste the key yourself.

Gemini only reads and sorts. Its copied questions and printed answers are not checked. Claude's extractor still checks every card against the page and solves the key before anything goes into the bank.
