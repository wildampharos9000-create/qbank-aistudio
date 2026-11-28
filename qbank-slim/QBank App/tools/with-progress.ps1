# Runs another script of this folder and adds a "still working" line whenever it has been quiet
# for 20 seconds, so a long step (a download, a build) never looks frozen.
#   powershell -File tools\with-progress.ps1 build-apk.ps1
param([Parameter(Mandatory = $true)][string]$Script)
$ErrorActionPreference = 'Continue'
$target = Join-Path $PSScriptRoot $Script
$js = Join-Path $PSScriptRoot 'progress.js'
$node = $null
if (Get-Command node -ErrorAction SilentlyContinue) { $node = 'node' }
else {
  $local = Join-Path (Split-Path -Parent $PSScriptRoot) 'buildtools\node\node.exe'
  if (Test-Path $local) { $node = $local }
}
Write-Host ('Started at ' + (Get-Date -Format 'HH:mm:ss') + '.')
if ($node -and (Test-Path $js)) {
  & $node $js '--every' '20' '--' 'powershell' '-NoProfile' '-ExecutionPolicy' 'Bypass' '-File' $target 2>&1 | ForEach-Object { Write-Host ([string]$_) }
} else {
  & powershell -NoProfile -ExecutionPolicy Bypass -File $target
}
$code = $LASTEXITCODE
Write-Host ('Finished at ' + (Get-Date -Format 'HH:mm:ss') + '.')
exit $code
