# OOBE RFCOMM retest notes (`f94e360d` → next build)

## LOCAL @ install `f94e360d`

- **secure_sdp** + forced OOBE peek OK.
- **`peer_sent=0`** — watch sends no preamble on this socket; peer-first branch unused.
- **Broken pipe** on `write_local_connect` (secure) — watch rejects first `Connect` frame; not “wait for peer first”.
- No `handshake complete`, no `peer_appkey_mapped`.
- Inbound **server** config present; watch does not dial in on that attempt.
- WearSetup UI empty on phone (owner) — coordinate with OHealth step separately.

## Hypothesis for next microG changes

1. **Race:** outbound CLIENT dials while watch expects inbound-only window → **defer outbound 18s** while ROLE_SERVER listens (`rfcomm_outbound_deferred_oobe`).
2. **Server channel:** OOBE server tries **insecure RFCOMM listen** first (`rfcomm_inbound_server_listen method=insecure_sdp`).
3. **Connect identity:** RFCOMM `Connect.packageName` stays **null** (stock #3204); companion id only on `ConnectionConfiguration`.
4. **Timing:** remove long pre-write wait; short peek only.

## Export grep

`rfcomm_outbound_deferred_oobe` `rfcomm_outbound_defer_wait` `rfcomm_inbound_server_accept` `handshake_outbound kind=connect_messagepiece` `handshake_stage complete`