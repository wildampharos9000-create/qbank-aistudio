@echo off
rem Double-click helper: drag the exported qbank-edits-*.json onto this file,
rem or run:  APPLY-EDITS.bat "path\to\qbank-edits.json"
rem Dry run first (shows changes, writes nothing):
python "%~dp0tools\apply-edits.py" %*
echo.
echo To actually write the changes, add --apply :  APPLY-EDITS.bat "file.json" --apply
pause
