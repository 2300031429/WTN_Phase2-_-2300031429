$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '..\Frontend\angular-app')
npm install
if ($LASTEXITCODE -ne 0) { throw 'npm install failed' }
npm start
