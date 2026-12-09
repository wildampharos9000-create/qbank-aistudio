@echo off
rem Puts the files prepared in the cloud (QBANK\_CONTEXT\PC-PENDING) in their places on this PC.
rem Old copies are moved to _Archive, nothing is deleted. Safe to run twice.
cd /d "%~dp0tools"
echo Checking what will be copied...
py apply_pc_pending.py
echo.
set /p ok=Copy the files now? (Y/N) 
if /i "%ok%"=="Y" py apply_pc_pending.py --apply
echo.
pause
