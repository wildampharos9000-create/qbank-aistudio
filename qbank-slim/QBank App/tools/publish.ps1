# QBank publish: rebuild the app data, then upload what changed to GitHub.
$ErrorActionPreference = 'Stop'
. (Join-Path $PSScriptRoot 'node-setup.ps1')
$Root = Split-Path -Parent $PSScriptRoot
Set-Location $Root
Write-Host ''
Write-Host '=== Building the app data' -ForegroundColor Cyan
& node (Join-Path $Root 'tools\build-data.js')
if ($LASTEXITCODE -ne 0) { throw 'build-data.js failed - read the message above.' }
Write-Host ''
Write-Host '=== Uploading to GitHub' -ForegroundColor Cyan
& node (Join-Path $Root 'tools\publish.js') @args
if ($LASTEXITCODE -ne 0) { throw 'Publishing failed - read the message above.' }
