@echo off
title QBank - sync
rem Stops a sync that is already running, then syncs the phone, the workbook and the app.
rem The same sync also runs by itself every 30 minutes (scheduled task "QBank Sync").
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\sync.ps1" %*
pause
