# Parowanie OPW3 po PASS OHealth (P60)

**Stan lab (LOCAL):** OHealth gate-only (`d.d` + `sy6`), cert **114b6eca**; microG `-hw` (**725a5ad3** lub nowszy **12b9143dc**). **Bez rollback** known-good, dopóki checklista #7494622894 nie padnie.

## Przed startem (tylko OHealth + microG)

1. microG → Wear OS → **Drop database** (nowa para / po zmianie buildu GMS).
2. Debug: **UKEY2 OFF**, **Skip peek OFF**, **Inbound listen OFF**.
3. Opcjonalnie GMS **`12b9143dc`** z release (`76bbabb0…` SHA-256) — lepsze logi `ohealth_msg_in` / `oobe_oem_setup_info_in`.

## Kolejność

1. Uruchom **OHealth** (`am start -a android.intent.action.MAIN -c android.intent.category.LAUNCHER -p com.heytap.health.international`).
2. Para **OPW3** (UI OHealth); zaakceptuj Wear TOS na telefonie jeśli wyskoczy.
3. microG → **Retry connect** (jeśli bond już jest).
4. **Export Wear diagnostics** → załącz fragment do PR (bez sekretów).

## W eksporcie szukaj (grep)

```text
gms_build_git_sha
rfcomm_inbound_server_listen
handshake_preamble
peer_first_connect
handshake_stage
rfcomm_socket_eof
wearable_service_active
rfcomm_outbound_connected
oobe_setup_sync_marker
oobe_heytap_watch_status
oobe_oem_setup_info_in
ohealth_data_in
ohealth_msg_in
ohealth_api_acceptTerms
peer_appkey_mapped
wear_service_last_error
```

## Logcat telefon (podczas pary)

```bash
adb logcat -v time -s WearDiag:I WearConnectHandshake:D Ukey2:I *:S
```

## Sukces / FAIL (skrót)

| Sygnał | Znaczenie |
|--------|-----------|
| `oobe_oem_setup_info_in` + dane | Zegarek wysłał model/kolor — szansa na **obrazek** w OHealth |
| `oobe_heytap_watch_status code=34` bez końca | Dalej brak phone OOBE — kolejny patch microG po ścieżkach z exportu |
| Brak `rfcomm_outbound_connected` | Transport — nie OOBE; log `WearConnectHandshake` |
| Checklista #7494622894 FAIL | dopiero wtedy **known-good** GMS |

## Po wgraniu nowego APK

`[LOCAL] WGRANE: <app> <sha/commit> o HH:MM. OHealth startuje: TAK/NIE. Owner może testować: TAK/NIE (kroki: …)`