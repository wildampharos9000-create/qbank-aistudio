# QBank live preview - serves web\ over http://localhost:<port>, opens the browser,
# and auto-refreshes the page whenever you rebuild (any file under web\ changes).
# No installs: uses built-in PowerShell + .NET. Close this window to stop.
$ErrorActionPreference = 'Stop'
$Root = Split-Path -Parent $PSScriptRoot
$WebDir = Join-Path $Root 'web'
if (-not (Test-Path (Join-Path $WebDir 'index.html'))) {
  Write-Host "Could not find web\index.html next to this script (expected: $WebDir)." -ForegroundColor Red
  exit 1
}

$mime = @{
  '.html'='text/html; charset=utf-8'; '.js'='application/javascript; charset=utf-8';
  '.css'='text/css; charset=utf-8'; '.json'='application/json; charset=utf-8';
  '.png'='image/png'; '.jpg'='image/jpeg'; '.jpeg'='image/jpeg'; '.gif'='image/gif';
  '.svg'='image/svg+xml'; '.webp'='image/webp'; '.ico'='image/x-icon';
  '.woff'='font/woff'; '.woff2'='font/woff2'; '.ttf'='font/ttf'; '.map'='application/json'
}

$listener = $null
$port = 0
foreach ($p in 8080,8081,8090,3000,5500) {
  try {
    $tryL = [System.Net.HttpListener]::new()
    $tryL.Prefixes.Add("http://localhost:$p/")
    $tryL.Start()
    $listener = $tryL; $port = $p; break
  } catch { if ($tryL) { $tryL.Close() } }
}
if ($port -eq 0) { Write-Host "No free port available (tried 8080, 8081, 8090, 3000, 5500)." -ForegroundColor Red; exit 1 }

$url = "http://localhost:$port/"
Write-Host ""
Write-Host "  QBank preview is live:  $url" -ForegroundColor Green
Write-Host "  A browser window will open automatically."
Write-Host "  Rebuild anytime (edit web files / run build-data) - the page auto-refreshes."
Write-Host "  Phone view: press F12, click the phone/tablet icon in the toolbar."
Write-Host "  Stop the server: close this window."
Write-Host ""
Start-Process $url

$reload = '<script>(function(){var last=null;function tick(){fetch("/__mtime",{cache:"no-store"}).then(function(r){return r.text();}).then(function(t){if(last===null){last=t;}else if(t!==last){location.reload();}}).catch(function(){});}setInterval(tick,1000);})();</script>'

function Get-MaxMtime {
  param($dir)
  $max = [long]0
  Get-ChildItem -Path $dir -Recurse -File -ErrorAction SilentlyContinue | ForEach-Object {
    $t = $_.LastWriteTimeUtc.Ticks
    if ($t -gt $max) { $max = $t }
  }
  return $max
}

$webFull = [IO.Path]::GetFullPath($WebDir)
while ($listener.IsListening) {
  $res = $null
  try {
    $ctx = $listener.GetContext()
    $req = $ctx.Request
    $res = $ctx.Response
    $path = [System.Uri]::UnescapeDataString($req.Url.AbsolutePath)

    if ($path -eq '/__mtime') {
      $b = [Text.Encoding]::UTF8.GetBytes((Get-MaxMtime $WebDir).ToString())
      $res.ContentType = 'text/plain'; $res.Headers['Cache-Control']='no-store'
      $res.OutputStream.Write($b,0,$b.Length); $res.Close(); continue
    }

    if ($path -eq '/' -or $path.EndsWith('/')) { $path = $path + 'index.html' }
    $rel = $path.TrimStart('/').Replace('/', [IO.Path]::DirectorySeparatorChar)
    $full = [IO.Path]::GetFullPath((Join-Path $WebDir $rel))
    if (-not $full.StartsWith($webFull)) { $res.StatusCode=403; $res.Close(); continue }

    if (-not (Test-Path $full -PathType Leaf)) {
      $res.StatusCode=404; $b=[Text.Encoding]::UTF8.GetBytes('Not found'); $res.OutputStream.Write($b,0,$b.Length); $res.Close(); continue
    }

    $ext = [IO.Path]::GetExtension($full).ToLower()
    $ct = $mime[$ext]; if (-not $ct) { $ct = 'application/octet-stream' }
    $res.ContentType = $ct
    $res.Headers['Cache-Control'] = 'no-store'

    if ($ext -eq '.html') {
      $html = [IO.File]::ReadAllText($full)
      if ($html -match '</body>') { $html = $html -replace '</body>', ($reload + '</body>') } else { $html = $html + $reload }
      $bytes = [Text.Encoding]::UTF8.GetBytes($html)
    } else {
      $bytes = [IO.File]::ReadAllBytes($full)
    }
    $res.ContentLength64 = $bytes.Length
    $res.OutputStream.Write($bytes,0,$bytes.Length)
    $res.Close()
  } catch {
    if ($res) { try { $res.StatusCode = 500; $res.Close() } catch {} }
  }
}
