# OHealth `status=34` / `WatchOOBEOperator` — phone-side OOBE (microG)

**Context:** Watch or patched OHealth logs `status=34` (“finish setup on phone” / `Zakończ konfigurowanie…`). **Path C** OHealth must **not** patch this away — fix belongs in **GMS** (#2843).

**Cloud limit:** OHealth APK could not be pulled in CI (APK mirrors 403). **LOCAL:** decompile on-device APK and confirm class names.

## LOCAL decompile checklist (OHealth `com.heytap.health.international`)

```bash
APK=$(adb shell pm path com.heytap.health.international | cut -d: -f2)
adb pull "$APK" /tmp/ohealth.apk
jadx -d /tmp/ohealth-jadx /tmp/ohealth.apk
rg -n 'WatchOOBEOperator|OOBEOperator|status.*34|\\b34\\b' /tmp/ohealth-jadx
```

Paste **method names + data-layer paths + message paths** into PR `[LOCAL]`.

## JADX `lab/ohealth-decompile-b49c` @ `3ba992e4` (phone OHealth)

| Klasa | Zachowanie przy statusie zegarka |
|-------|----------------------------------|
| `h1p` (**WatchOOBEOperator**) | `receive message from watch，status = N` — dla Wear OS: `10 < N < 60` (w tym **34**) → `g5d.k(mac, 11)` + OOBE UI (`enterOOBE`, `a1p` **device image URL** / `picture_id`) |
| `g5d` (**OOBEUtil**) | `g(mac, status)` uznaje 11–59 za „undone”; `k` zapisuje `oobe_current_state/{mac}` |
| Bundled GMS wear_companion `zzhwq` | Nasłuch **`/setup/oem_setup_info`** z zegarka (nazwa, producent, kolor) — brak tego itemu → pusty baner / brak `picture_id` |
| microG (ta gałąź) | Publikuje **`/setup/sync_marker/{nodeId}`**; przy **34** ponawia marker + loguje `ohealth_msg_in` / `oobe_oem_setup_info_in` |

**34 ≠ kod w `IWearableService` microG** — to enum HeyTap po stronie zegarka→telefon (Wiadomość / data layer), nie AIDL 34.

## What we know without OHealth DEX (stock-like Wear + fork behaviour)

| Layer | Stock expectation | This branch |
|-------|-------------------|-------------|
| RFCOMM | `Connect` handshake, `SyncStart` | `MessageHandler.onConnect`, `WearableImpl.onConnectReceived` |
| Phone → watch setup marker | Data item `/setup/sync_marker/{watchNodeId}` with **stock GMS cert** on wire | `publishOobeSetupMarkerIfNeeded` after connect + on `acceptTerms` → `onPhoneWearTermsAccepted` |
| Companion API | OHealth: `getConnectedCapability(heytap/watch/capability)`, `putConfig`/`enableConfig`, terms | Logged `ohealth_api_*`; augmented capability + `isNearby` |
| OOBE data reset | Clear stale DB items on first peer | `prepareDataLayerForOobeFirstPair` |
| Terms | `IWearableService.acceptTerms` | Implemented; triggers sync marker refresh |

`status=34` is **not** a Wearable AIDL transaction id in our tree (IWearableService `= 34` is `getChannelOutputStream`). It is almost certainly a **HeyTap / OPPO internal pairing enum** on the **watch → phone** or **watch → OHealth** boundary, meaning **phone GMS has not finished Wear companion setup** (terms, sync marker, or an RPC reply stock GMS sends).

**Patched OHealth** log `microG: ignore watch status 34` only hides UI; the watch may still block faces/sync until GMS completes the real handshake.

## What the watch likely expects back from the phone

Hypothesis order (confirm with `ohealth_data_in` / `ohealth_api_sendRequest` after pairing):

1. **Data layer:** phone-published `/setup/sync_marker/{nodeId}` visible to companion (already implemented).
2. **`acceptTerms`** for Wear TOS from OHealth after user accepts phone UI (already implemented + WearDiag).
3. **Missing (unknown):** one or more of:
   - Wear **message/RPC** path under `/setup/…` or HeyTap-specific path (capture from jadx `WatchOOBEOperator`).
   - **Protobuf** reply to a watch-originated `SetDataItem` on a `…/status…` path with payload containing `34`.
   - **Capability / node** state beyond `heytap/watch/capability` (e.g. setup wizard complete flag in GMS prefs).

## Log-driven minimal fix (ready for LOCAL export)

After connect + OHealth “Initializing”, grep export and logcat:

```text
oobe_first_pair
oobe_setup_sync_marker
oobe_phone_terms_accepted
ohealth_api_acceptTerms
ohealth_api_sendRequest
ohealth_api_sendMessage
ohealth_data_in
oobe_heytap_watch_status
```

**Implemented hint (this branch):** when a watch-originated data item path looks like setup/status and payload decodes to **`34`**, GMS logs `oobe_heytap_watch_status` and **re-publishes** `/setup/sync_marker/` (safe retry, not a Self-Check fake).

**Next code step after LOCAL confirms path:** add `HeytapOobePaths` constants from jadx + optional `sendMessage`/`sendRequest` echo in `WearableServiceImpl` (guarded, only for logged paths).

## Rollback

If marker retry causes regressions vs `wear-known-good-1`, revert OOBE status hook only; keep handshake baseline.