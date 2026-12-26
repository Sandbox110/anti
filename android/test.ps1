param([string] $Java = $env:JAVA_HOME)
$ErrorActionPreference = 'Stop'
if (!$Java) { $Java = Join-Path (Split-Path $PSScriptRoot) '.android-tools\jdk' }
$classes = Join-Path $PSScriptRoot 'build\tests'
New-Item -ItemType Directory -Path $classes -Force | Out-Null
& "$Java\bin\javac.exe" -encoding UTF-8 -d $classes "$PSScriptRoot\src\vn\anti\gate\Ticket.java" "$PSScriptRoot\tests\TicketTest.java"
if ($LASTEXITCODE -ne 0) { throw 'Cannot compile tests' }
& "$Java\bin\java.exe" -cp $classes vn.anti.gate.TicketTest
if ($LASTEXITCODE -ne 0) { throw 'Tests failed' }
