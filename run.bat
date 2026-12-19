@echo off
if not exist bin (
    echo Please run compile.bat first.
    pause
    exit /b 1
)
cd /d %~dp0
java -cp bin Main
pause
