# One-time setup of everything that runs by itself (run SETUP-AUTO-SYNC.bat again after changing it):
#   1. installs Python for this Windows user if it is missing (no admin needed), and openpyxl
#   2. registers three Windows scheduled tasks, each hidden, each with its own log in QBank App\sync:
#        "QBank Sync"            tools\sync.ps1 -Auto            every 30 min (:00, :30)  last-sync.log
#        "QBank Read Reviewers"  tools\read-reviewers.ps1 -Auto  every 30 min (:05, :35)  last-read.log
#        "QBank Save Work"       tools\save-work.ps1 -Auto       every 30 min (:15, :45)  last-save.log
#   3. runs one sync straight away
$ErrorActionPreference = 'Stop'
$Root = Split-Path -Parent $PSScriptRoot
$Sync = Join-Path $PSScriptRoot 'sync.ps1'

Write-Host ''
Write-Host '=== 1. Python' -ForegroundColor Cyan
$py = $null
$ErrorActionPreference = 'Continue'
foreach ($c in @('py', 'python')) {
  if (Get-Command $c -ErrorAction SilentlyContinue) {
    & $c --version *> $null
    if ($LASTEXITCODE -eq 0) { $py = $c; break }
  }
}
if (-not $py) {
  $found = Get-ChildItem -Path (Join-Path $env:LOCALAPPDATA 'Programs\Python') -Filter python.exe -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
  if ($found) { $py = $found.FullName }
}
if (-not $py) {
  Write-Host 'Python is not installed. Installing Python 3.12 for this user with winget...'
  winget install -e --id Python.Python.3.12 --scope user --silent --accept-package-agreements --accept-source-agreements
  $found = Get-ChildItem -Path (Join-Path $env:LOCALAPPDATA 'Programs\Python') -Filter python.exe -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
  if ($found) { $py = $found.FullName }
}
$ErrorActionPreference = 'Stop'
if (-not $py) { throw 'Python could not be installed. Install it from python.org, then run this again.' }
Write-Host ('Using ' + $py)
& $py -m pip install --user --quiet --disable-pip-version-check openpyxl pillow
if ($LASTEXITCODE -ne 0) { throw 'Installing openpyxl failed - read the message above.' }
Write-Host 'openpyxl is installed.'

Write-Host ''
Write-Host '=== 2. Scheduled tasks' -ForegroundColor Cyan
# one hidden starter for all three; it lives in a folder without spaces
$dir = Join-Path $env:LOCALAPPDATA 'QBank'
New-Item -ItemType Directory -Force -Path $dir | Out-Null
$vbs = Join-Path $dir 'run-hidden.vbs'
Set-Content -Path $vbs -Encoding ASCII -Value @(
  'Set sh = CreateObject("WScript.Shell")',
  ('sh.Run "powershell -NoProfile -ExecutionPolicy Bypass -File ""' + $PSScriptRoot + '\" & WScript.Arguments(0) & """ -Auto", 0, True')
)
$today = (Get-Date).Date
$jobs = @(
  @{ Name = 'QBank Sync';           Script = 'sync.ps1';           Minute = 0;  Limit = 30; What = 'syncs the phone, the workbook and the app' },
  @{ Name = 'QBank Read Reviewers'; Script = 'read-reviewers.ps1'; Minute = 5;  Limit = 30; What = 'reads new reviewer files in To extract' },
  @{ Name = 'QBank Save Work';      Script = 'save-work.ps1';      Minute = 15; Limit = 15; What = 'updates the work record and saves the project files to GitHub' }
)
foreach ($j in $jobs) {
  $action = New-ScheduledTaskAction -Execute 'wscript.exe' -Argument ('"' + $vbs + '" ' + $j.Script)
  $trigger = New-ScheduledTaskTrigger -Once -At $today.AddMinutes($j.Minute) -RepetitionInterval (New-TimeSpan -Minutes 30)
  $set = New-ScheduledTaskSettingsSet -AllowStartIfOnBatteries -DontStopIfGoingOnBatteries -StartWhenAvailable `
           -MultipleInstances IgnoreNew -ExecutionTimeLimit (New-TimeSpan -Minutes $j.Limit)
  Register-ScheduledTask -TaskName $j.Name -Action $action -Trigger $trigger -Settings $set -Force | Out-Null
  Write-Host ('"' + $j.Name + '" ' + $j.What + ', every 30 minutes.')
}

Write-Host ''
Write-Host '=== 3. First sync' -ForegroundColor Cyan
& powershell -NoProfile -ExecutionPolicy Bypass -File $Sync
if ($LASTEXITCODE -ne 0) { throw 'The first sync had a problem (see above). The tasks are set up; the sync tries again every 30 minutes.' }
