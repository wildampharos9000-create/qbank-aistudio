@echo off
title QBank - set up automatic sync
echo ============================================================
echo  QBank - one-time setup of the automatic sync
echo  Installs Python if needed, then makes Windows run the sync
echo  every 30 minutes in the background.
echo ============================================================
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\setup-auto-sync.ps1"
if errorlevel 1 (
  echo.
  echo Something failed - read the message above.
) else (
  echo.
  echo Done. Nothing else to run: the PC now syncs by itself.
)
pause
