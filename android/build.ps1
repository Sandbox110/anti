param([string] $Sdk = $env:ANDROID_HOME, [string] $Java = $env:JAVA_HOME)
$ErrorActionPreference = "Stop"
$toolsDir = Join-Path (Split-Path $PSScriptRoot) '.android-tools'
if (!$Sdk) { $Sdk = Join-Path $toolsDir 'sdk' }
if (!$Java) { $Java = Join-Path $toolsDir 'jdk' }
$tools = Join-Path $Sdk 'build-tools\36.0.0'
$api = Join-Path $Sdk 'platforms\android-36\android.jar'
$env:JAVA_HOME = $Java
$bin = Join-Path $Java 'bin'

function Invoke-BuildTool([string] $Tool) {
    & $Tool @args
    if ($LASTEXITCODE -ne 0) { throw "$Tool failed ($LASTEXITCODE)" }
}

$work = Join-Path $PSScriptRoot 'build'
$job = Join-Path $work ([Guid]::NewGuid().ToString("N"))
$generated = Join-Path $job 'generated'
$classes = Join-Path $job 'classes'
New-Item -ItemType Directory -Force -Path $generated,$classes | Out-Null
$apk = Join-Path $work 'ANTI-0.apk'

Invoke-BuildTool "$tools\aapt2.exe" compile --dir "$PSScriptRoot\res" -o "$job\resources.zip"
Invoke-BuildTool "$tools\aapt2.exe" link -I $api -o "$job\resources.apk" --java $generated --manifest "$PSScriptRoot\AndroidManifest.xml" "$job\resources.zip"
$sources = (Get-ChildItem "$PSScriptRoot\src",$generated -Recurse -Filter '*.java').FullName
Invoke-BuildTool "$bin\javac.exe" -encoding UTF-8 --release 8 -cp $api -d $classes @sources
Invoke-BuildTool "$bin\jar.exe" cf "$job\app.jar" -C $classes .
Invoke-BuildTool "$bin\java.exe" -cp "$tools\lib\d8.jar" com.android.tools.r8.D8 --min-api 26 --lib $api --output $job "$job\app.jar"
Invoke-BuildTool "$bin\jar.exe" uf "$job\resources.apk" -C $job classes.dex
Invoke-BuildTool "$tools\zipalign.exe" -f 4 "$job\resources.apk" "$job\aligned.apk"

# Keep the key outside the repo. Windows protects the password for the current account.
$keys = Join-Path $env:LOCALAPPDATA 'ANTI\signing'
$key = Join-Path $keys 'anti.jks'
$secret = Join-Path $keys 'key.dpapi'
New-Item -ItemType Directory -Force -Path $keys | Out-Null
try {
    if (!(Test-Path $secret)) {
        if (Test-Path $key) { throw "Existing key has no corresponding password file." }
        $bytes = New-Object byte[] 32
        $rng = [Security.Cryptography.RandomNumberGenerator]::Create()
        $rng.GetBytes($bytes)
        $rng.Dispose()
        ConvertTo-SecureString ([Convert]::ToBase64String($bytes)) -AsPlainText -Force |
            ConvertFrom-SecureString | Set-Content $secret
    }
    $password = Get-Content $secret | ConvertTo-SecureString
    $env:ANTI_SIGN_PASS = (New-Object System.Net.NetworkCredential('', $password)).Password
    if (!(Test-Path $key)) {
        Invoke-BuildTool "$bin\keytool.exe" -genkeypair -keystore $key '-storepass:env' ANTI_SIGN_PASS -alias anti -keyalg RSA -keysize 3072 -validity 10000 -dname "CN=ANTI"
    }
    Invoke-BuildTool "$bin\java.exe" -jar "$tools\lib\apksigner.jar" sign --ks $key --ks-pass env:ANTI_SIGN_PASS --ks-key-alias anti --out $apk "$job\aligned.apk"
} finally {
    Remove-Item Env:ANTI_SIGN_PASS -ErrorAction SilentlyContinue
}
Invoke-BuildTool "$bin\java.exe" -jar "$tools\lib\apksigner.jar" verify --verbose $apk
Write-Output $apk
