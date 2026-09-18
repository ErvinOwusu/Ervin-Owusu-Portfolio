param([Parameter(Mandatory = $true)][string]$JdkBin)
$ErrorActionPreference = 'Stop'
$demoBuildDirectory = Join-Path ([System.IO.Path]::GetTempPath()) ('woodland-build-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path $demoBuildDirectory | Out-Null
$demoSources = (Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot 'source') -Filter '*.java').FullName
& (Join-Path $JdkBin 'javac.exe') --release 8 -encoding UTF-8 -d $demoBuildDirectory $demoSources
if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }
& (Join-Path $JdkBin 'jar.exe') --create --file (Join-Path $PSScriptRoot 'woodland.jar') -C $demoBuildDirectory .
if ($LASTEXITCODE -ne 0) { throw 'JAR packaging failed.' }
Write-Output 'Rebuilt woodland.jar.'
