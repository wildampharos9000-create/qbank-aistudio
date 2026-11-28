@echo off
title QBank - check the card types and where cards are filed
echo ============================================================
echo  QBank - check card types and filing
echo   Free, on this PC, no AI service. Close Excel first.
echo   1. Reads every card in MASTER Question Bank.xlsx
echo   2. Works out each card's type (problem solving or theory)
echo   3. Lists cards that look filed under the wrong topic
echo   Nothing is written until you answer Y at the end.
echo   Takes about 2 to 6 minutes. Each step shows a bar.
echo ============================================================
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0tools\classify-cards.ps1" %*
echo.
echo Finished. The list is in: QBank App\classify\SUGGESTIONS.xlsx
pause
