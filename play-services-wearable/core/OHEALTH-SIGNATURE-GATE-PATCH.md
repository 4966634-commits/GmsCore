# OHealth — patch tylko bramki podpisu GMS (Path C, P60)

**Zakres (Path C):**
1. **GMS gate:** `GooglePlayServicesUtil` / `GoogleApiAvailability` — microG nie jest „Google production”.
2. **Własny podpis APK (EnvChecker):** po re-sign stock OHealth **wyłącza się cicho** (~1–2 s, iAware CrashClean) jeśli nie ma patcha — patrz sekcja **EnvChecker** poniżej. To nadal **bramka podpisu**, nie zmiana Wear/OOBE.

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

## Gate-only komplet — OHealth 5.1.14 intl (LOCAL `apktool-gate-only/`)

Źródło JADX: gałąź `lab/ohealth-decompile-b49c` (README). Skrypt PC: `oneplus-watch-app/skrypty/patch-ohealth-signature-gate.ps1`.

**Obowiązkowe 2 bramki** (bez tego gate-only na P60 nie wystartuje):

| # | Plik smali (typowo `smali_classes3` / `smali_classes8`) | Metoda | Patch |
|---|----------------------------------------------------------|--------|--------|
| 1 GMS | `com/google/android/gms/common/d.smali` (jadx `GoogleSignatureVerifier` → klasa `d`) | `d(Landroid/content/pm/PackageInfo;Z)Z` | na początku: `const/4 v0, 0x1` + `return v0` (LOCAL już robi w gate-only) |
| 2 **własny APK** | `com/oplus/aiunit/vision/sy6.smali` (**EnvChecker**) | `f(Landroid/content/Context;)V` | na początku: `return-void` |

Opcjonalnie, jeśli nadal „invalid signature” przy microG: `com/google/android/gms/common/c.smali` → `isGooglePlayServicesAvailable(Landroid/content/Context;I)I` → `const/4 v0, 0x0` + `return v0` (jadx deleguje przez `c`, nie `UtilLight`).

```bash
grep -R "doOnCheckFailed\|GooglePlayServicesUtil\|->d(Landroid/content/pm/PackageInfo;Z)Z" smali*/
```

**Nie patchuj:** `GMSProxy`, `WatchOOBE` / `h1p`, `status` / `34`, logika parowania.

### Certyfikaty (nie mylić w PR)

| | SHA-1 (skrót) |
|---|----------------|
| Stock na telefonie (HeyTapTeam, lab pull) | `b58d9a4…` |
| Wire / watch peer (microG `WearCompanionPeerCerts`) | `114b6eca…` |
| Gate-only re-sign (np. OHealthPatch) | `c07c6474…` — wymaga **sy6** + **d.d** |

### EnvChecker — własny podpis APK (5.1.14 intl, jadx `rea-decompile`)

| | |
|---|---|
| **Klasa** | `com.oplus.aiunit.vision.sy6` (log **EnvChecker**) |
| **Wywołanie** | `uy6.a(context, …)` → `sy6.e()` zawsze woła `f(context)` **przed** odszyfrowaniem stringów z `BuildConfig` |
| **Mechanizm** | `PackageManager.getPackageInfo(own, signing flags)` → SHA1 certów vs oczekiwane `tg0.j/k/l` (`appSignature*`) |
| **API 33+ (P60)** | Wymaga **2** wpisów w `signingInfo.getSigningCertificateHistory()` + dopasowanie hashy; pojedynczy cert po `apksigner` → log `sig count` → **`c0f.k("doOnCheckFailed")`** → `Process.killProcess` (często **bez** Java stack w logcat) |
| **Stock SHA-1** | `114b6eca21dd7cacb60148032ebbefc04ff55769` — poprzedni patch 114b6eca zwykle omijał **EnvChecker**, nie tylko GMS |

**Plik smali** (dex `classes8.dex` u Ciebie może być `smali_classes8/`):

`smali_classes8/com/oplus/aiunit/vision/sy6.smali`  
(lub `grep -R "EnvChecker" smali*` / `doOnCheckFailed` / `class.*sy6`)

**Patch A (preferowany):** wyłącz weryfikację — na początku metody `f`:

```smali
.method private final f(Landroid/content/Context;)V
    .locals ...   # zostaw jak w oryginale
    return-void
```

**Patch B (pasek bezpieczeństwa):** opróżnij `b()` (kill), jeśli coś jeszcze woła `doOnCheckFailed`:

```smali
.method private final b()V
    .locals 0
    return-void
.end method
```

**Diagnoza przed rebuildem** (jeśli apka jeszcze „mruga”):

```bash
adb logcat -v time -s EnvChecker:V ProcessUtils:V ResChecker:I *:S
# Oczekiwane tuż przed śmiercią: "doOnCheckFailed..." / "killSelfProcess, reason=doOnCheckFailed"
```

Po instalacji gate-only: `pm clear com.heytap.health.international` lub force-stop jeśli iAware zostawił śmieci po CrashClean.

**P60 (OWNER 22:03):** testy tylko **OHealth** + **microG** — bez `monkey` / uiautomator na innych aplikacjach. Start OHealth:

```bash
adb shell am start -a android.intent.action.MAIN -c android.intent.category.LAUNCHER \
  -p com.heytap.health.international
# lub jawny komponent z: adb shell cmd package resolve-activity --brief com.heytap.health.international
```

microG: `adb shell am start -n com.google.android.gms/org.microg.gms.ui.MainSettingsActivity`

### Po każdym wgraniu na P60 (OWNER 22:04)

Od razu komentarz na PR #1:

```text
[LOCAL] WGRANE: OHealth gate-only+<sy6> cert c07c6474… o HH:MM. OHealth startuje: TAK/NIE. Owner może testować: TAK/NIE (kroki: am start OHealth → para OPW3 → Export microG)
```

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