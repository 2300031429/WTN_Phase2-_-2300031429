param([switch]$MySQL)
$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '..\Backend')
if ($MySQL) { mvn -pl monolith spring-boot:run "-Dspring-boot.run.profiles=mysql" }
else { mvn -pl monolith spring-boot:run }
