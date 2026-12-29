param([switch]$Gateway,[switch]$Secure)
$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '..\Frontend\react-app')
$env:VITE_BACKEND_MODE = if ($Gateway -or $Secure) { 'gateway' } else { 'monolith' }
$env:VITE_AUTH_REQUIRED = if ($Secure) { 'true' } else { 'false' }
npm install
if ($LASTEXITCODE -ne 0) { throw 'npm install failed' }
npm run dev
