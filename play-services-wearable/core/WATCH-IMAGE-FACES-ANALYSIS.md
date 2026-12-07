# Watch device image + watch face catalog (OHealth UI gaps)

**Symptom:** OHealth “Adding…” / device card shows **generic or missing watch image**; watch face gallery empty or stuck.

## How OHealth typically gets UI data (stock)

| Source | Used for |
|--------|----------|
| Bundled assets in OHealth APK | Marketing images, default placeholders |
| `IWearableService.getConnectedCapability` + **node display name** | Which watch is linked |
| Wear **data layer** items (paths containing `device`, `watchface`, `face`, `oem`) | Model id, preview URLs, catalog metadata |
| GMS **RPC / sendRequest** to watch | Live catalog sync, face install |
| `getAppTheme` / theme prefs | Minor UI theming (not hardware photo) |

## What microG implements today

| API / path | Status |
|------------|--------|
| `getConnectedCapability("heytap/watch/capability")` | Yes — augmented nodes + `:nearby` |
| `getConnectedNodes` | Yes |
| `acceptTerms` / setup markers | Yes |
| `getAppRecommendations` | Returns **CANCELED** (stub) |
| Watchface / device **data layer** | Transport only; **no** HeyTap-specific catalog publisher |
| Asset pipeline | Generic `SetAsset` / fetch; faces need **correct paths + peer app key** |

Diagnostics already flag interesting items:

- `ohealth_data_in` — paths matching `setup`, `device`, `watchface`, `status`, `oem` (see `MessageHandler.logOhealthSetupDataIfNeeded`).
- `ohealth_api_*` — companion calls mentioning `watchface`, `device`, `setup` (`WearableServiceImpl.logHeytapWearableApi`).

## LOCAL capture (for next CLOUD patch)

During a session where the watch image is wrong:

1. Export diagnostics **after** OHealth shows the bad card.
2. Copy all lines `ohealth_data_in` and `ohealth_api_getDataItemsByUri` / `putDataItem` / `sendRequest`.
3. Optional: `adb logcat -s WearDiag:I` on phone.

**Success criterion for a code fix:** reproduce a **stock GMS** capture on same watch firmware with the same paths, then implement **path-for-path** data items or RPC stubs in microG (do not invent catalog bytes).

## JADX hints (`3ba992e4`)

- **Obrazek:** `h1p.enterOOBE` → `a1p.c(connectId)` → Glide preload → `DeviceIdManager` + pref `picture_id`. Wymaga wcześniejszego odbioru danych zegarka (często przez wear_companion **`/setup/oem_setup_info`**).
- **Tarcze:** `BandFaceServiceImpl` / `DeviceInfoItem` — katalog po stronie OHealth + RPC/data layer; nie startuje bez zakończonego OOBE (status ≠ „undone” w `g5d`).

## Likely blockers before faces work

1. **OOBE / status 34** incomplete → OHealth nie wywoła `enterOOBE` / `picture_id` (patrz `STATUS-34-OOBE-ANALYSIS.md`).
2. **Brak `ohealth_data_in` na `/setup/oem_setup_info`** → brak modelu urządzenia w UI.
3. **Signature / companion binding** → `WearCompanionPeerCerts` (LOCAL PASS: sha1 `114b6eca…` na wire).

Order of work: **pairing + OOBE green** → capture face paths → minimal publisher in `WearableImpl` / handler.