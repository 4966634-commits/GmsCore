# lab/ohealth-decompile-b49c

JADX / REA decompile z **LOCAL PC** (`oneplus-watch-app/rea-decompile`) dla CLOUD (bez apktool/jadx na VM).

## APK zrodlo (stock na telefonie przed gate-only reinstall)

| Pole | Wartosc |
|------|---------|
| Pakiet | `com.heytap.health.international` |
| versionName | `5.1.14` (splity z `pobrane-z-telefonu/20261205-172827/`) |
| Cert stock SHA-1 | `b58d9a4ce294abe1ab8e577d20233122b1a49199` (HeyTapTeam) |
| LOCAL gate-only cert | `OHealthPatch` / StuffNet — tylko patch `com.google.android.gms.common.GoogleSignatureVerifier` stub (`d.d(PackageInfo,Z)` -> true) |

**Nie mergowac do upstream PR #1** — branch laboratoryjny.

## Kluczowe klasy (sciezki pod `jadx-rea-ohealth/sources/`)

| Temat | Sciezka JADX |
|-------|----------------|
| GMS signature gate | `com/google/android/gms/common/GooglePlayServicesUtilLight.java`, `com/google/android/gms/common/zzn.java` |
| WatchOOBEOperator / status zegarka | `com/oplus/aiunit/vision/h1p.java` (+ wewnetrzne klasy `h1p$a`..`$c`) |
| Device tab (baner / connect UI) | `com/heytap/health/device/tab/itemview/wearable/DeviceInfoItem.java` |
| Face catalog / tarcze | `com/heytap/health/band/BandFaceServiceImpl.java`, `com/heytap/health/device/tab/watchface/` |
| Wear OS connect / OOBE UI | `com/heytap/health/watchpair/setting/wearos/conenct/WearosConnectActivity.java` |
| Parowanie | `com/heytap/health/devicepair/ui/devicepair/DevicePairActivity.java` |

## Watch APK (zegarek OPW3)

Ten drzewo = **telefon OHealth**. Logi `WatchOOBEOperator` + `status=34` na P60 mapuja na `h1p.java` (komunikacja OOBE telefon<->zegarek). Analiza binarna watch GMS/microG — osobno w GmsCore `play-services-wearable`.

## LOCAL skrypt gate-only (bez pelnego patch TOS/CDM)

`oneplus-watch-app/skrypty/patch-ohealth-signature-gate.ps1` — apktool tree `apktool-gate-only/`.

## GMS test P60 @ release 7bce5435

`wear-os-debug-preview` asset `-hw.apk` SHA-256: `a94f4d00645ee87d0701b67a35b4f37baea392e918945e8b1d02f7d9bbdd842e`