# QBank sync - the round trip between the phone and this PC, and nothing else:
#   1. download what the phone uploaded (sync\phone-edits.json)
#   2. write the phone's card edits into MASTER Question Bank.xlsx (backs up first),
#      add topics made in the app to TOPIC OUTLINE.md, and set the card type of new cards
#   3. rebuild the app data from the workbook and the vault
#   4. upload the app, the readable bank copy (bank/) and the vault notes (notes/) to GitHub
#
# Two ways it runs:
#   SYNC.bat (by hand)   stops any sync that is already running, then syncs in the window.
#   -Auto                the "QBank Sync" scheduled task, every 30 minutes, hidden. If a sync is
#                        already running it leaves it alone and stops; it writes sync\last-sync.log.
# The other background jobs have their own scheduled tasks (set up by SETUP-AUTO-SYNC.bat):
#   "QBank Read Reviewers"  tools\read-reviewers.ps1 -Auto  (reads new files in To extract)
#   "QBank Save Work"       tools\save-work.ps1 -Auto       (work record + project files to GitHub)
param([switch]$Auto)
$ErrorActionPreference = 'Stop'
$Root = Split-Path -Parent $PSScriptRoot
$Bank = Split-Path -Parent $Root
$SyncDir = Join-Path $Root 'sync'
New-Item -ItemType Directory -Force -Path $SyncDir | Out-Null
$LockPath = Join-Path $SyncDir 'sync.lock'

function Open-Lock { try { return [System.IO.File]::Open($LockPath, 'OpenOrCreate', 'ReadWrite', 'None') } catch { return $null } }

$lock = Open-Lock
if (-not $lock) {
  if ($Auto) { exit 0 }    # the background run never stops one that is already going
  # By hand: stop the sync that is running (and everything it started), then go on.
  # Every file the sync writes is swapped in whole, so stopping it never leaves a half-written file.
  Write-Host 'A sync is already running. Stopping it first...' -ForegroundColor Yellow
  Get-CimInstance Win32_Process -Filter "Name='powershell.exe'" |
    Where-Object { $_.CommandLine -like '*tools\sync.ps1*' -and $_.ProcessId -ne $PID } |
    ForEach-Object { & taskkill.exe /T /F /PID $_.ProcessId *> $null; Write-Host ('  stopped the sync started at ' + $_.CreationDate.ToString('HH:mm')) }
  foreach ($i in 1..20) { $lock = Open-Lock; if ($lock) { break }; Start-Sleep -Milliseconds 500 }
  if (-not $lock) { Write-Host 'The running sync could not be stopped. Restart the PC, then run SYNC.bat again.' -ForegroundColor Red; exit 1 }
  Write-Host ''
}

if ($Auto) { try { Start-Transcript -Path (Join-Path $SyncDir 'last-sync.log') -Force | Out-Null } catch { } }
. (Join-Path $PSScriptRoot 'node-setup.ps1')
Set-Location $Root

# run a program and show (and log) everything it prints, errors included.
# In a window it runs through tools\progress.js, which adds a line
# "... still working (1 min 20 s)" whenever the program has been quiet for 15 seconds.
$ProgressJs = Join-Path $PSScriptRoot 'progress.js'
function Invoke-Tool([string]$exe, [string[]]$argv) {
  $ErrorActionPreference = 'Continue'
  if ((-not $Auto) -and (Test-Path $ProgressJs) -and (Get-Command node -ErrorAction SilentlyContinue)) {
    $all = @($ProgressJs, '--every', '15', '--', $exe) + $argv
    & node @all 2>&1 | ForEach-Object { Write-Host ([string]$_) }
  } else {
    & $exe @argv 2>&1 | ForEach-Object { Write-Host ([string]$_) }
  }
  return $LASTEXITCODE
}

# [#####---------------] Step 2 of 4 - ...
function Show-Step([int]$n, [string]$title) {
  $done = [int][math]::Floor(20 * ($n - 1) / 4)
  Write-Host ''
  Write-Host ('[' + ('#' * $done) + ('-' * (20 - $done)) + '] Step ' + $n + ' of 4 - ' + $title + '  (' + (Get-Date -Format 'HH:mm:ss') + ')') -ForegroundColor Cyan
}

# Python: 'py' first, because on Windows a bare 'python' can be the Microsoft Store placeholder
function Find-Python {
  foreach ($c in @('py', 'python')) {
    if (Get-Command $c -ErrorAction SilentlyContinue) { & $c --version *> $null; if ($LASTEXITCODE -eq 0) { return $c } }
  }
  $f = Get-ChildItem -Path (Join-Path $env:LOCALAPPDATA 'Programs\Python') -Filter python.exe -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
  if ($f) { return $f.FullName }
  return $null
}

$failed = $false
Write-Host ('QBank sync started at ' + (Get-Date -Format 'HH:mm:ss'))

Show-Step 1 'Downloading the phone edits'
$pull = Invoke-Tool 'node' @((Join-Path $Root 'tools\sync-pull.js'))
if ($pull -eq 1) { Write-Host 'Could not download from GitHub (see above).' -ForegroundColor Yellow; $failed = $true }

$ErrorActionPreference = 'Continue'
$py = Find-Python
if ($py) {
  & $py -c 'import openpyxl, PIL' *> $null
  if ($LASTEXITCODE -ne 0) { & $py -m pip install --user --quiet --disable-pip-version-check openpyxl pillow *> $null }
  $env:PATH = (Split-Path -Parent ((Get-Command $py).Source)) + ';' + $env:PATH   # build-data needs it for figures
}
$ErrorActionPreference = 'Stop'

Show-Step 2 'Writing the phone edits into the workbook'
if (-not $py) {
  Write-Host 'Python is not installed, so the edits cannot be written into the workbook. Run SETUP-AUTO-SYNC.bat once.' -ForegroundColor Yellow
} else {
  if ($pull -eq 0) {
    $edits = Join-Path $SyncDir 'phone-edits.json'
    $tool = Join-Path $Root 'tools\apply_card_edits.py'
    $chk = Invoke-Tool $py @($tool, $edits, '--folder', $Bank)
    if ($chk -eq 0) {
      if ($Auto) { $ans = 'Y' } else { $ans = Read-Host 'Write these changes into MASTER Question Bank.xlsx? (Y/N)' }
      if ($ans -match '^[Yy]') {
        $w = Invoke-Tool $py @($tool, $edits, '--folder', $Bank, '--write')
        if ($w -ne 0) { Write-Host 'Writing the workbook failed. If it is open in Excel, close it; the next sync tries again.' -ForegroundColor Yellow; $failed = $true }
      } else {
        Write-Host 'Not written. The edits stay on the phone and on GitHub until the next sync.'
      }
    } elseif ($chk -eq 1) {
      Write-Host 'Some edits were refused (see above), so nothing was written.' -ForegroundColor Yellow
      $failed = $true
    }
  }
  # topics and subtopics made in the app go into TOPIC OUTLINE.md (adds only, backs up first)
  $o = Invoke-Tool $py @((Join-Path $Root 'tools\outline_sync.py'), '--folder', $Bank, '--write')
  if ($o -ne 0) { Write-Host 'The outline was not updated this time; the next sync tries again.' -ForegroundColor Yellow }
  # card types of new and changed cards (only when the workbook changed since the last check)
  $master = Join-Path $Bank 'MASTER Question Bank.xlsx'
  $stamp = Join-Path $Root 'classify\last-type-check.txt'
  if ((Test-Path $master) -and ((-not (Test-Path $stamp)) -or ((Get-Item $master).LastWriteTime -gt (Get-Item $stamp).LastWriteTime))) {
    $c = Invoke-Tool $py @((Join-Path $Root 'tools\classify.py'), '--type-only', '--apply')
    if ($c -eq 0) { Set-Content -Path $stamp -Value (Get-Date -Format 'yyyy-MM-dd HH:mm:ss') -Encoding ASCII }
    else { Write-Host 'Card types were not checked this time; the next sync tries again.' -ForegroundColor Yellow }
  }
}

Show-Step 3 'Building the app data (often 1 to 3 minutes)'
$b = Invoke-Tool 'node' @((Join-Path $Root 'tools\build-data.js'))
if ($b -ne 0) {
  Write-Host 'Building the app data failed (see above). Nothing was uploaded.' -ForegroundColor Red
  $failed = $true
} else {
  Show-Step 4 'Uploading to GitHub'
  if ($Auto) { $pa = @((Join-Path $Root 'tools\publish.js'), '--skip-if-same', '--notes', 'Synced from the PC') }
  else { $pa = @((Join-Path $Root 'tools\publish.js')) + $args }
  $u = Invoke-Tool 'node' $pa
  if ($u -ne 0) { Write-Host 'Uploading failed (see above). The next sync tries again.' -ForegroundColor Red; $failed = $true }
}

Write-Host ''
if ($failed) { Write-Host ('Sync finished WITH PROBLEMS at ' + (Get-Date -Format 'HH:mm') + ' - read the messages above.') -ForegroundColor Red }
else { Write-Host ('[' + ('#' * 20) + '] Sync finished OK at ' + (Get-Date -Format 'HH:mm') + '. On the phone: Settings, Check for updates.') -ForegroundColor Green }
if ($Auto) { try { Stop-Transcript | Out-Null } catch { } }
$lock.Close()
if ($failed) { exit 1 } else { exit 0 }
