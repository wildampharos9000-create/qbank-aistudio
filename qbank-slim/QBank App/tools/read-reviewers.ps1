# Reads the reviewer files in To extract (tools\intake.py). Free and on this PC only: it reads files
# and writes To extract\_READ. It never changes the workbook. It carries on where the last run stopped.
#   READ-REVIEWERS.bat   by hand, in a window that always shows what it is doing.
#                        -Minutes N stops after N minutes (default: until every file is read).
#   -Auto                the "QBank Read Reviewers" scheduled task, every 30 minutes, hidden. Reads for
#                        up to 25 minutes, writes sync\last-read.log, and is cut off at 28 minutes if a
#                        file makes the reader hang (a file it hangs on twice is then set aside).
param([int]$Minutes = 0, [switch]$Auto)
$ErrorActionPreference = 'Continue'
$Root = Split-Path -Parent $PSScriptRoot
$SyncDir = Join-Path $Root 'sync'

$py = $null
foreach ($c in @('py', 'python')) {
  if (Get-Command $c -ErrorAction SilentlyContinue) { & $c --version *> $null; if ($LASTEXITCODE -eq 0) { $py = (Get-Command $c).Source; break } }
}
if (-not $py) {
  $found = Get-ChildItem -Path (Join-Path $env:LOCALAPPDATA 'Programs\Python') -Filter python.exe -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
  if ($found) { $py = $found.FullName }
}
if (-not $py) {
  Write-Host 'Python is not installed on this PC. Run SETUP-AUTO-SYNC.bat once, then try again.' -ForegroundColor Yellow
  exit 1
}
$env:PYTHONUNBUFFERED = '1'
$intake = Join-Path $Root 'tools\intake.py'

if ($Auto) {
  $log = Join-Path $SyncDir 'last-read.log'
  $err = Join-Path $SyncDir 'last-read.err.log'
  $p = Start-Process -FilePath $py -ArgumentList @(('"' + $intake + '"'), '--minutes', '25') -WindowStyle Hidden -PassThru `
         -RedirectStandardOutput $log -RedirectStandardError $err
  if (-not $p.WaitForExit(28 * 60 * 1000)) {
    & taskkill.exe /T /F /PID $p.Id *> $null
    Add-Content -Path $log -Value ('Cut off at ' + (Get-Date -Format 'HH:mm') + ': the reader hung on the file above. The next run carries on (a file it hangs on twice is set aside).')
  }
  exit 0
}

Write-Host ('Started at ' + (Get-Date -Format 'HH:mm:ss') + '. Each file gets a line with a bar; a slow file adds "still working" lines.')
Write-Host ''
$argv = @($intake, '--window')
if ($Minutes -gt 0) { $argv += @('--minutes', [string]$Minutes) }
& $py @argv 2>&1 | ForEach-Object { Write-Host ([string]$_) }
exit 0
