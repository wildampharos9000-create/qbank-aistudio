# Away week plan: transcript of the Claude Code chat, 2026-11-28

John won't have the PC from 2026-11-29 to 2026-12-05. Someone else will use it, at a place with **no wifi**. This file records the chat with Claude Code about backups, keeping the project going, and setting up the laptop. The facts Claude found on the PC are marked "Checked".

---

## 1. John's question

> Starting tomorrow until December 5 (a whole week) I won't be able to use my computer (someone else will be using it). I have 5 TB of Google Drive storage and want to back up my files (in case...), and I want to keep working on this project. How do I proceed? Also, how do I set up the laptop for them? They'll need admin permissions. Do I set up a new admin user? Will that be 100% effective, with no prompts for my PIN while I'm away?

## 2. Claude's first answer (summary)

**Backup.** Claude first looked at the Google account mounted as drive G: and reported no ME REVIEW backup there. That was the wrong account (corrected in section 5).

**Keep working.** Use cloud sessions (claude.ai/code, or the Code section of the Claude phone app) on the `qbank` repository. Cloud sessions can write reading packs, check cards, extract cards from sources, and fix app code. Each job ends as a pull request (a package of changes waiting on GitHub). The cloud cannot write the master workbook, sync, or publish to the phone. Those wait until John is back.

**Laptop for the other person: make them their own admin account.**
1. Settings → Accounts → Other users → Add account → "I don't have this person's sign-in information" → "Add a user without a Microsoft account". Give it a name and a password.
2. Click the new account → Change account type → Administrator.
3. Sign in to it once to test. Windows may ask them to make their own PIN; that's normal.

**PIN question.** They will never be asked for John's PIN. A PIN belongs to one account only. Checked: on this PC, an admin who installs software or changes settings gets a plain Yes/No box with no password (Windows setting `ConsentPromptBehaviorAdmin = 5`).

**One catch.** An admin can open John's user folder (`C:\Users\mqrkd`) by clicking "Continue" on a permission box. Browser, Claude app, Google Drive and email sign-ins stay private to John's account, but loose private files on the Desktop or in Documents should go to Drive and be removed from the PC first. Ask them not to touch `Desktop\ME REVIEW`.

## 3. John

> It's actually connected right now. It's inside Computers / My Laptop / Claude on Google Drive. It's the other files (my whole PC) I'm worried about too.
>
> No workaround to push edits into the PC?

## 4. Claude

**Whole PC.** Checked: John's personal folders add up to about 150 GB (Desktop 45 GB, Downloads 37 GB, Pictures 67 GB, Documents 0.4 GB). Add them to the Google Drive desktop app's backup (Drive icon → gear → Preferences → My Laptop → Add folder → "Back up to Google Drive"). Windows and installed programs can't be usefully backed up this way; reinstall them if needed.

John then mentioned a 1 TB OneDrive and that the PC uses under 500 GB. Claude's advice:
- **Do not turn on OneDrive's "Back up Desktop/Documents".** It moves the Desktop into the OneDrive folder, which changes the path of `Desktop\ME REVIEW` and breaks the background jobs, the scripts and the project rules. Google Drive copies without moving, so use Google Drive for these folders.
- A full disk image would fit on either cloud account, but a few hundred GB won't upload in one day. Skip it.

**Workaround for pushing edits (later ruled out, see section 7).** Stay signed in with "Switch user" instead of signing out, leave a Claude Code session open with Remote Control on, and drive it from the phone. Pause Windows Update for a week and turn off sleep so a restart doesn't kill the session.

## 5. John

> You were looking at the wrong account. Can you check again? I deleted my old backups and restarted. Use the Drive plugin, not the file manager; it doesn't show there for me either, but it is there.

## 6. Claude (checked through the Google Drive connector, 5 TB account)

Under **Computers → My Laptop**, the backup covers Desktop, Documents, Downloads, Pictures, Music, Videos and a folder called "x".
- **Desktop:** uploaded, including `ME REVIEW` (QBANK, SOURCES, READINGS, TUTORS, _Archive).
- **Master workbook on Drive is current:** modified 2026-11-27, 7:01 PM, the same as the PC copy.
- **Downloads:** files arriving.
- **Pictures and Documents:** still empty at the time of checking. John confirmed the upload was still running.
- Changes from about half an hour earlier were already on Drive, so the backup keeps up with edits.

## 7. John

> Nope, I can't [use Remote Control]. There's no wifi there.

## 8. Claude: final plan

1. **Finish the backup before the laptop leaves.** Once it's offline nothing more uploads. Keep it plugged in and online until Pictures and Documents have finished, then check Drive again.
2. **Sign out fully before handing it over** (Start → your picture → Sign out). With no internet, staying signed in does nothing. The background jobs (QBank Sync, Read Reviewers, Save Work) can't reach GitHub or the phone anyway.
3. **Work from the cloud all week.** From the phone or any device with internet, open claude.ai/code on the `qbank` repository. Cloud sessions can read the current master workbook and the sources from Drive (read-only), since the backup is fresh. Jobs end as pull requests that wait on GitHub.
4. **On Dec 5:** connect the laptop to wifi, let Google Drive catch up, then start a PC session and say "apply the cloud work". The PC session merges the pull requests, writes cards into the master workbook (with a backup), runs the closing checks, and syncs to the phone.

Nothing on the PC is lost while it's offline. The separate admin account keeps John's files out of the other person's way.

---

## Notes for Antigravity

- The PC is offline and unavailable 2026-11-29 to 2026-12-05. Don't plan any PC-only job (workbook writes, sync, APK builds) for those dates.
- During the week, John works only through cloud sessions and pull requests. The PC session applies them on Dec 5.
- The Drive copy of `MASTER Question Bank.xlsx` (5 TB account, Computers → My Laptop → Desktop → ME REVIEW → QBANK) is a read-only reference. Never edit it on Drive; the PC copy stays the master.
- Standing advice from this chat: don't enable OneDrive Desktop/Documents backup on this PC, because it would move `Desktop\ME REVIEW`.
