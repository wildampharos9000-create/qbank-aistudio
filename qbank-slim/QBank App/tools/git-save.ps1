# Saves the project's own files (app code, tools, work record, skills) to GitHub with Git.
# Which files those are is decided by QBANK\.gitignore. The phone's folders on GitHub
# (app, bank, notes, sync) are not kept in this folder and are never touched here.
# Called at the end of tools\sync.ps1; can also be run by hand:
#   powershell -File tools\git-save.ps1 -Message "what changed"
# It never fails a sync: any problem is printed and the next run tries again.
param([string]$Message = '')
$ErrorActionPreference = 'Continue'
$Bank = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)

$git = $null
if (Get-Command git -ErrorAction SilentlyContinue) { $git = 'git' }
else {
  foreach ($p in @('C:\Program Files\Git\cmd\git.exe', (Join-Path $env:LOCALAPPDATA 'Programs\Git\cmd\git.exe'))) {
    if (Test-Path $p) { $git = $p; break }
  }
}
if (-not $git) { Write-Host 'Git is not installed; the project files were not saved to GitHub.'; exit 0 }
if (-not (Test-Path (Join-Path $Bank '.git'))) { Write-Host 'This folder is not linked to GitHub yet; nothing saved.'; exit 0 }

Push-Location $Bank
try {
  & $git add -A 2>&1 | Out-Null
  $changed = @(& $git diff --cached --name-only)
  # STATE.md and auto-changes.md are rewritten by every sync; alone they are not worth a version
  $real = @($changed | Where-Object { $_ -notin @('_CONTEXT/STATE.md', '_CONTEXT/logs/auto-changes.md') })
  if ($real.Count -eq 0) {
    if ($changed.Count) { & $git reset -q 2>&1 | Out-Null }
    Write-Host 'Project files: nothing new to save.'
  } else {
    if (-not $Message) {
      $names = ($real | Select-Object -First 3 | ForEach-Object { Split-Path $_ -Leaf }) -join ', '
      if ($real.Count -gt 3) { $names += ' and ' + ($real.Count - 3) + ' more' }
      $Message = 'Saved from the PC: ' + $names
    }
    & $git commit -q -m $Message 2>&1 | ForEach-Object { Write-Host ([string]$_) }
    Write-Host ('Project files: ' + $real.Count + ' changed file(s) saved as a new version.')
  }
  # send anything not on GitHub yet (this run's version, or an earlier one that could not go up)
  & $git fetch -q origin main 2>&1 | Out-Null
  $ahead = (& $git rev-list --count 'origin/main..HEAD')
  if ([int]$ahead -gt 0) {
    $ok = $false
    foreach ($try in 1..2) {
      & $git pull -q --rebase origin main 2>&1 | ForEach-Object { Write-Host ([string]$_) }
      if ($LASTEXITCODE -ne 0) { & $git rebase --abort 2>&1 | Out-Null; break }
      & $git push -q origin main 2>&1 | ForEach-Object { Write-Host ([string]$_) }
      if ($LASTEXITCODE -eq 0) { $ok = $true; break }
    }
    if ($ok) { Write-Host 'Project files: sent to GitHub.' }
    else { Write-Host 'Project files: saved on the PC but not sent to GitHub this time; the next sync tries again.' }
  } else {
    & $git merge -q --ff-only origin/main 2>&1 | Out-Null
  }
} finally { Pop-Location }
exit 0
