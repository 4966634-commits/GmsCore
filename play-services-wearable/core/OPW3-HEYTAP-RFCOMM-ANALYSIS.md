# OPW3 — HeyTap SDP vs Google WearableBt (`5e8945b0`)

Hardware export **2026-12-07** (P60 + OPW3 bonded, `gms_build_git_sha=f94e360db`):

- `wear_uuid_advertised=false` — bonded SDP cache has **no** `5e8945b0-9525-11e3-a5e2-0800200c9a66`.
- Advertised UUIDs include HeyTap Accessory: `a49ebb15…`, `a49eaa15…`, `3675c0ff…`, `1c81447b…`, `df21fe2c…`.
- microG still opens **secure_sdp** to `5e8945b0` (Android SDP lookup can succeed) but the watch **closes on first Google `Connect` write** (`Broken pipe`, `peer_sent=0`).
- OHealth **HeyTap channel** is active (`Health_OOBEA` / `onReceive channelId=1`) — parallel to GMS `WatchConnectionStep`.

## JADX (OHealth APK + `com.heytap.accessory`)

| Path | Role |
|------|------|
| `com.heytap.accessory.connectivity.bt.b` | RFCOMM on **`a49ebb15` / `a49eaa15`** — length/CRC framed packets, **not** Wear `MessagePiece` / `Connect` |
| `com.google.android.libraries.wear.companion` / GMS `ConnectionClient` | OOBE **`putConfig` type=5** → expects **Google Wear data layer** on `5e8945b0` when the watch exposes it |

**Working theory:** OPW3 pairs **OHealth ↔ watch** on HeyTap UUIDs first; **WearableBt** on the watch may appear only after that bridge (or only on some firmware paths). microG cannot replace HeyTap framing on `a49e…` with `Connect` protobuf.

## What microG does (this branch)

1. Still implements stock **WearableBt** on `5e8945b0` for OHealth/GMS API (#3204).
2. **`heytap_rfcomm_probe_*`** — one-shot read-only probes on HeyTap UUIDs when `wear_uuid_advertised=false` (logs first bytes for owner capture).
3. **`rfcomm_wear_uuid_not_advertised`** warning + SDP refresh before outbound.
4. **WearableService** warmup **15s** on `putConfig` / export (reduces `onCreate_not_called` during OOBE).

## Owner capture (if probe shows bytes on a UUID)

```text
adb logcat -v time -s WearDiag:I *:S | grep -E 'heytap_rfcomm_probe|rfcomm_wear_uuid'
```

Paste lines: `heytap_rfcomm_probe_connected`, `heytap_rfcomm_probe_read … hex=`.

## Bond-aware OOBE (`d5fc64c68+`)

- `heytap_rfcomm_probe` runs only when **`BOND_BONDED`** and outbound `connect()` or **`oobe_rfcomm_prep`** after `putConfig` / `bt_bonded`.
- Export `@ bond_state!=12` → lista bonded pusta, ale adres zegarka może być w **Connection configurations** — patrz sekcja `Config watch addresses`.

## Trigger „Wear service” on watch

microG **cannot** start OPW3 Google WearableBt from the phone by an ioctl-style API. That stack is either brought up by **watch firmware + HeyTap accessory (OHealth)** or by exposing `5e8945b0` in SDP after setup. Phone-side GMS job: **local IWearableService** + RFCOMM when UUID exists; HeyTap stays in OHealth.

## Not in scope (without stock path proof)

- Emulating full `com.heytap.accessory` inside GMS.
- Faking `ConnectionConfiguration.connected=true` without a real Wear peer node.