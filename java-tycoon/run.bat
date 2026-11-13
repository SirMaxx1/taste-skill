@echo off
rem Baut und startet Code Tycoon. Braucht ein JDK ab Version 17.
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
    echo Kein JDK gefunden. Installiere ein JDK ab Version 17, z. B. von https://adoptium.net
    pause
    exit /b 1
)
if not exist out mkdir out
javac -encoding UTF-8 -d out src\tycoon\*.java
if errorlevel 1 (
    pause
    exit /b 1
)
java -cp out tycoon.Main
