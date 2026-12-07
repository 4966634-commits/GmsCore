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

## Likely blockers before faces work

1. **OOBE / status 34** incomplete → OHealth never enters “watch object available” post-connect (see `STATUS-34-OOBE-ANALYSIS.md`).
2. **Signature / companion binding** → wrong `appkey` on wire (mitigated by `WearCompanionPeerCerts` for installed OHealth digest `b58d9a4…`).
3. **Missing GMS-published device descriptor** on phone data layer after bond.

Order of work: **pairing + OOBE green** → capture face paths → minimal publisher in `WearableImpl` / handler.