# Checks the card type and the filing of every card, by hand, in a window.
# Free and on this PC only. It asks before it writes anything into the workbook.
$ErrorActionPreference = 'Continue'
$Root = Split-Path -Parent $PSScriptRoot

$py = $null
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
  Write-Host 'Python is not installed on this PC. Run SETUP-AUTO-SYNC.bat once, then try again.' -ForegroundColor Yellow
  exit 1
}
Write-Host ('Started at ' + (Get-Date -Format 'HH:mm:ss') + '.')
Write-Host ''
$env:PYTHONUNBUFFERED = '1'
$env:PYTHONIOENCODING = 'utf-8'
& $py (Join-Path $Root 'tools\classify.py') --ask
exit 0
