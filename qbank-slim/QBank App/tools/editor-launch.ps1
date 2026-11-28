# QBank Editor launcher - finds (or quietly sets up) Python with openpyxl, then starts
# editor\server.py, which opens the editor in its own window.
# Nothing is installed system-wide: if no usable Python is found, a private copy goes
# into .\buildtools\python the first time (about 25 MB).
$ErrorActionPreference = 'Stop'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

$Root   = Split-Path -Parent $PSScriptRoot        # the QBank App folder
$Cache  = Join-Path $Root 'buildtools'
$Server = Join-Path $Root 'editor\server.py'
$PyVer  = '3.12.7'

function Step($msg) { Write-Host ""; Write-Host ("=== " + $msg) -ForegroundColor Cyan }

function Works($exe, $pre, $code) {
    try {
        $null = & $exe @pre -c $code 2>&1
        return ($LASTEXITCODE -eq 0)
    } catch { return $false }
}

$py = $null; $pre = @()

# 1. the private copy, if an earlier run set one up
$Private = Join-Path $Cache 'python\python.exe'
if ((Test-Path $Private) -and (Works $Private @() 'import openpyxl')) { $py = $Private }

# 2. a Python already on this computer
if (-not $py) {
    foreach ($cand in @('py -3', 'python')) {
        $parts = $cand.Split(' '); $exe = $parts[0]; $args0 = @($parts | Select-Object -Skip 1)
        if (-not (Get-Command $exe -ErrorAction SilentlyContinue)) { continue }
        if (-not (Works $exe $args0 'import sys')) { continue }
        if (-not (Works $exe $args0 'import openpyxl')) {
            Step 'Installing openpyxl for your Python (once)'
            & $exe @args0 -m pip install --user --quiet openpyxl
        }
        if (Works $exe $args0 'import openpyxl') { $py = $exe; $pre = $args0; break }
    }
}

# 3. set up a private Python
if (-not $py) {
    Step ('Setting up a private Python ' + $PyVer + ' in buildtools (first run only)')
    New-Item -ItemType Directory -Force -Path $Cache | Out-Null
    $dir = Join-Path $Cache 'python'
    if (Test-Path $dir) { Remove-Item $dir -Recurse -Force }
    $zip = Join-Path $Cache 'python.zip'
    Write-Host '    downloading Python...'
    Invoke-WebRequest -Uri ('https://www.python.org/ftp/python/' + $PyVer + '/python-' + $PyVer + '-embed-amd64.zip') -OutFile $zip -UseBasicParsing
    Expand-Archive $zip -DestinationPath $dir
    Remove-Item $zip -Force
    $pth = Get-ChildItem $dir -Filter 'python*._pth' | Select-Object -First 1
    (Get-Content $pth.FullName) -replace '^#\s*import site', 'import site' | Set-Content $pth.FullName -Encoding ASCII
    $gp = Join-Path $Cache 'get-pip.py'
    Write-Host '    downloading pip...'
    Invoke-WebRequest -Uri 'https://bootstrap.pypa.io/get-pip.py' -OutFile $gp -UseBasicParsing
    & $Private $gp --no-warn-script-location --quiet
    Remove-Item $gp -Force
    Write-Host '    installing openpyxl...'
    & $Private -m pip install --quiet --no-warn-script-location openpyxl
    if (-not (Works $Private @() 'import openpyxl')) { throw 'Could not set up Python. Check the internet connection and run EDIT-BANK.bat again.' }
    $py = $Private
}

# A desktop shortcut, so the editor opens like any other program.
try {
    $lnk = Join-Path ([Environment]::GetFolderPath('Desktop')) 'QBank Editor.lnk'
    if (-not (Test-Path $lnk)) {
        $sh = New-Object -ComObject WScript.Shell
        $s = $sh.CreateShortcut($lnk)
        $s.TargetPath = Join-Path $Root 'EDIT-BANK.bat'
        $s.WorkingDirectory = $Root
        $s.WindowStyle = 7
        $ico = Join-Path $Root 'editor\ui\icon.ico'
        if (Test-Path $ico) { $s.IconLocation = $ico }
        $s.Description = 'Edit the ME board-exam question bank'
        $s.Save()
        Write-Host 'Added a "QBank Editor" shortcut to your desktop.'
    }
} catch { }

Step 'Starting QBank Editor'
Write-Host 'The editor opens in its own window. This console closes by itself when you close the editor.'
& $py @pre $Server
if ($LASTEXITCODE -ne 0) { throw 'The editor stopped with an error - see the messages above.' }
