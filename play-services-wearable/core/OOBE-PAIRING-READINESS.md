# OPW3 fresh OOBE pairing — phone-side readiness (microG fork)

Context: watch rejects RFCOMM from a phone that is **not** the Wear-paired handset (`BluetoothServer: unrecognized device … no phone switching config`). After **factory reset** the watch is in setup mode and should accept a **new** phone while OHealth drives bonding + GMS config.

## What stock-like GMS must do on the phone (#3204 / OHealth / #3509)

| Phase | Mechanism | Our branch |
|-------|-----------|------------|
| BT bond | Classic pairing initiated by OHealth / system UI | No GMS code; ensure bond completes before OHealth “Initializing” |
| Companion → GMS configs | OHealth calls `IWearableService.putConfig` / `enableConfig` — typically **ROLE_SERVER** (`server`) + **ROLE_CLIENT** (watch MAC) RFCOMM | **Auto-provision** CLIENT (existing) + **SERVER** if missing (`pairing_auto_server_config`) |
| Discovery / BLE | Optional BLE transport (#3204 `BleManager`); OPW3 often RFCOMM-first | Logged `ble_enable` / `ble_client_enable`; BLE off unless config type BLE |
| Nearby / CDM | Not required for WearableBt RFCOMM path in #3204 | Not implemented; not a known OHealth blocker |
| First RFCOMM | **Connect** protobuf handshake (#3204); **UKEY2 not required** for first pairing (Tallis #4012 / #4068 are SmartDevice / optional Wear 5+ encryption) | Keep **UKEY2 OFF** for OOBE; use normal Connect |
| Terms | `TermsOfServiceActivity` + `acceptTerms` | Present (deadYokai); logged to WearDiag |
| Node IDs | Exchange via Connect → `ClockworkNodePreferences` / DB | After successful handshake |
| OHealth | `getCapability("heytap/watch/capability")` → triggers outbound RFCOMM | Implemented |

## Gaps / honest risks

- **Phone switching / migration** without watch reset: `NodeMigrationController` exists but **not** validated on OPW3.
- **Full UKEY2 encrypted channel** (#4068/#4071): not production-ready; keep debug toggle **off** for OOBE.
- **CompanionDeviceManager / Nearby** stubs: may matter on some OEM flows; unknown for OHealth intl.
- **Cloud / Wi‑Fi relay**: partial; OOBE usually BT-only.
- **Account / CryptAuth** (Tallis #4012): SmartDevice account copy present; full pairing token path **untested** with OHealth.

## Huawei P60 + stock OHealth — GMS signature gate

Stock OHealth calls `GooglePlayServicesUtil` / `GoogleApiAvailability` in **its own APK** and rejects
`com.google.android.gms` when the installed digest is not the **Google production** certificate
(`… signature is invalid`). WearableService never binds; UI shows **device incompatible** — this is
**not** a Wear RFCOMM regression.

| Path | When | Action |
|------|------|--------|
| **A — Huawei hw APK (preferred)** | EMUI when differentiated sig works | Install **`com.google.android.gms-252432000-hw.apk`** (`mapboxHuawei`, `fake-signature` huawei hook). **Self-Check → System spoofs signature** must be green (P60 **Pro** often yes; base **P60** often **not** — see `P60-SELF-CHECK-LOCAL.md`, [#2141](https://github.com/microg/GmsCore/issues/2141)). Grant `FAKE_PACKAGE_SIGNATURE` from UI if offered. Then stock OHealth. |
| **B — ROM spoof** | Lineage / patched framework | Generic `FAKE_PACKAGE_SIGNATURE` ROM support (see microG docs). Same Self-Check. |
| **C — Patched OHealth (LOCAL, P60)** | A/B fail on EMUI | **Signature gate only** (bypass `GooglePlayServicesUtil` invalid GMS cert). **No** status-34 or other behaviour patches — status 34 / „Zakończ konfigurowanie…” → **microG** (#2843). Kroki: `OHEALTH-SIGNATURE-GATE-PATCH.md`; document `installed_sha1` in PR. |

GmsCore **cannot** override OHealth’s bundled client library from the GMS process; there is no server-side emulate except Huawei **`-hw`** flavor + framework hook.

## Phone prep before watch reset

1. Install latest `wear-os-debug-preview` APK on P60 (**`-hw`** on Huawei; default `…252432000.apk` elsewhere).
2. microG Self-Check: Bluetooth Connect/Scan, location if prompted, battery optimization off for GMS.
3. **microG → Wear OS → Drop database** (or clear `com.google.android.gms` data) to drop stale `ConnectionConfiguration` / node IDs from the wrong watch pairing.
4. Debug toggles for **first** OOBE attempt: **UKEY2 OFF**, **Skip peek OFF**, **Inbound listen OFF**.

## Post-connect loop (OPW3 @ 97f6b744)

If RFCOMM handshake completes but the watch closes ~300 ms after sync: check phone export for stale `receivedSeqId` (e.g. 344) — **Drop database** before re-pair. Target fixes in newer APK: **Connect peerVersion=2**, OOBE data-layer clear, `/setup/sync_marker/` publish, `wear_msg_in/out` logging, account matching entries.

**OHealth `status=34` / `microG: ignore watch status 34`:** likely a **patched OHealth** expecting stock GMS OOBE handlers; coordinate with LOCAL (`local/health-bridge` / ReVanced). Phone GMS must still complete data layer + messages.

**`unknown_peer_appkey` (watch `peer_sha1` = stock OHealth `114b6eca…`, phone `installed_sha1` ≠):** microG maps known stock companion SHA-1 → locally installed package digest (`WearCompanionPeerCerts` + `PeerSignatureMatcher`); outbound `SetDataItem` uses stock SHA-1 on the wire so the watch accepts phone-originated setup items. **Stock-signed OHealth** is still preferable (auth + fewer surprises); re-sign/patch is tolerated for data layer only.

## Watch logcat (when adb available)

```bash
adb -s H631104000083F1E01L3 logcat -v time BluetoothServer:V WearableService:V WearableBluetooth:V *:S
```

ADB is lost after factory reset until developer + wireless/USB debugging is enabled again on the watch.