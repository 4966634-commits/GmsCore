# Restore build — base `c592f31e` (OPW3 8 min hold @ 2026-12-07)

## Regression root cause (vs `9cddcb1c`…`27734c251`)

1. **`getConfigurationByAddress` + auto `name=server` ROLE_SERVER** — `ensureOutboundSecureRfcomm` picked server config → `rfcomm_outbound_skip (need ROLE_CLIENT)`. OHealth `putConfig` CLIENT (name=MAC) is the working path.
2. **OOBE transport experiments** — peer-first / oobe_wait / defer outbound / inbound-only / HeyTap probe — not in `c592f31e`; Broken pipe at `write_local_connect` absent in working logs.

## This branch

- Base: `c592f31e` + `0d7db785` (WearCompanionPeerCerts) + `38f34ad32` (capability/nearby).
- **Fix:** outbound lookup by **ROLE_CLIENT** / config **name=MAC**; no auto inbound server on bond provision.
- **putConfig:** stock minimal — `createConnection` + `enableConnection` only (no mid-session Wear service warmup).
- **Handshake:** immediate local `Connect` write (peer_sent=0 OK per 21:02 session).

Hardware tag: `wear-os-debug-preview-c592f31e-restore`.

**OP7 golden (2026-12-08):** dual WearProxy server + Data Layer client; see `OP7-GOLDEN-OOBE-PATTERN.md`.
Tag: `wear-os-debug-preview-op7-golden`.