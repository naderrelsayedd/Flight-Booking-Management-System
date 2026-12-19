@echo off
echo Compiling Flight Booking Management System...
if not exist bin mkdir bin
javac -d bin -sourcepath src src\Main.java src\models\*.java src\system\*.java src\files\*.java src\gui\*.java
if %ERRORLEVEL% EQU 0 (
    if not exist resources mkdir resources
    if exist resources\makarem_logo.png (
        echo Logo found in resources folder.
    ) else (
        echo Tip: Place makarem_logo.png in the resources folder.
    )
    echo Compilation successful!
    echo Run: run.bat
) else (
    echo Compilation failed.
)
pause
