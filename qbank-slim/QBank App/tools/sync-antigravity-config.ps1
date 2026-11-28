<#
  sync-antigravity-config.ps1 - copy the master Antigravity subagent files into Desktop\ME REVIEW\.agents\agents\.

  Master copies:  QBank App\agents-antigravity\*.md (excluding README.md)
  Installed to:   ..\..\.agents\agents\ (i.e. Desktop\ME REVIEW\.agents\agents\)

  It only adds and replaces .md files matching the master folder. It never deletes anything else.
  Files are compared by content (MD5); it lists what it changed.

  Usage (from QBank App\tools, or anywhere):
    powershell -ExecutionPolicy Bypass -File sync-antigravity-config.ps1          copy what changed
    powershell -ExecutionPolicy Bypass -File sync-antigravity-config.ps1 -DryRun  only list what would change
#>
param(
  [switch]$DryRun,
  [string]$WorkspaceRoot = (Split-Path -Parent (Split-Path -Parent (Split-Path -Parent $PSScriptRoot)))
)

$ErrorActionPreference = 'Stop'
$app = Split-Path -Parent $PSScriptRoot
$agentsSrc = Join-Path $app 'agents-antigravity'
$agentsDst = Join-Path (Join-Path $WorkspaceRoot '.agents') 'agents'
$changed = New-Object System.Collections.Generic.List[string]

function Copy-IfDifferent([string]$from, [string]$to) {
  $same = $false
  if (Test-Path -LiteralPath $to) {
    $same = (Get-FileHash -LiteralPath $from -Algorithm MD5).Hash -eq (Get-FileHash -LiteralPath $to -Algorithm MD5).Hash
  }
  if (-not $same) {
    $changed.Add((Split-Path -Leaf $to)) | Out-Null
    if (-not $DryRun) {
      New-Item -ItemType Directory -Force -Path (Split-Path -Parent $to) | Out-Null
      Copy-Item -LiteralPath $from -Destination $to -Force
    }
  }
}

Get-ChildItem -LiteralPath $agentsSrc -Filter *.md -File | Where-Object { $_.Name -ne 'README.md' } | ForEach-Object {
  Copy-IfDifferent $_.FullName (Join-Path $agentsDst $_.Name)
}

if ($changed.Count -eq 0) { Write-Host 'Already in step. Nothing to copy.' }
else {
  $verb = if ($DryRun) { 'Would copy' } else { 'Copied' }
  Write-Host ("{0} {1} file(s) to {2}:" -f $verb, $changed.Count, $agentsDst)
  $changed | ForEach-Object { Write-Host "  $_" }
}
