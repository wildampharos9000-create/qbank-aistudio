@echo off
title QBank APK builder
echo ============================================================
echo  QBank - one-click APK build
echo  First run downloads build tools (~1 GB) - later runs are fast.
echo  If a step is quiet for 20 seconds, a "still working" line
echo  shows it has not stopped.
echo ============================================================
echo.
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\with-progress.ps1" build-apk.ps1
echo.
pause
