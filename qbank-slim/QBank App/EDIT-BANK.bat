@echo off
title QBank Editor
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\editor-launch.ps1"
if errorlevel 1 pause
