# How to Set Up the `Qbank` Project in Claude (Projects Beta)

Follow these steps in your `Qbank` project window. Each step matches a button in the right-hand **Context** panel.

---

## Step 1 — Paste the Project Instructions

1. In the right-hand panel under **Instructions**, click **Project Instructions** (`None yet`).
2. Open [PROJECT-INSTRUCTIONS.md](PROJECT-INSTRUCTIONS.md) on your PC.
3. Select everything (`Ctrl + A`), copy (`Ctrl + C`), and paste it into **Project Instructions**, then save.

This gives every thread inside `Qbank` your rules, folder layout, and safety guards automatically.

---

## Step 2 — Link your local folder

1. Click **+ Add context** (top right of the Context panel) -> **Link local folder**.
2. Pick **`C:\Users\mqrkd\Desktop\ME REVIEW`** (the main parent folder).

**Why `ME REVIEW` instead of just `QBANK`?**
Your workspace spans several sibling folders under `ME REVIEW`:
- `QBANK\` (the app, tools, skills, Git repo, and `_CONTEXT\`)
- `READINGS\` (your Obsidian study vault — needed when saving reading packs and running `build-data.js`)
- `SOURCES\` (books, Gemini maps, and book `PLAN.md` files)
- `TUTORS\` and `_Archive\`
- `CLAUDE.md` and `AGENTS.md`

Linking `ME REVIEW` lets local threads read and update all of them cleanly.

**If the app asks specifically for a Git folder or lets you add folders one by one:**
- Pick `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK` first, then click **+ Add context** -> **Link local folder** again to also add `READINGS` and `SOURCES`.

---

## Step 3 — Upload from device (optional — keep this minimal)

You do **not** need to upload live project files when your local folder is linked.

If you also open `Qbank` threads in the cloud or on mobile when your PC is off, you can upload **only** this one static reference file:
1. Click **+ Add context** -> **Upload from device**.
2. Choose `C:\Users\mqrkd\Desktop\ME REVIEW\QBANK\_CONTEXT\claude-project-setup\PROJECT-REFERENCE.md`.

### Never upload these files
- **Never upload live status files** (`HANDOFF.md`, `START-HERE.md`, `OPEN.md`, `DECISIONS.md`, `MASTER Question Bank.xlsx`): they change every session, so an uploaded copy goes stale and misleads Claude.
- **Never upload secrets**: `QBank App\publish-token.txt`, `QBank App\gemini-key.txt`, or any `*token*` / `*key*` file.

---

## Step 4 — Google Drive (skip for now)

Skip **Add a Google Drive file / folder** for now.

The only time you would want it later is if you sync `Desktop\ME REVIEW\SOURCES` to Google Drive and want cloud threads to read source PDFs or book `PLAN.md` files while your PC is off. If you do that later, link only your `SOURCES` Drive folder.

---

## Step 5 — Existing `Files` (`cloud-results/`) and `Memory`

- Leave the `cloud-results/` folder in **Files** as it is until your PC session finishes applying Jobs 1–9 from branch `claude/project-thread-fpp47y`.
- Leave **Memory** (`cloud-followups-jobs-5-7.md`) alone — Claude updates Project Memory on its own as you work.

---

## Step 6 — Account skill check (`verification.zip`)

On 2026-11-25, `answer-verification` was renamed to `verification`. If you have not swapped it in your Claude account yet:
1. Open Claude's Skills settings on your account.
2. Remove the old `answer-verification` skill.
3. Upload `C:\Users\mqrkd\Desktop\ME REVIEW\verification.zip`.

---

## Step 7 — Run one quick test message

Open a new thread inside the `Qbank` Project and paste this message:

> Check that you can see `CLAUDE.md`, `QBANK\_CONTEXT\HANDOFF.md`, `QBANK\_CONTEXT\START-HERE.md`, `READINGS\`, and `SOURCES\`. Save the core standing rules (including that `answer-verification` was renamed to `verification` on 2026-11-25) to Project Memory. Do not change any files yet, and reply in 5 short lines confirming what you can access and who `HANDOFF.md` says is working now.

---

## Good to know when running multiple threads

- **One writer on `MASTER Question Bank.xlsx`**: You can run separate preparation threads at the same time (for example, cloud checks or drafting different reading packs), but never let two threads — or Claude and Antigravity — write to `MASTER Question Bank.xlsx` at the same time.
- **Keep `HANDOFF.md` between Claude and Antigravity**: When switching between Claude and Antigravity, make sure the thread sets "Who is working now" in `HANDOFF.md` when it starts and sets it back to `nobody` when it stops.
- **When a job finishes**: Start a fresh thread for the next batch so context stays clean and cheap.
