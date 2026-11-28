@echo off
title QBank live preview
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\preview-server.ps1"
pause
