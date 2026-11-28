# Rename the workspace folder Desktop\Claude to Desktop\ME REVIEW (John, 2026-11-24).
# Run it from the shortcut "RENAME TO ME REVIEW.bat" on the Desktop, with Claude, Antigravity and Obsidian closed.
# What it does:
#   1. stops if Claude, Antigravity, Obsidian or a sync is still running
#   2. pauses the four QBank background jobs
#   3. renames the folder
#   4. points the background jobs' launcher files and intake-config.json at the new folder (backups kept)
#   5. copies Claude's memory notes to the place Claude looks for them under the new name
#   6. turns the background jobs back on
# Nothing is deleted.

$ErrorActionPreference = 'Stop'
$old = 'C:\Users\mqrkd\Desktop\Claude'
$new = 'C:\Users\mqrkd\Desktop\ME REVIEW'
$jobs = 'QBank Sync', 'QBank Read Reviewers', 'QBank Save Work', 'QBank Phase 2 Finish'

function Say($t) { Write-Host $t }

if (-not (Test-Path $old)) { Say "Nothing to do: $old does not exist (already renamed?)."; exit 0 }
if (Test-Path $new) { Say "Stopped: $new already exists. Nothing was changed."; exit 1 }

$busy = Get-Process | Where-Object { $_.ProcessName -match '^(claude|Claude|Antigravity|Obsidian)$' }
if ($busy) {
    Say "Stopped: please close these programs first, then run this again:"
    $busy | Select-Object -ExpandProperty ProcessName -Unique | ForEach-Object { Say "  - $_" }
    exit 1
}
$syncing = Get-CimInstance Win32_Process | Where-Object { $_.CommandLine -like '*Desktop\Claude*' }
if ($syncing) { Say "Stopped: a program is still using the folder (probably a sync). Wait a minute and run this again."; exit 1 }

Say "1. Pausing the background jobs..."
foreach ($j in $jobs) { try { Disable-ScheduledTask -TaskName $j | Out-Null } catch { Say "   (could not pause $j; carrying on)" } }

try {
    Say "2. Renaming $old -> $new ..."
    Rename-Item -LiteralPath $old -NewName 'ME REVIEW'

    Say "3. Updating the background jobs' launcher files and intake-config.json..."
    $files = @('C:\Users\mqrkd\AppData\Local\QBank\run-hidden.vbs',
               'C:\Users\mqrkd\AppData\Local\QBank\auto-sync.vbs',
               "$new\QBANK\QBank App\intake-config.json")
    foreach ($f in $files) {
        if (-not (Test-Path $f)) { continue }
        Copy-Item $f "$f.before-rename" -Force
        $t = [IO.File]::ReadAllText($f)
        $t2 = $t.Replace('Desktop\Claude', 'Desktop\ME REVIEW').Replace('Desktop\\Claude', 'Desktop\\ME REVIEW')
        if ($t2 -ne $t) { [IO.File]::WriteAllText($f, $t2); Say "   updated $f" }
    }

    Say "4. Copying Claude's memory notes to the new project name..."
    $pOld = 'C:\Users\mqrkd\.claude\projects\C--Users-mqrkd-Desktop-Claude-QBANK\memory'
    $pNew = 'C:\Users\mqrkd\.claude\projects\C--Users-mqrkd-Desktop-ME-REVIEW-QBANK\memory'
    if (Test-Path $pOld) {
        New-Item -ItemType Directory -Force $pNew | Out-Null
        Copy-Item "$pOld\*" $pNew -Recurse -Force
        Say "   copied to $pNew (the old copy stays where it was)"
    }
}
finally {
    Say "5. Turning the background jobs back on..."
    foreach ($j in $jobs) { try { Enable-ScheduledTask -TaskName $j | Out-Null } catch { } }
}

Say ""
Say "Done. Next:"
Say "  - Claude app: start new sessions in $new\QBANK"
Say "  - Antigravity: Settings > Projects > QBANK: remove the old folder, Add Folder > $new"
Say "  - Obsidian: Open folder as vault > $new\READINGS  (then remove the old vault from the list)"
Say "  - Google Drive: if you linked SOURCES, link $new\SOURCES again"
