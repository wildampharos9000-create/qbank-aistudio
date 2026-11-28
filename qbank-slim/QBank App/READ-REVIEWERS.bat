@echo off
title QBank - read the reviewer files
echo ============================================================
echo  QBank - read the reviewer files in "To extract"
echo   Free, on this PC. Finds the questions in new files and
echo   compares them with the question bank. Changes nothing in
echo   the workbook. Results: To extract\_READ\STATUS.md
echo   You can close this window at any time; it resumes later.
echo ============================================================
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\read-reviewers.ps1" %*
echo.
echo Finished. Open To extract\_READ\STATUS.md to see what was found.
pause
