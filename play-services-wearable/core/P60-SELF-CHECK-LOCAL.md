# microG Self-Check — Huawei P60 (LOCAL adb, no secrets)

Reference for **bc-40426758** while pairing OPW3. Attach a **text checklist** (OK / NOT OK) to every `[LOCAL]` PR comment per OWNER @7495485245.

Build under test: **`wear-os-debug-preview` @ `725a5ad3`** → P60: `com.google.android.gms-252432000-hw.apk` (SHA-256 w body release).

## Items (GMS app Self-Check UI)

Source: `SelfCheckFragment`, `RomSpoofSignatureChecks`, `InstalledPackagesChecks`, `PermissionCheckGroup`, `SystemChecks`.

| # | Group | Item | Fixable without root on P60? |
|---|-------|------|------------------------------|
| 1 | Signature spoofing | System spoofs signature (GMS digest = Google production SHA-1) | **Usually NO** on base **P60** (see below) |
| 2 | GMS packages | Google Play Services installed | YES (`pm list packages`) |
| 3 | GMS packages | Google Play Services **correct signature** | Same as (1) — needs OS spoof or accepts debug cert only in lab |
| 4 | GMS packages | Google Play Store installed | YES (optional for Wear; install `com.android.vending` if missing) |
| 5 | GMS packages | Play Store correct signature | Same as (1) |
| 6 | GMS packages | Google Services Framework installed | YES (`com.google.android.gsf`) |
| 7+ | Permissions | Location (coarse/fine/background), storage, GET_ACCOUNTS, POST_NOTIFICATIONS, READ_PHONE_STATE, RECEIVE_SMS | YES — adb + Settings |
| — | Permissions | Display over other apps (`SYSTEM_ALERT_WINDOW`) | YES — Settings intent |
| — | Permissions | Interact across profiles (API 30+) | YES if offered in UI |
| — | System | Battery optimizations disabled for GMS | YES — Settings + adb |

**Huawei-only (not separate Self-Check rows, required for stable GMS):** protected apps / App launch autostart, notification access for Wear media bridge — see script section.

## Signature spoofing — honest P60 verdict (CLOUD research)

microG **does not** implement spoofing; it **detects** whether the **OS** reports Google production cert for `com.google.android.gms`.

| Mechanism | What it is | P60 lab expectation |
|-----------|------------|---------------------|
| **`-hw` APK** (`fake-signature` huawei flavor) | Huawei **Differentiated Signature** — `com.huawei.signature.diff` service; GMS/Vending in `signature_want_fake` | Works on many **P60 Pro** builds; **standard P60** often **fails** same EMUI/region ([#2141](https://github.com/microg/GmsCore/issues/2141): C636 vs C10E, SKU gate). LOCAL already: spoof **NOT OK**, cert **Debug**, `FAKE_PACKAGE_SIGNATURE` unknown. |
| **`FAKE_PACKAGE_SIGNATURE`** (Lineage / custom ROM) | Framework patches `PackageManager` | Not on stock EMUI. |
| **`-lh` (Lighthouse / AppGallery)** | Unofficial hook; Malaysia/Thailand FAQ | May work on some global Huawei; **unverified** on this P60; still needs Self-Check green to count. |
| **Patched OHealth (signature gate only)** | Bypasses `GooglePlayServicesUtil` in **OHealth APK** | Does **not** turn Self-Check green; allows companion ↔ microG when stock OHealth blocks debug GMS (**Path C** in `OOBE-PAIRING-READINESS.md`). |

**Non-root paths that can still make (1)(3)(5) green:** only if Huawei enables differentiated signature on **this** unit (try latest EMUI/HarmonyOS update, verify Soft version per [Huawei microG FAQ](https://consumer.huawei.com/my/community/details/2023-12-21-updated-FAQ-of-microG-Service-and-microG-Companion/topicId_166413/)); or **`-lh`** if available and Self-Check passes after install.

**Do not** patch microG to lie in Self-Check (OWNER + upstream rejection).

**OWNER conflict:** “all items green” vs stock P60 reality → report checklist verbatim; Path C does not satisfy spoof rows.

## ADB / settings recipe (non-spoof items)

Replace `SERIAL` with `adb devices` id. Run as **single LOCAL writer** only.

```bash
# --- Versions in export ---
adb -s SERIAL shell dumpsys package com.google.android.gms | grep versionName
# microG → Wear OS → Export diagnostics → line gms_build_git_sha

PKG=com.google.android.gms

# Runtime permissions (Android 12+). Repeat denied lines after prompts.
adb -s SERIAL shell pm grant $PKG android.permission.ACCESS_FINE_LOCATION
adb -s SERIAL shell pm grant $PKG android.permission.ACCESS_COARSE_LOCATION
adb -s SERIAL shell pm grant $PKG android.permission.ACCESS_BACKGROUND_LOCATION
adb -s SERIAL shell pm grant $PKG android.permission.GET_ACCOUNTS
adb -s SERIAL shell pm grant $PKG android.permission.READ_PHONE_STATE
adb -s SERIAL shell pm grant $PKG android.permission.READ_EXTERNAL_STORAGE
adb -s SERIAL shell pm grant $PKG android.permission.WRITE_EXTERNAL_STORAGE
adb -s SERIAL shell pm grant $PKG android.permission.POST_NOTIFICATIONS
adb -s SERIAL shell pm grant $PKG android.permission.RECEIVE_SMS
adb -s SERIAL shell pm grant $PKG android.permission.BLUETOOTH_CONNECT
adb -s SERIAL shell pm grant $PKG android.permission.BLUETOOTH_SCAN
adb -s SERIAL shell pm grant $PKG android.permission.NEARBY_WIFI_DEVICES

# Battery optimization (may still need UI confirm on some EMUI)
adb -s SERIAL shell dumpsys deviceidle whitelist +$PKG

# Overlay + notification listener: open UI for OWNER if adb insufficient
adb -s SERIAL shell am start -a android.settings.action.MANAGE_OVERLAY_PERMISSION -d package:$PKG
adb -s SERIAL shell am start -a android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS
```

**Huawei protected apps / autostart** (manual + lab reference `grant-microg-huawei.ps1` on PC — not in repo):

1. Settings → Battery → App launch → **Google Play Services** / **microG Settings** → manage manually → enable auto-launch, secondary launch, run in background.
2. Settings → Apps → **Google Play Services** → Notifications ON; same for **OHealth** (`com.heytap.health.international`).
3. Keep Bluetooth + Location ON during pairing.

**Account / GCM:** Self-Check does not list “account registered” as a row, but OHealth needs GMS process healthy — add Google account in microG if push/login required; confirm no `wear_service_last_error` in export.

## Template for every `[LOCAL]` report

```
Self-Check (P60, build gms_build_git_sha=________):
[ ] System spoofs signature — OK / NOT OK
[ ] GMS installed — OK / NOT OK
[ ] GMS correct signature — OK / NOT OK
[ ] Play Store installed — OK / NOT OK / N/A
[ ] Play Store correct signature — OK / NOT OK / N/A
[ ] GSF installed — OK / NOT OK
[ ] Permissions (list any NOT OK): ________
[ ] Overlay — OK / NOT OK
[ ] Battery optimizations off — OK / NOT OK
Huawei autostart/protected: OK / NOT OK / partial
OHealth path: A stock / C signature-gate-only (sha1=________)
```