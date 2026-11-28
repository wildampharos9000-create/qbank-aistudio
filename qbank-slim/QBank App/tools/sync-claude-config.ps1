<#
  sync-claude-config.ps1 - copy the master skills and helper files into Claude Code's folder.

  Master copies:  QBank App\skills\*  and  QBank App\agents\*.md
  Installed to:   C:\Users\mqrkd\.claude\skills\  and  C:\Users\mqrkd\.claude\agents\

  It only adds and replaces files. It never deletes anything in the .claude folder.
  Files are compared by content; it lists what it changed. __pycache__ is skipped.

  Usage (from QBank App\tools, or anywhere):
    powershell -ExecutionPolicy Bypass -File sync-claude-config.ps1            copy what changed
    powershell -ExecutionPolicy Bypass -File sync-claude-config.ps1 -DryRun    only list what would change
    powershell -ExecutionPolicy Bypass -File sync-claude-config.ps1 -Zip       also rebuild the skill .zip files
                                                                               (for uploading to Claude web/Cowork;
                                                                               forward-slash paths, no __pycache__)
#>
param(
  [switch]$DryRun,
  [switch]$Zip,
  [string]$ClaudeHome = (Join-Path $env:USERPROFILE '.claude')
)

$ErrorActionPreference = 'Stop'
$app = Split-Path -Parent $PSScriptRoot
$skillsSrc = Join-Path $app 'skills'
$agentsSrc = Join-Path $app 'agents'
$skillsDst = Join-Path $ClaudeHome 'skills'
$agentsDst = Join-Path $ClaudeHome 'agents'
$changed = New-Object System.Collections.Generic.List[string]

function Copy-IfDifferent([string]$from, [string]$to) {
  $same = $false
  if (Test-Path -LiteralPath $to) {
    $same = (Get-FileHash -LiteralPath $from -Algorithm MD5).Hash -eq (Get-FileHash -LiteralPath $to -Algorithm MD5).Hash
  }
  if (-not $same) {
    $changed.Add($to.Substring($ClaudeHome.Length + 1)) | Out-Null
    if (-not $DryRun) {
      New-Item -ItemType Directory -Force -Path (Split-Path -Parent $to) | Out-Null
      Copy-Item -LiteralPath $from -Destination $to -Force
    }
  }
}

# skills: every folder under skills\ (each has a SKILL.md)
Get-ChildItem -LiteralPath $skillsSrc -Directory | ForEach-Object {
  $skillDir = $_.FullName
  Get-ChildItem -LiteralPath $skillDir -Recurse -File |
    Where-Object { $_.FullName -notmatch '[\\/]__pycache__[\\/]' -and $_.Extension -ne '.pyc' } |
    ForEach-Object {
      $rel = $_.FullName.Substring($skillsSrc.Length + 1)
      Copy-IfDifferent $_.FullName (Join-Path $skillsDst $rel)
    }
}

# agents: the .md files
Get-ChildItem -LiteralPath $agentsSrc -Filter *.md -File | Where-Object { $_.Name -ne 'README.md' } | ForEach-Object {
  Copy-IfDifferent $_.FullName (Join-Path $agentsDst $_.Name)
}

if ($changed.Count -eq 0) { Write-Host 'Already in step. Nothing to copy.' }
else {
  $verb = if ($DryRun) { 'Would copy' } else { 'Copied' }
  Write-Host ("{0} {1} file(s):" -f $verb, $changed.Count)
  $changed | ForEach-Object { Write-Host "  $_" }
}

if ($Zip) {
  Add-Type -AssemblyName System.IO.Compression
  Add-Type -AssemblyName System.IO.Compression.FileSystem
  Get-ChildItem -LiteralPath $skillsSrc -Directory | ForEach-Object {
    $name = $_.Name
    $zipPath = Join-Path $skillsSrc "$name.zip"
    # declauding comes from a plugin and was never uploaded as a zip; only rebuild zips that already exist
    if (-not (Test-Path -LiteralPath $zipPath)) { return }
    if ($DryRun) { Write-Host "Would rebuild $name.zip"; return }
    Remove-Item -LiteralPath $zipPath -Force
    $fs = [System.IO.File]::Open($zipPath, 'Create')
    $archive = New-Object System.IO.Compression.ZipArchive($fs, [System.IO.Compression.ZipArchiveMode]::Create)
    try {
      $base = $_.FullName.Substring($skillsSrc.Length + 1)
      Get-ChildItem -LiteralPath $_.FullName -Recurse -File |
        Where-Object { $_.FullName -notmatch '[\\/]__pycache__[\\/]' -and $_.Extension -ne '.pyc' } |
        ForEach-Object {
          $entry = $_.FullName.Substring($skillsSrc.Length + 1).Replace('\', '/')
          [System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($archive, $_.FullName, $entry) | Out-Null
        }
    } finally { $archive.Dispose(); $fs.Dispose() }
    Write-Host "Rebuilt $name.zip"
  }
}
