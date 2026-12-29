@echo off
setlocal
cd /d "%~dp0Frontend"
call npm install
if errorlevel 1 exit /b 1
call npm run build
if errorlevel 1 exit /b 1
echo React built. Refresh the backend project in Eclipse.
