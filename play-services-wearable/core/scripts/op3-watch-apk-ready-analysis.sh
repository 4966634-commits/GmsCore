#!/usr/bin/env bash
# OP3 (OnePlus Watch 3) — pull system setup APKs over adb and search jadx for SetupChannel READY logic.
# Skrypt po polsku bez znakow diakrytycznych. Uruchom na maszynie z adb + jadx w PATH.
set -euo pipefail

WATCH_SERIAL="${WATCH_SERIAL:-}"
OUT_DIR="${OUT_DIR:-./op3-watch-apk-$(date +%Y%m%d-%H%M%S)}"
JADX_BIN="${JADX_BIN:-jadx}"
JADX_OPTS="${JADX_OPTS:--dsanitize-all}"

usage() {
  echo "Uzycie: WATCH_SERIAL=<adb-serial> $0"
  echo "  OUT_DIR=katalog_wyjsciowy (opcjonalnie)"
  echo "  JADX_BIN=sciezka_do_jadx (opcjonalnie)"
  exit 1
}

if [[ -z "$WATCH_SERIAL" ]]; then
  echo "Brak WATCH_SERIAL (np. 192.168.x.x:5555)" >&2
  usage
fi

ADB=(adb -s "$WATCH_SERIAL")
mkdir -p "$OUT_DIR/apk" "$OUT_DIR/jadx" "$OUT_DIR/reports"

echo "=== OP3 watch APK pull === serial=$WATCH_SERIAL out=$OUT_DIR"

"${ADB[@]}" get-state >/dev/null

PACKAGES=(
  com.oplus.wearable.setupwizard
  com.google.android.wearable.setupwizard
  com.google.android.wearable.app
  com.heytap.health.international
  com.heytap.health
  com.oplus.wearable.sysui
)

echo "--- packages (filtered) ---"
"${ADB[@]}" shell pm list packages 2>/dev/null | grep -iE 'oplus|heytap|setup|wearable|clockwork|health' \
  | tee "$OUT_DIR/reports/packages-filtered.txt" || true

pull_pkg() {
  local pkg="$1"
  local path
  path=$("${ADB[@]}" shell pm path "$pkg" 2>/dev/null | head -1 | sed 's/package://' | tr -d '\r')
  if [[ -z "$path" ]]; then
    echo "SKIP (brak): $pkg"
    return 0
  fi
  local base
  base=$(basename "$path")
  echo "PULL $pkg -> $base"
  "${ADB[@]}" pull "$path" "$OUT_DIR/apk/${pkg}__${base}"
}

for p in "${PACKAGES[@]}"; do
  pull_pkg "$p" || true
done

echo "=== jadx decompile ==="
for apk in "$OUT_DIR/apk"/*.apk; do
  [[ -f "$apk" ]] || continue
  name=$(basename "$apk" .apk)
  dest="$OUT_DIR/jadx/$name"
  mkdir -p "$dest"
  echo "jadx $name"
  "$JADX_BIN" $JADX_OPTS -d "$dest" "$apk" >/dev/null 2>&1 || "$JADX_BIN" -d "$dest" "$apk"
done

GREP_PATTERNS=(
  'phone_layer_ready'
  'phone_layer'
  'GET_SYSTEM_INFO'
  'GET_STATUS'
  'GET_CONNECTION_INFO'
  'STATUS_READY_RESUMABLE'
  'RESUMABLE_OOBE'
  '/setup/channel'
  'oem_setup_info'
  'SetupChannel'
  'READY'
)

REPORT="$OUT_DIR/reports/jadx-grep-setup-ready.txt"
: > "$REPORT"

for dir in "$OUT_DIR/jadx"/*; do
  [[ -d "$dir" ]] || continue
  echo "===== $(basename "$dir") =====" >> "$REPORT"
  for pat in "${GREP_PATTERNS[@]}"; do
    if rg -n "$pat" "$dir" --glob '*.java' --glob '*.kt' 2>/dev/null | head -40 >> "$REPORT"; then
      echo "" >> "$REPORT"
    fi
  done
done

echo "=== DONE ==="
echo "Raport grep: $REPORT"
echo "APK: $OUT_DIR/apk/"
echo "Jadx: $OUT_DIR/jadx/"
echo ""
echo "Nastepny krok: recznie otworz trafienia w HeySetupWizard (com.oplus.wearable.setupwizard)"
echo "i szukaj warunku wyslania STATUS READY(1) lub STATUS_READY_RESUMABLE_OOBE(10) po COMMAND/TIME/CONNECTION_INFO."