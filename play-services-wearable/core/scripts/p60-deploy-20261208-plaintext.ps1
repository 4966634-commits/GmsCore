# P60 GMS deploy — wear-os-debug-preview-plaintext-connect (37d1a91a6 target)
# Run on GIGABYTE-1HT8269 (LAN to 192.168.0.25:5555). Do NOT open OHealth or pair watch.
$ErrorActionPreference = "Continue"
$ADB = "C:\Android\adb.exe"
$Serial = "192.168.0.25:5555"
$ReportDir = "G:\CURSORWORKSPACE\PROJEKTY\CURSOR\oneplus-watch-app\raporty\p60-deploy-20261208-plaintext"
$ApkUrl = "https://github.com/4966634-commits/GmsCore/releases/download/wear-os-debug-preview-plaintext-connect/com.google.android.gms-252432000-hw.apk"
$ApkPath = Join-Path $ReportDir "com.google.android.gms-252432000-hw.apk"
# Rebuild at 37d1a91a6 with --no-configuration-cache (correct manifest); old release asset had stale d5fc64c68.
$ExpectedSha = "d94874137c2543a26777274e1e31d98cc8154af9b8b44535925f5837d34e43dd"
$ExpectedGitShort = "37d1a91a6"
$RollbackRef = "C:\Users\Public\op7gms\rollback-huawei-20261208\gms-before-252432-hw.apk"
$StatusPath = Join-Path $ReportDir "DEPLOY-STATUS.txt"
$LogFull = Join-Path $ReportDir "logcat-full.txt"
$LogFiltered = Join-Path $ReportDir "logcat-wear-filtered.txt"
$Transcript = Join-Path $ReportDir "deploy-transcript.txt"

New-Item -ItemType Directory -Force -Path $ReportDir | Out-Null
Start-Transcript -Path $Transcript -Force | Out-Null

function Invoke-Adb {
    param([Parameter(ValueFromRemainingArguments)] [string[]] $AdbArgs)
    & $ADB -s $Serial @AdbArgs
}

$sb = New-Object System.Text.StringBuilder
[void]$sb.AppendLine("=== P60 plaintext-connect deploy ===")
[void]$sb.AppendLine("timestamp: $(Get-Date -Format o)")
[void]$sb.AppendLine("machine: $env:COMPUTERNAME")
[void]$sb.AppendLine("rollback_ref: $RollbackRef")
[void]$sb.AppendLine("")

Write-Host "STEP 1: adb connect"
$connectOut = & $ADB connect $Serial 2>&1 | Out-String
$devicesOut = & $ADB devices -l 2>&1 | Out-String
[void]$sb.AppendLine("--- STEP 1 adb connect ---")
[void]$sb.AppendLine($connectOut.TrimEnd())
[void]$sb.AppendLine("--- adb devices -l ---")
[void]$sb.AppendLine($devicesOut.TrimEnd())
[void]$sb.AppendLine("")

$deviceOk = $devicesOut -match [regex]::Escape($Serial) -and $devicesOut -match "device"

Write-Host "STEP 2: APK download + SHA-256"
if (-not (Test-Path $ApkPath)) {
    Invoke-WebRequest -Uri $ApkUrl -OutFile $ApkPath -UseBasicParsing
}
$hash = (Get-FileHash -Path $ApkPath -Algorithm SHA256).Hash.ToLower()
[void]$sb.AppendLine("--- STEP 2 APK ---")
[void]$sb.AppendLine("apk_path: $ApkPath")
[void]$sb.AppendLine("sha256: $hash")
[void]$sb.AppendLine("sha256_expected: $ExpectedSha")
$shaOk = $hash -eq $ExpectedSha
[void]$sb.AppendLine("sha256_ok: $shaOk")
[void]$sb.AppendLine("")
if (-not $shaOk) {
    [void]$sb.AppendLine("ABORT: SHA-256 mismatch")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    Stop-Transcript | Out-Null
    exit 2
}

$aaptPre = @(
    "$env:LOCALAPPDATA\Android\Sdk\build-tools\*\aapt.exe",
    "C:\Android\Sdk\build-tools\*\aapt.exe"
) | ForEach-Object { Get-Item $_ -ErrorAction SilentlyContinue } | Sort-Object FullName -Descending | Select-Object -First 1
$apkGitShort = $null
if ($aaptPre) {
    $xmlPre = & $aaptPre.FullName dump xmltree $ApkPath AndroidManifest.xml 2>&1 | Out-String
    if ($xmlPre -match 'build_git_sha_short.*?="([^"]+)"') { $apkGitShort = $Matches[1] }
    [void]$sb.AppendLine("aapt_apk_build_git_short: $apkGitShort")
}
if ($apkGitShort -notlike "*$ExpectedGitShort*") {
    [void]$sb.AppendLine("ABORT: APK manifest build_git_sha_short=$apkGitShort expected $ExpectedGitShort (release may need rebuild)")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    Stop-Transcript | Out-Null
    exit 4
}

if (-not $deviceOk) {
    [void]$sb.AppendLine("ABORT: device $Serial not in 'device' state")
    $sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
    Stop-Transcript | Out-Null
    exit 3
}

Write-Host "STEP 3: pre-install dumpsys"
$preVer = (Invoke-Adb shell dumpsys package com.google.android.gms 2>&1 | Select-String -Pattern "version").OutString
$preGit = (Invoke-Adb shell dumpsys package com.google.android.gms 2>&1 | Select-String -Pattern "git|build_git").OutString
$grepSha = (Invoke-Adb shell "grep -a build_git_sha /data/app/*/com.google.android.gms*/base.apk 2>/dev/null | head -3" 2>&1 | Out-String)
[void]$sb.AppendLine("--- STEP 3 pre-install ---")
[void]$sb.AppendLine($preVer.TrimEnd())
[void]$sb.AppendLine($preGit.TrimEnd())
[void]$sb.AppendLine("grep_apk: $($grepSha.TrimEnd())")
[void]$sb.AppendLine("")

Write-Host "STEP 4: install"
$installOut = (Invoke-Adb install -r $ApkPath 2>&1 | Out-String)
[void]$sb.AppendLine("--- STEP 4 install ---")
[void]$sb.AppendLine($installOut.TrimEnd())
$installOk = $installOut -match "Success"
[void]$sb.AppendLine("install_ok: $installOk")
[void]$sb.AppendLine("")

Write-Host "STEP 5: post-install verify"
$postVer = (Invoke-Adb shell dumpsys package com.google.android.gms 2>&1 | Select-String -Pattern "versionName|versionCode").OutString
[void]$sb.AppendLine("--- STEP 5 post-install version ---")
[void]$sb.AppendLine($postVer.TrimEnd())

$gitShaFound = $null
$aapt = @(
    "$env:LOCALAPPDATA\Android\Sdk\build-tools\*\aapt.exe",
    "C:\Android\Sdk\build-tools\*\aapt.exe"
) | ForEach-Object { Get-Item $_ -ErrorAction SilentlyContinue } | Sort-Object FullName -Descending | Select-Object -First 1
if ($aapt) {
    $xml = & $aapt.FullName dump xmltree $ApkPath AndroidManifest.xml 2>&1 | Out-String
    if ($xml -match 'build_git_sha_short.*?="([^"]+)"') { $gitShaFound = $Matches[1] }
    elseif ($xml -match 'build_git_sha.*?="([^"]+)"') { $gitShaFound = $Matches[1].Substring(0, [Math]::Min(12, $Matches[1].Length)) }
    [void]$sb.AppendLine("aapt_apk_build_git_short: $gitShaFound")
}
$pmPath = (Invoke-Adb shell pm path com.google.android.gms 2>&1 | Out-String).Trim()
[void]$sb.AppendLine("pm_path: $pmPath")
$pulled = Join-Path $ReportDir "base-pulled.apk"
if ($pmPath -match "package:(.+)") {
    $remote = $Matches[1].Trim()
    $pullOut = (Invoke-Adb pull $remote $pulled 2>&1 | Out-String)
    [void]$sb.AppendLine("adb_pull: $($pullOut.TrimEnd())")
    if ((Test-Path $pulled) -and $aapt) {
        $xml2 = & $aapt.FullName dump xmltree $pulled AndroidManifest.xml 2>&1 | Out-String
        if ($xml2 -match 'build_git_sha_short.*?="([^"]+)"') { $gitShaFound = $Matches[1] }
        [void]$sb.AppendLine("aapt_installed_build_git_short: $gitShaFound")
    }
}
[void]$sb.AppendLine("expected_git_short: $ExpectedGitShort")
[void]$sb.AppendLine("gms_build_git_sha_ok: $($gitShaFound -like "*$ExpectedGitShort*")")
[void]$sb.AppendLine("")

Write-Host "STEP 6: ukey2 / wear debug toggles"
[void]$sb.AppendLine("--- STEP 6 ukey2 ---")
[void]$sb.AppendLine("note: 37d1a91a6 bonded path forces ukey2=OFF in WearRfcommHandshakePolicy (no adb toggle required).")
[void]$sb.AppendLine("skipped: microg wear settings activity (not required for this build).")
[void]$sb.AppendLine("")

Write-Host "STEP 7: logcat capture"
Invoke-Adb logcat -c 2>&1 | Out-Null
$procFull = Start-Process -FilePath $ADB -ArgumentList @("-s", $Serial, "logcat", "-v", "time") -RedirectStandardOutput $LogFull -RedirectStandardError (Join-Path $ReportDir "logcat-full.err") -WindowStyle Hidden -PassThru
$filterArgs = @(
    "-s", $Serial, "logcat", "-v", "time",
    "WearDiag:I", "BtWearableConnection:V", "WearConnectHandshake:D", "Ukey2:I",
    "DMLog.WatchOOBEOperator:I", "bt_rfcomm:I", "*:S"
)
$procFilt = Start-Process -FilePath $ADB -ArgumentList $filterArgs -RedirectStandardOutput $LogFiltered -RedirectStandardError (Join-Path $ReportDir "logcat-wear-filtered.err") -WindowStyle Hidden -PassThru
[void]$sb.AppendLine("--- STEP 7 logcat ---")
[void]$sb.AppendLine("logcat_full: $LogFull")
[void]$sb.AppendLine("logcat_filtered: $LogFiltered")
[void]$sb.AppendLine("logcat_full_pid: $($procFull.Id)")
[void]$sb.AppendLine("logcat_filtered_pid: $($procFilt.Id)")
[void]$sb.AppendLine("")

$ready = $installOk -and $procFull -and $procFilt
if ($ready) {
    [void]$sb.AppendLine("GOTOWE DO PAROWANIA")
} else {
    [void]$sb.AppendLine("NOT_READY: install_ok=$installOk logcat=$($procFull -ne $null)")
}

$sb.ToString() | Set-Content -Path $StatusPath -Encoding UTF8
Write-Host "Wrote $StatusPath"
Stop-Transcript | Out-Null