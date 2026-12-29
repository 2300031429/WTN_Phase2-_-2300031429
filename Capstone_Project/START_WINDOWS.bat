@echo off
setlocal
cd /d "%~dp0"
call BUILD_REACT.bat
if errorlevel 1 goto done
cd /d "%~dp0Backend"
call mvn clean package
if errorlevel 1 goto done
powershell -NoProfile -Command "if (-not $env:DB_PASSWORD) { $env:DB_PASSWORD=(New-Object System.Net.NetworkCredential('',(Read-Host 'MySQL password' -AsSecureString))).Password }; java -jar target/examflow-1.0.jar"
:done
pause
