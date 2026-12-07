# Wear RFCOMM handshake framing (fork notes)

Hardware-debug reference for **OnePlus Watch 3 + OHealth** on branch `cursor/wear-os-companion-b49c`.
Not upstream policy — compare before merge.

## Connect (Wear data layer)

| Layer | Our implementation | Lineage |
|-------|-------------------|---------|
| Payload | `RootMessage` with `connect` field (`Connect` proto in `wearable.proto`) | deadYokai #3204 / legacy microg/Wearable |
| Framing | SHA1 digest over full `RootMessage` bytes; one or more `MessagePiece` (Wire); each piece on RFCOMM: **big-endian `int32` length** + Wire `MessagePiece` | `WearableConnection.writeMessage` |
| Order (toggle **off**) | After RFCOMM up: optional ≤100 ms peer peek (pushback) → **local `Connect` outbound** → read peer `RootMessage.connect` | `BluetoothWearableConnection.handshake` + `ConnectHandshake` |
| Order (toggle **on**, debug) | peek → **single byte `0x08`** (encryption/UKEY2 selector) → **length-prefixed `Ukey2Message` CLIENT_INIT** → then same Connect path | Experimental `WearUkey2BeforeConnect` |

**Tallis #4012** (`wear-bluetooth`): documents companion-side CryptAuth / UKEY2 protos and SmartDevice account glue we vend from `play-services-core-proto`; it does **not** replace deadYokai’s `ConnectHandshake` — our baseline Connect order matches **#3204**.

## UKEY2 (debug path only)

| Step | Wire bytes | Reference |
|------|------------|-----------|
| Selector | `08` (`ENCRYPTION_UKEY2` on the Bluetooth byte stream) | Hypothesis for Wear OS 5+ encrypted channel (see `A2AEncryption.java` comment); **not** the SmartDevice USB/TCP framing |
| CLIENT_INIT | `be int32 len` + Wire `Ukey2Message` (`message_type=CLIENT_INIT`, `message_data=Ukey2ClientInit`) | Same message types as **microg/GmsCore #4068 / #4071** (`org.microg.gms.smartdevice.Ukey2`, mar-v-in, Apache-2.0) |
| Missing vs #4068 | No P256_SHA512 **cipher commitment** yet; no SERVER_INIT / CLIENT_FINISH / `D2DConnectionContext` | Full handshake = future work (#4071) |

Protobuf definitions: `com.google.security.cryptauth.lib.securegcm.*` (Tallis #4012 / #4068).

## Diagnostics (`WearDiag`)

| Tag | Meaning |
|-----|---------|
| `handshake_outbound kind=connect_messagepiece` | First on-wire Connect frame (length + `MessagePiece`) |
| `handshake_outbound kind=connect_root_protobuf` | Raw encoded `RootMessage` |
| `handshake_outbound kind=ukey2_selector` | Single-byte selector |
| `handshake_outbound kind=ukey2_client_init_message` | Length-prefixed CLIENT_INIT |
| `handshake_inbound_eof` | Bytes readable when handshake I/O failed (pushback peek) |

## Attribution summary

- **Connect + MessagePiece transport:** deadYokai / microg Wearable (#3204).
- **UKEY2 protos + SmartDevice server:** Tallis #4012; phone-side server reference **#4068 / #4071**.
- **OHealth RFCOMM analysis:** bmihovski on microg #3509.
- **This branch:** secure RFCOMM-first outbound, handshake diagnostics, optional pre-Connect UKEY2 experiment.