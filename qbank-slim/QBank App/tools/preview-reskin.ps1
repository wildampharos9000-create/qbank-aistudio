# QBank 2027 Reskin live preview - serves reskin-preview\ overlaid on web\ over http://localhost:<port>
# Does NOT modify web\ and will NEVER sync to the phone app.
param([switch]$NoBrowser)
$ErrorActionPreference = 'Stop'
$Root = Split-Path -Parent $PSScriptRoot
$WebDir = Join-Path $Root 'web'
$ReskinDir = Join-Path $Root 'reskin-preview'
if (-not (Test-Path (Join-Path $ReskinDir 'index.html'))) {
  Write-Host "Could not find reskin-preview\index.html (expected: $ReskinDir)." -ForegroundColor Red
  exit 1
}
if (-not (Test-Path (Join-Path $WebDir 'index.html'))) {
  Write-Host "Could not find web\index.html (expected: $WebDir)." -ForegroundColor Red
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
foreach ($p in 8082,8083,8091,3001,5501) {
  try {
    $tryL = [System.Net.HttpListener]::new()
    $tryL.Prefixes.Add("http://localhost:$p/")
    $tryL.Start()
    $listener = $tryL; $port = $p; break
  } catch { if ($tryL) { $tryL.Close() } }
}
if ($port -eq 0) { Write-Host "No free port available (tried 8082, 8083, 8091, 3001, 5501)." -ForegroundColor Red; exit 1 }

$url = "http://localhost:$port/"
Write-Host ""
Write-Host "  QBank 2027 Reskin preview is live:  $url" -ForegroundColor Green
Write-Host "  Overlaying reskin-preview\ onto web\ (real phone app untouched)."
Write-Host "  Edit reskin-preview\ files - the page auto-refreshes."
Write-Host "  Stop the server: close this window."
Write-Host ""
if (-not $NoBrowser) { Start-Process $url }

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

$reskinFull = [IO.Path]::GetFullPath($ReskinDir)
$webFull = [IO.Path]::GetFullPath($WebDir)

while ($listener.IsListening) {
  $res = $null
  try {
    $ctx = $listener.GetContext()
    $req = $ctx.Request
    $res = $ctx.Response
    $path = [System.Uri]::UnescapeDataString($req.Url.AbsolutePath)

    if ($path -eq '/__mtime') {
      $b = [Text.Encoding]::UTF8.GetBytes((Get-MaxMtime $ReskinDir).ToString())
      $res.ContentType = 'text/plain'; $res.Headers['Cache-Control'] = 'no-store'
      $res.OutputStream.Write($b,0,$b.Length); $res.Close(); continue
    }

    if ($path -eq '/' -or $path.EndsWith('/')) { $path = $path + 'index.html' }
    $rel = $path.TrimStart('/').Replace('/', [IO.Path]::DirectorySeparatorChar)

    $full = $null
    $candReskin = [IO.Path]::GetFullPath((Join-Path $ReskinDir $rel))
    if ($candReskin.StartsWith($reskinFull) -and (Test-Path $candReskin -PathType Leaf)) {
      $full = $candReskin
    } else {
      $candWeb = [IO.Path]::GetFullPath((Join-Path $WebDir $rel))
      if ($candWeb.StartsWith($webFull) -and (Test-Path $candWeb -PathType Leaf)) {
        $full = $candWeb
      } elseif (-not $candWeb.StartsWith($webFull)) {
        $res.StatusCode = 403; $res.Close(); continue
      }
    }

    if (-not $full) {
      $res.StatusCode = 404; $b = [Text.Encoding]::UTF8.GetBytes('Not found'); $res.OutputStream.Write($b,0,$b.Length); $res.Close(); continue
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
