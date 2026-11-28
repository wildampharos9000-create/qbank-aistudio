# Makes sure a Node.js is available. Uses one on PATH if there is one; otherwise downloads
# a private copy into buildtools\node (nothing is installed system-wide).
# Dot-source it:  . (Join-Path $PSScriptRoot 'node-setup.ps1')
$NodeVersion = 'v22.11.0'
$AppRoot = Split-Path -Parent $PSScriptRoot
$NodeDir = Join-Path $AppRoot 'buildtools\node'
if (-not (Get-Command node -ErrorAction SilentlyContinue)) {
    if (-not (Test-Path (Join-Path $NodeDir 'node.exe'))) {
        Write-Host ''
        Write-Host ('=== Getting Node.js ' + $NodeVersion + ' (about 30 MB, first time only)') -ForegroundColor Cyan
        [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
        $cache = Join-Path $AppRoot 'buildtools'
        New-Item -ItemType Directory -Force -Path $cache | Out-Null
        $zip = Join-Path $cache 'node.zip'
        $url = 'https://nodejs.org/dist/' + $NodeVersion + '/node-' + $NodeVersion + '-win-x64.zip'
        Write-Host ('    downloading ' + $url)
        Invoke-WebRequest -Uri $url -OutFile $zip -UseBasicParsing
        $tmp = Join-Path $cache 'nodetmp'
        if (Test-Path $tmp) { Remove-Item $tmp -Recurse -Force }
        Expand-Archive $zip -DestinationPath $tmp
        $inner = Get-ChildItem $tmp -Directory | Select-Object -First 1
        if (Test-Path $NodeDir) { Remove-Item $NodeDir -Recurse -Force }
        Move-Item $inner.FullName $NodeDir
        Remove-Item $tmp -Recurse -Force -ErrorAction SilentlyContinue
        Remove-Item $zip -Force
    }
    $env:Path = $NodeDir + ';' + $env:Path
}
