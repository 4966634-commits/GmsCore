# local/health-bridge — handoff (merged into companion)

## Pakiet Health / OHealth na testowym Huawei P60

- **`com.heytap.health.international`** (HeyTap Health / OHealth International)
- Launcher: `com.heytap.health.launch.LaunchActivity`
- **Nie** `com.heytap.health` (brak jako glowny companion na tym urzadzeniu)

## Merge

- `WearBluetoothRfcomm` + `BluetoothConnectionThread` change ported into `cursor/wear-os-companion-b49c` (keeps companion outbound triggers + WearDiag from cloud agent).
- Source branch: `local/health-bridge` @ `ac5c8501`.

## Warstwy polaczenia

1. **Companion:** certy OHealth, `provisionBondedWearWatches`, capability triggers, WearDiag.
2. **health-bridge:** `WearBluetoothRfcomm.open()` — insecure SDP, secure SDP, fallback kanaly 1–8 w `GmsWearBtConnThread`.

## Pliki z health-bridge

- `play-services-wearable/.../WearBluetoothRfcomm.java`
- `play-services-wearable/.../BluetoothConnectionThread.java` (`WearBluetoothRfcomm.open`)