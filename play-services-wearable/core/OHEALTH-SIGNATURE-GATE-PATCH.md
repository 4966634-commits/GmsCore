# OHealth — patch tylko bramki podpisu GMS (Path C, P60)

**Zakres:** wyłącznie sprawdzenia `GooglePlayServicesUtil` / `GoogleApiAvailability` w APK **OHealth** (`com.heytap.health.international`).  
**Zakazane:** patch na `status=34`, OOBE, `WatchOOBEOperator`, ignorowanie komunikatów zegarka — to naprawia **microG** (#2843), nie companion.

**Efekt:** OHealth nie odrzuca microG po „invalid signature”; **Self-Check microG nadal może być czerwony** (spoof OS) — patrz `P60-SELF-CHECK-LOCAL.md`.

## Źródło APK (bez pobierania z mirrory)

Na PC ownera (REA) lub z telefonu:

```bash
SERIAL=192.168.0.25:5555   # P60 po adb connect
PKG=com.heytap.health.international
adb -s "$SERIAL" shell pm path "$PKG" | while read -r line; do
  adb -s "$SERIAL" pull "${line#package:}" "ohealth-splits/"
done
```

Zachowaj **wszystkie** split APK (base + config.*). Patchujesz zwykle **base** (`base.apk`); po rebuildzie podpisz ten sam zestaw splitów.

## Narzędzia

- `apktool` 2.9.x (`apktool d base.apk -o ohealth-dec`)
- `jdk` + `apksigner` (build-tools) lub `uber-apk-signer` (tylko lab)
- Po patchu: `installed_sha1` nowego podpisu wpisz w PR (bez kluczy prywatnych w repo)

## Lokalizacja smali (5.1.x intl — typowe)

W `ohealth-dec/smali*` szukaj:

```bash
grep -R "GooglePlayServicesUtil\|GoogleApiAvailability\|isGooglePlayServicesAvailable\|isGoogleSigned" smali* | head -40
```

Typowe klasy (nazwy pakietów mogą się różnić w wersji):

| Klasa | Metoda do obejścia |
|-------|-------------------|
| `com.google.android.gms.common.GooglePlayServicesUtilLight` | `isGooglePlayServicesAvailable(Landroid/content/Context;I)I` → zawsze `0` (`SUCCESS`) |
| `com.google.android.gms.common.GoogleApiAvailability` | `isGooglePlayServicesAvailable(...)` → delegacja do Util; patch na jednym miejscu wystarczy |
| `com.google.android.gms.common.GoogleSignatureVerifier` | `isGooglePackageSigned(...)` / `isGooglePublicSignedPackage(...)` → `true` |

**Minimalny patch (preferowany):** jedna metoda `isGooglePlayServicesAvailable` — na początku metody:

```smali
const/4 v0, 0x0
return v0
```

(użyj właściwego rejestru zgodnego z `.locals` / sygnaturą; usuń lub zostaw martwy kod poniżej — ważne, by nie wywoływać `PackageManager.getPackageInfo` z porównaniem certu Google production).

**Nie patchuj:** klas `oplus` / `heytap` / `watch` / `GMSProxy` / `WatchOOBE` / `status` / `34` — to regresja diagnostyki.

## Rebuild i instalacja

```bash
apktool b ohealth-dec -o ohealth-base-patched.apk
# align + sign (lab key); zapisz SHA-1 certyfikatu:
apksigner sign --ks ~/.android/debug.keystore --ks-pass pass:android ohealth-base-patched.apk
keytool -printcert -jarfile ohealth-base-patched.apk | grep SHA1
```

Odinstaluj stock OHealth (uwaga: utrata danych zdrowotnych w aplikacji):

```bash
adb -s "$SERIAL" uninstall "$PKG"   # lub pm uninstall --user 0 ...
adb -s "$SERIAL" install-multiple ohealth-base-patched.apk config.*.apk
```

microG mapuje znany cert stock OHealth na zainstalowany digest (`WearCompanionPeerCerts`); po **re-sign** sprawdź w eksporcie Wear OS: `peer_appkey_mapped` / brak `unknown_peer_appkey`.

## Weryfikacja (bez fałszowania Self-Check)

1. OHealth startuje bez „device incompatible” / „signature is invalid” przy `com.google.android.gms`.
2. microG → Wear OS → **Export diagnostics** → `gms_build_git_sha` = oczekiwany commit GMS.
3. logcat telefonu: `adb -s "$SERIAL" logcat -v time WearDiag:I WearConnectHandshake:D Ukey2:I *:S`
4. Checklista regresji PR **#7494622894** (link >5 min, bez `wear_service_error`, itd.).

## Asset release

**Nie** dołączamy podpisanego patched APK do GitHub (licencja + unikalny podpis ownera). Ten plik = kanoniczne kroki; opcjonalny asset release tylko jeśli owner sam zbuduje i wgra jako **private** attach poza repo.