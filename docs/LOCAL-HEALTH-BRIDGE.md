# local/health-bridge — handoff (Cursor Composer → merge z companion)

## Pakiet Health / OHealth na testowym Huawei P60

- **`com.heytap.health.international`** (HeyTap Health / OHealth International)
- Launcher: `com.heytap.health.launch.LaunchActivity`
- **Nie** `com.heytap.health` (brak jako glowny companion na tym urzadzeniu)

## Baza

- Fork: https://github.com/4966634-commits/GmsCore
- **Baza merge:** `cursor/wear-os-companion-b49c` (PR #1), commit **`43ff159`** — certy OHealth, outbound RFCOMM **triggers**, WearDiag, media bridge.

## Co sprawia, ze polaczenie z zegarkiem w OHealth „ruszylo” (warstwy)

1. **Companion (`43ff159`, inny agent):** microG akceptuje **oba certy** podpisu OHealth; po parowaniu / zapytaniu OHealth **uruchamia** outbound RFCOMM (`rfcomm_outbound_connected` w logcat). To usuwa wiszenie na ekranie warunkow Google / TOS.
2. **Ta galaz (`local/health-bridge`):** `WearBluetoothRfcomm.open()` — insecure SDP, secure SDP, fallback kanaly 1–8 — w `BluetoothConnectionThread` (`GmsWearBtConnThread`). Gdy watek juz dziala, connect na EMUI ma wieksza szanse powodzenia niz sam `createRfcommSocketToServiceRecord`.

## Test hardware (preview APK)

- Release: `wear-os-debug-preview` → `com.google.android.gms-252432000.apk`
- Flash na P60 po `uninstall` ReVanced (inny podpis).
- **`rfcomm_outbound_connected`:** nie potwierdzono w pelnej sesji parowania po flashu (wymaga recznego flow OHealth + logcat `WearDiag:I GmsWearBtConnThread:D *:S`).

## Co jeszcze nie dziala / otwarte

- Pelny merge bez review duplikatow RFCOMM vs `Outbound*Trigger` w companion.
- Bridge (orienlabs) na Huawei: osobny kanal; bond BT osiagniety, **Connected** w Bridge nadal flaky.
- Push PAT na maszynie build: wymaga `gh auth refresh -s repo` jesli 403.

## Pliki tej galazi (poza baza 43ff159)

- `play-services-wearable/.../WearBluetoothRfcomm.java`
- `play-services-wearable/.../BluetoothConnectionThread.java` (uzywa `WearBluetoothRfcomm.open`)
- `docs/B2843-AGENT-AREAS.md`