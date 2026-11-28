# Saves the work: updates the work record (_CONTEXT\STATE.md, logs\auto-changes.md, tools\context.py),
# then saves the project files to GitHub with Git (tools\git-save.ps1).
# Runs by itself every 30 minutes as the scheduled task "QBank Save Work" (-Auto: hidden,
# writes sync\last-save.log). By hand, with a message:
#   powershell -File tools\save-work.ps1 -Message "what changed"
param([switch]$Auto, [string]$Message = '')
$ErrorActionPreference = 'Continue'
$Root = Split-Path -Parent $PSScriptRoot
$SyncDir = Join-Path $Root 'sync'

# one at a time
try { $lock = [System.IO.File]::Open((Join-Path $SyncDir 'save.lock'), 'OpenOrCreate', 'ReadWrite', 'None') }
catch { Write-Host 'A save is already running; this one stops here.'; exit 0 }
if ($Auto) { try { Start-Transcript -Path (Join-Path $SyncDir 'last-save.log') -Force | Out-Null } catch { } }

$py = $null
foreach ($c in @('py', 'python')) {
  if (Get-Command $c -ErrorAction SilentlyContinue) { & $c --version *> $null; if ($LASTEXITCODE -eq 0) { $py = $c; break } }
}
Write-Host ('Saving the work at ' + (Get-Date -Format 'yyyy-MM-dd HH:mm'))
if ($py) {
  Write-Host 'Updating the work record (_CONTEXT\STATE.md)'
  & $py (Join-Path $PSScriptRoot 'context.py') 2>&1 | ForEach-Object { Write-Host ([string]$_) }
}
Write-Host 'Saving the project files to GitHub'
$ga = @('-NoProfile', '-ExecutionPolicy', 'Bypass', '-File', (Join-Path $PSScriptRoot 'git-save.ps1'))
if ($Message) { $ga += @('-Message', $Message) }
& powershell @ga 2>&1 | ForEach-Object { Write-Host ([string]$_) }

if ($Auto) { try { Stop-Transcript | Out-Null } catch { } }
$lock.Close()
exit 0
