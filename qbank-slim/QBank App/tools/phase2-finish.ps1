# Finishes Phase 2 of a pipeline run by itself (free: the PC, PowerPoint and Gemini's free key only).
# One round: confirm (fresh list of what needs what), PowerPoint copies of decks the reading program found
# few questions in, the Gemini maps still missing (stops before the daily safety cap; failed tries cost
# nothing), confirm again, then one status line. When nothing is pending any more, phase2.py writes
# SOURCES\To extract\_READ\PHASE2-DONE.txt and later rounds do nothing.
#   -Auto   the "QBank Phase 2 Finish" scheduled task (every 30 minutes, hidden). Log: sync\last-phase2.log
#           (one status line per round is also kept in sync\phase2-rounds.log).
# By hand: powershell -ExecutionPolicy Bypass -File phase2-finish.ps1
param([switch]$Auto)
$ErrorActionPreference = 'Continue'
$Root = Split-Path -Parent $PSScriptRoot
$SyncDir = Join-Path $Root 'sync'
$Read = Join-Path (Split-Path -Parent (Split-Path -Parent $Root)) 'SOURCES\To extract\_READ'
$Flag = Join-Path $Read 'PHASE2-DONE.txt'
$env:PYTHONUNBUFFERED = '1'
$env:PYTHONIOENCODING = 'utf-8'
$py = (Get-Command py -ErrorAction SilentlyContinue).Source
if (-not $py) { $py = (Get-Command python -ErrorAction SilentlyContinue).Source }
$p2 = Join-Path $PSScriptRoot 'phase2.py'
$log = Join-Path $SyncDir 'last-phase2.log'
$rounds = Join-Path $SyncDir 'phase2-rounds.log'

function Step($what, [string[]]$a) {
  Add-Content -Encoding UTF8 -Path $log -Value ('--- ' + (Get-Date -Format 'HH:mm') + ' ' + $what)
  & $py -W ignore $p2 @a 2>&1 | ForEach-Object { "$_" } | Out-File -Append -Encoding utf8 -FilePath $log
}

Set-Content -Encoding UTF8 -Path $log -Value ('Phase 2 finish round started ' + (Get-Date -Format 'yyyy-MM-dd HH:mm'))
if (Test-Path $Flag) {
  Add-Content -Encoding UTF8 -Path $log -Value 'Phase 2 is already complete (PHASE2-DONE.txt). Nothing to do.'
  exit 0
}
Set-Location $PSScriptRoot
Step 'confirm' @('confirm')
Step 'PowerPoint copies' @('ppt', '--go')
Step 'Gemini maps' @('gemini', '--go')
Step 'confirm' @('confirm')
$line = (& $py -W ignore $p2 status 2>&1 | ForEach-Object { "$_" }) -join "`n"
Add-Content -Encoding UTF8 -Path $log -Value $line
Add-Content -Encoding UTF8 -Path $rounds -Value ($line.Trim())
exit 0
