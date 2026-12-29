param([switch]$MySQL,[switch]$Secure,[switch]$Kafka)
$ErrorActionPreference='Stop'
$backend=(Resolve-Path (Join-Path $PSScriptRoot '..\Backend')).Path
if(-not (Get-Command mvn -ErrorAction SilentlyContinue)) {throw 'Install Maven and add it to PATH.'}
if(-not (Get-Command java -ErrorAction SilentlyContinue)) {throw 'Install JDK 21.'}
Set-Location $backend
mvn -DskipTests package
if ($LASTEXITCODE -ne 0) {throw 'Maven package failed. Review the terminal before proceeding.'}
if ($Secure -and -not $env:CAMPUS_JWT_SECRET) {
 $secret = New-Object byte[] 48
 $rng=[System.Security.Cryptography.RandomNumberGenerator]::Create()
 $rng.GetBytes($secret);$rng.Dispose()
 $env:CAMPUS_JWT_SECRET=[Convert]::ToBase64String($secret)
}
$modules=@('eureka-server','student-service','course-service','marks-service','api-gateway')
foreach($m in $modules){
 $profiles=@()
 if($MySQL -and $m -in @('student-service','course-service','marks-service')){$profiles+='mysql'}
 if($Secure -and $m -ne 'eureka-server'){$profiles+='secure'}
 $argList=@('-jar',(Join-Path $backend "$m\target\$m-1.0.0.jar"))
 if($profiles.Count){$argList+="--spring.profiles.active=$($profiles -join ',')"}
 if($Kafka -and $m -in @('student-service','marks-service')){$argList+='--campus.kafka.enabled=true'}
 $quoted=$argList | ForEach-Object {'"'+$_+'"'}
 $command = '& java '+($quoted -join ' ')
 $encoded = [Convert]::ToBase64String([Text.Encoding]::Unicode.GetBytes($command))
 Start-Process powershell -ArgumentList @('-NoExit','-EncodedCommand',$encoded) -WorkingDirectory $backend
 if($m -eq 'eureka-server'){Start-Sleep 12}else{Start-Sleep 3}
}
Write-Host 'Services launched in separate windows. Check each console and Eureka before using Gateway.'
Write-Host 'Close the service windows to stop. For React run Start-React.ps1 -Gateway (or -Secure).'
