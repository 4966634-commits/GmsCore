# P60 GMS deploy — cursor/wear-os-companion-b49c @ 9883ac428 (account-match + fix #13)
# Run on GIGABYTE-1HT8269 (LAN adb 192.168.0.25:5555). install -r only; never uninstall GMS.
$ErrorActionPreference = "Continue"
$ADB = "C:\Android\adb.exe"
$Serial = "192.168.0.25:5555"
$ExpectedCertSha256 = "ff4ace5ef6ac2cc64324a5f1bf745ce2d27b77c79a785a7686004555ab2fefce"
$ExpectedGitShort = "9883ac428"
$ReportDir = "G:\CURSORWORKSPACE\PROJEKTY\CURSOR\oneplus-watch-app\raporty\p60-deploy-9883ac428"
$StatusPath = Join-Path $ReportDir "DEPLOY-STATUS.txt"
$ExpectedGitFull = "9883ac428da092dbf6cdc788d43dbacc12d20306"

function Resolve-GmsCoreRoot {
    $candidates = @(
        "G:\CURSORWORKSPACE\PROJEKTY\CURSOR\GmsCore",
        "E:\ELFON_CURSOR\GmsCore",
        "G:\CURSORWORKSPACE\PROJEKTY\GmsCore"
    )
    foreach ($p in $candidates) {
        if (Test-Path (Join-Path $p "gradlew.bat")) { return $p }
    }
    return $null
}

function Invoke-Adb {
    param([Parameter(ValueFromRemainingArguments)] [string[]] $AdbArgs)
    & $ADB -s $Serial @AdbArgs
}

function Find-BuildTools {
    @(
        "$env:LOCALAPPDATA\Android\Sdk\build-tools\*\apksigner.bat",
        "C:\Android\Sdk\build-tools\*\apksigner.bat"
    ) | ForEach-Object { Get-Item $_ -ErrorAction SilentlyContinue } | Sort-Object FullName -Descending | Select-Object -First 1
}

New-Item -ItemType Directory -Force -Path $ReportDir | Out-Null
$sb = New-Object System.Text.StringBuilder
[void]$sb.AppendLine("=== P60 deploy 9883ac428 account-match ===")
[void]$sb.AppendLine("timestamp: $(Get-Date -Format o)")
[void]$sb.AppendLine("machine: $env:COMPUTERNAME")
[void]$sb.AppendLine("")

$connectOut = & $ADB connect $Serial 2>&1 | Out-String
$devicesOut = & $ADB devices -l 2>&1 | Out-String
[void]$sb.AppendLine("--- adb connect ---")
[void]$sb.AppendLine($connectOut.TrimEnd())
[void]$sb.AppendLine($devicesOut.TrimEnd())
$deviceOk = $devicesOut -match [regex]::Escape($Serial) -and $devicesOut -match "device"

$ks = Join-Path $env:USERPROFILE ".android\debug.keystore"
$keytoolOut = & keytool -list -v -keystore $ks -alias androiddebugkey -storepass android -keypass android 2>&1 | Out-String
[void]$sb.AppendLine("--- debug.keystore ---")
[void]$sb.AppendLine($keytoolOut.TrimEnd())
$certOk = $keytoolOut -match $ExpectedCertSha256
[void]$sb.AppendLine("cert_sha256_ok: $certOk")
[void]$sb.AppendLine("")

if (-not $deviceOk) {
    [void]$sb.AppendLine("ABORT: P60 $Serial not device")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    exit 3
}
if (-not $certOk) {
    [void]$sb.AppendLine("ABORT: debug.keystore SHA-256 mismatch (need P60-compatible ff4ace5e key)")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    exit 5
}

$GmsCoreRoot = Resolve-GmsCoreRoot
[void]$sb.AppendLine("gms_core_root: $GmsCoreRoot")
if (-not $GmsCoreRoot) {
    [void]$sb.AppendLine("ABORT: GmsCore repo not found (clone 4966634-commits/GmsCore)")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    exit 8
}

Push-Location $GmsCoreRoot
git fetch origin cursor/wear-os-companion-b49c 2>&1 | Out-Null
git checkout cursor/wear-os-companion-b49c 2>&1 | Out-Null
git pull origin cursor/wear-os-companion-b49c 2>&1 | Out-Null
$head = (git rev-parse HEAD 2>&1 | Out-String).Trim()
[void]$sb.AppendLine("git_head: $head")
if ($head -ne $ExpectedGitFull) {
    git checkout $ExpectedGitFull 2>&1 | Out-Null
    $head = (git rev-parse HEAD 2>&1 | Out-String).Trim()
    [void]$sb.AppendLine("git_head_after_checkout: $head")
}
$env:GRADLE_MICROG_VERSION_WITHOUT_GIT = "1"
& .\gradlew.bat :play-services-core:assembleMapboxHuaweiDebug "-PwearBuildGitSha=$ExpectedGitShort"
$buildExit = $LASTEXITCODE
Pop-Location

$apk = Get-ChildItem -Path (Join-Path $GmsCoreRoot "play-services-core\build\outputs\apk\mapboxHuawei\debug") -Filter "*-hw.apk" -ErrorAction SilentlyContinue | Select-Object -First 1
[void]$sb.AppendLine("--- gradle build ---")
[void]$sb.AppendLine("exit: $buildExit")
[void]$sb.AppendLine("apk: $($apk.FullName)")
if (-not $apk -or $buildExit -ne 0) {
    [void]$sb.AppendLine("ABORT: build failed or APK missing")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    exit 6
}

$apksigner = Find-BuildTools
if ($apksigner) {
    $verifyOut = & $apksigner.FullName verify --print-certs $apk.FullName 2>&1 | Out-String
    [void]$sb.AppendLine("--- apksigner verify ---")
    [void]$sb.AppendLine($verifyOut.TrimEnd())
}

$installOut = (Invoke-Adb install -r $apk.FullName 2>&1 | Out-String)
[void]$sb.AppendLine("--- adb install -r ---")
[void]$sb.AppendLine($installOut.TrimEnd())
$installOk = $installOut -match "Success"
[void]$sb.AppendLine("install_ok: $installOk")

$postVer = (Invoke-Adb shell dumpsys package com.google.android.gms 2>&1 | Select-String -Pattern "versionName|versionCode").OutString
[void]$sb.AppendLine("--- post version ---")
[void]$sb.AppendLine($postVer.TrimEnd())

$logWear = (Invoke-Adb logcat -d -t 200 2>&1 | Select-String -Pattern "account_match|WearDiag|WearConnect" -CaseSensitive:$false).OutString
[void]$sb.AppendLine("--- phone log snippet ---")
[void]$sb.AppendLine($logWear.TrimEnd())

$watchSerial = "H631104000083F1E01L3"
$watchList = & $ADB devices -l 2>&1 | Out-String
if ($watchList -match $watchSerial) {
    $wlog = (& $ADB -s $watchSerial logcat -d -t 80 2>&1 | Select-String -Pattern "Account|migration|BluetoothServer" -CaseSensitive:$false).OutString
    [void]$sb.AppendLine("--- watch log snippet ---")
    [void]$sb.AppendLine($wlog.TrimEnd())
}

[void]$sb.AppendLine("READY_PAIRING: $installOk")
$sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
exit $(if ($installOk) { 0 } else { 7 })