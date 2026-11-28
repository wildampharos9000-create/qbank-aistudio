# QBank APK build - provisions JDK 17, Android SDK, Gradle into .\buildtools, then builds.
# Everything is self-contained; nothing is installed system-wide.
$ErrorActionPreference = 'Stop'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

$Root  = Split-Path -Parent $PSScriptRoot        # project root (folder containing BUILD-APK.bat)
$Cache = Join-Path $Root 'buildtools'
$Sdk   = Join-Path $Cache 'sdk'
New-Item -ItemType Directory -Force -Path $Cache | Out-Null

function Step($msg) { Write-Host ""; Write-Host ("=== " + $msg) -ForegroundColor Cyan }

function Download($url, $out) {
    Write-Host ("    downloading " + $url)
    Invoke-WebRequest -Uri $url -OutFile $out -UseBasicParsing
}

# ---------- 1. JDK 17 ----------
$JdkDir = Join-Path $Cache 'jdk'
if (-not (Test-Path (Join-Path $JdkDir 'bin\java.exe'))) {
    Step 'Getting JDK 17 (Adoptium)'
    $zip = Join-Path $Cache 'jdk.zip'
    Download 'https://api.adoptium.net/v3/binary/latest/17/ga/windows/x64/jdk/hotspot/normal/eclipse' $zip
    $tmp = Join-Path $Cache 'jdktmp'
    if (Test-Path $tmp) { Remove-Item $tmp -Recurse -Force }
    Expand-Archive $zip -DestinationPath $tmp
    $inner = Get-ChildItem $tmp -Directory | Select-Object -First 1
    Move-Item $inner.FullName $JdkDir
    Remove-Item $tmp -Recurse -Force -ErrorAction SilentlyContinue
    Remove-Item $zip -Force
} else { Step 'JDK 17 already present' }
$env:JAVA_HOME = $JdkDir
$env:Path = "$JdkDir\bin;$env:Path"

# ---------- 2. Android cmdline-tools ----------
$SdkMgr = Join-Path $Sdk 'cmdline-tools\latest\bin\sdkmanager.bat'
if (-not (Test-Path $SdkMgr)) {
    Step 'Getting Android command-line tools'
    $zip = Join-Path $Cache 'cmdtools.zip'
    Download 'https://dl.google.com/android/repository/commandlinetools-win-11076708_latest.zip' $zip
    $tmp = Join-Path $Cache 'cmdtmp'
    if (Test-Path $tmp) { Remove-Item $tmp -Recurse -Force }
    Expand-Archive $zip -DestinationPath $tmp
    New-Item -ItemType Directory -Force -Path (Join-Path $Sdk 'cmdline-tools') | Out-Null
    Move-Item (Join-Path $tmp 'cmdline-tools') (Join-Path $Sdk 'cmdline-tools\latest')
    Remove-Item $tmp -Recurse -Force -ErrorAction SilentlyContinue
    Remove-Item $zip -Force
} else { Step 'Android command-line tools already present' }

# ---------- 3. SDK components ----------
if (-not (Test-Path (Join-Path $Sdk 'platforms\android-34'))) {
    Step 'Accepting licenses and installing SDK 34 (platform + build-tools)'
    $yes = ("y`r`n" * 40)
    $yes | & $SdkMgr --licenses --sdk_root=$Sdk | Out-Null
    & $SdkMgr --sdk_root=$Sdk 'platform-tools' 'platforms;android-34' 'build-tools;34.0.0'
    if ($LASTEXITCODE -ne 0) { throw 'sdkmanager failed' }
} else { Step 'Android SDK 34 already present' }

# ---------- 4. Gradle ----------
$GradleBat = Join-Path $Cache 'gradle\gradle-8.7\bin\gradle.bat'
if (-not (Test-Path $GradleBat)) {
    Step 'Getting Gradle 8.7'
    $zip = Join-Path $Cache 'gradle.zip'
    Download 'https://services.gradle.org/distributions/gradle-8.7-bin.zip' $zip
    Expand-Archive $zip -DestinationPath (Join-Path $Cache 'gradle')
    Remove-Item $zip -Force
} else { Step 'Gradle already present' }

# ---------- 5. Copy web app into android assets ----------
# Java sources live in android-src (the real folder is too deep for some sync tools).
$JavaDst = Join-Path $Root 'android\app\src\main\java\com\john\qbank'
$JavaSrc = Join-Path $Root 'android-src'
if (Test-Path $JavaSrc) {
    Step 'Copying the Android shell sources'
    New-Item -ItemType Directory -Force -Path $JavaDst | Out-Null
    Copy-Item (Join-Path $JavaSrc '*.java') $JavaDst -Force
    if (Test-Path (Join-Path $JavaSrc 'AndroidManifest.xml')) {
        Copy-Item (Join-Path $JavaSrc 'AndroidManifest.xml') (Join-Path $Root 'android\app\src\main\AndroidManifest.xml') -Force
    }
}
# Node.js runs the data build (a private copy is downloaded if the PC has none).
. (Join-Path $PSScriptRoot 'node-setup.ps1')
# Fresh app data (questions, notes, reviewers, drills) from the workbook and the vault.
Step 'Building the app data'
& node (Join-Path $Root 'tools\build-data.js')
if ($LASTEXITCODE -ne 0) { throw 'build-data.js failed - scroll up for the error.' }
# The manifest records which version is built in, so the phone only downloads newer files.
Step 'Writing the update manifest'
& node (Join-Path $Root 'tools\publish.js') --manifest-only
if ($LASTEXITCODE -ne 0) { Write-Host '    (node not found - the APK will download every file on its first update)' }
Step 'Copying web app into android assets'
$Assets = Join-Path $Root 'android\app\src\main\assets\www'
if (Test-Path $Assets) { Remove-Item $Assets -Recurse -Force }
New-Item -ItemType Directory -Force -Path $Assets | Out-Null
Copy-Item (Join-Path $Root 'web\*') $Assets -Recurse

# ---------- 6. Build ----------
Step 'Building APK (first build downloads the Android Gradle plugin - please wait)'
Set-Content -Path (Join-Path $Root 'android\local.properties') -Value ("sdk.dir=" + $Sdk.Replace('\','/'))
Push-Location (Join-Path $Root 'android')
try {
    & $GradleBat assembleDebug --no-daemon
    if ($LASTEXITCODE -ne 0) { throw 'Gradle build failed - scroll up for the error.' }
} finally { Pop-Location }

# ---------- 7. Deliver ----------
$apk  = Join-Path $Root 'android\app\build\outputs\apk\debug\app-debug.apk'
$dest = Join-Path $Root 'QBank.apk'
Copy-Item $apk $dest -Force
Step 'DONE - APK ready:'
Write-Host ("    " + $dest) -ForegroundColor Green
Write-Host ""
Write-Host "To install on your phone:"
Write-Host "  1. Copy QBank.apk to the phone (USB cable, Google Drive, or messaging app)."
Write-Host "  2. Open the file on the phone and allow 'install from unknown sources' when asked."
Write-Host "  3. Launch QBank. All questions and primers are inside the app - no internet needed."
Write-Host "  4. Later updates: run PUBLISH.bat on the PC; the phone downloads them when QBank opens."
