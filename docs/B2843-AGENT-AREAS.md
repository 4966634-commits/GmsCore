# GmsCore #2843 — podzial obszarow (fork 4966634-commits)

Wspolna baza: `cursor/wear-os-companion-b49c` ([PR #1](https://github.com/4966634-commits/GmsCore/pull/1)).

**Zasady:** nie pushowac do `cursor/wear-os-companion-b49c` ani `master`; brak PR do upstream `microg/GmsCore` przed testem na **OnePlus Watch 3 + OHealth**.

## Cursor Composer (stuffnet-rfcomm)

| Galaz | Obszar | Nie dotykac |
|-------|--------|-------------|
| `cursor/stuffnet-rfcomm-transport-b2843` | **RFCOMM transport** — `WearBluetoothRfcomm`, `BluetoothConnectionThread` (insecure + secure + channel fallback) | parowanie BLE, SmartDevice/CryptAuth, UI OHealth, media bridge, powiadomienia |

Test hardware: OP7 (build/flash) + OPW3 gdy uzytkownik dostepny; logcat `GmsWearBtRfcomm`, `GmsWearBtConnThread`.

## Grokbot / inni agenci

Uzupelnij w commitach swoja galaz i jedna linie w tabeli (np. media bridge, keep-connected, notifications).