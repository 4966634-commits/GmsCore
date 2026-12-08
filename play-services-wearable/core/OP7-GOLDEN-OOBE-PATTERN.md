# OP7 golden OOBE (stock GMS) — 2026-12-08

Reference for Huawei P60 + microG fork.

## Dual transport (both required)

| Layer | Role on phone | Direction |
|-------|---------------|-----------|
| **WearProxy** (OHealth) | RFCOMM **SERVER** on `5e8945b0` | Watch → phone inbound |
| **Wear Data Layer** (GMS) | RFCOMM **CLIENT** after `api_putConfig` Type=BTD Role=1 | Phone → watch outbound |

Wear UUID is **not** in watch SDP — only in phone Companion/SDK config.

## Client race

First BT client connect often fails **already opened**; **retry ~1.1s** succeeds (not a hard failure).

## Handshake (P60 2026-12-08 failure)

- **Do not** run UKEY2 on `secure_sdp` bonded Wear RFCOMM — stock GMS uses BT auth/encryption; watch answers with **Wear Connect** (device name in protobuf), not UKEY2.
- Debug toggle UKEY2 must **push back** any polled bytes that are not UKEY2 (otherwise Connect payload is consumed → Broken pipe).
- If peek shows `peer_sent>0`, use **peer-first** Connect (read peer, then write local).

## microG implementation (this branch)

- `WearRfcommHandshakePolicy` — bonded RFCOMM = **plaintext Connect only** (`handshake_begin … ukey2=false`); peek 500 ms.
- `ensureInboundServerForWatch` on `api_putConfig` (CLIENT OOBE + SERVER).
- `WearRfcommClientRaceRetry` — fast retry on already opened / broken pipe.
- Minimal `putConfig` — **no** `WearableService` restart mid-session.

Hardware tag: `wear-os-debug-preview-plaintext-connect`.

## Optional Google steps

Direct Transfer / Cryptauth may fail (BAD_AUTHENTICATION); user can **skip** — OOBE still FINISHED.