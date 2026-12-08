# Wear RFCOMM handshake framing (fork notes)

Hardware-debug reference for **OnePlus Watch 3 + OHealth** on branch `cursor/wear-os-companion-b49c`.
Not upstream policy — compare before merge.

## Connect (Wear data layer)

| Layer | Our implementation | Lineage |
|-------|-------------------|---------|
| Payload | `RootMessage` with `connect` field (`Connect` proto in `wearable.proto`) | deadYokai #3204 / legacy microg/Wearable |
| Framing | SHA1 digest over full `RootMessage` bytes; one or more `MessagePiece` (Wire); each piece on RFCOMM: **big-endian `int32` length** + Wire `MessagePiece` | `WearableConnection.writeMessage` |
| Order (default peek **on**) | After RFCOMM up: **UKEY2 block first** (if toggle) → optional ≤100 ms peek (pushback) → **local `Connect` outbound** → read peer `connect` | `BluetoothWearableConnection.handshake` |
| Peek toggle **off** | Skip peek → first outbound write at RFCOMM **t+0 ms** (`handshake_preamble … skipped=true`) | `WearDebugPreferences.skip_handshake_peek` |
| UKEY2 toggle **on** | Before peek: **`0x08`** selector → length-prefixed **CLIENT_INIT** → then peek (unless skipped) → Connect | `WearUkey2BeforeConnect` |
| UKEY2 on bonded SDP | **Skipped** (`ukey2_skipped reason=bonded_wear_rfcomm`) — matches stock GMS; experimental UKEY2 only on non-SDP RFCOMM debug paths | `WearUkey2BeforeConnect.shouldSkipForRfcommMethod` |
| Inbound listen (debug) | Phone **server** on WearableBt UUID 90 s; log `rfcomm_inbound_accepted` + first bytes — no handshake | `WearInboundListenDebug` (#3204 also has `BluetoothServer` ROLE_SERVER) |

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
| `rfcomm_t0` / `rfcomm_socket_eof` | Epoch at outbound connect; **since_connect_ms** on close |
| `acl_event` | `ACL_DISCONNECTED` / `ACL_CONNECTED` with `rfcomm_since_connect_ms` |
| `rfcomm_inbound_*` | Debug server accept + first peer bytes |

## Initiator roles (#3204 / #4012)

Stock microG fork stack (**deadYokai #3204**): phone may run **outbound client** (`BluetoothClient`, ROLE_CLIENT) and **inbound server** (`BluetoothServer`, ROLE_SERVER) on the same WearableBt UUID. **Tallis #4012** adds CryptAuth/UKEY2 protos for companion pairing research; it does not redefine Connect framing. OHealth on Huawei often needs **outbound secure RFCOMM** (#3509); whether the **watch** ever dials the phone is what **inbound listen mode** tests.

## Attribution summary

- **Connect + MessagePiece transport:** deadYokai / microg Wearable (#3204).
- **UKEY2 protos + SmartDevice server:** Tallis #4012; phone-side server reference **#4068 / #4071**.
- **OHealth RFCOMM analysis:** bmihovski on microg #3509.
- **This branch:** secure RFCOMM-first outbound, handshake diagnostics, optional pre-Connect UKEY2 experiment.