#!/usr/bin/env bash
# One-shot runtime grants for com.google.android.gms (microG -hw) on API 31+ / P60.
# Run as: adb shell sh -s < p60-grant-microg-permissions.sh
# Or copy grants to host adb one-liners.
set -e
PKG=com.google.android.gms

grant() {
  pm grant "$PKG" "$1" 2>/dev/null && echo "OK $1" || echo "SKIP $1"
}

grant android.permission.ACCESS_COARSE_LOCATION
grant android.permission.ACCESS_FINE_LOCATION
grant android.permission.ACCESS_BACKGROUND_LOCATION
grant android.permission.READ_PHONE_STATE
grant android.permission.GET_ACCOUNTS
grant android.permission.POST_NOTIFICATIONS
grant android.permission.BLUETOOTH_CONNECT
grant android.permission.BLUETOOTH_SCAN
grant android.permission.READ_EXTERNAL_STORAGE
grant android.permission.WRITE_EXTERNAL_STORAGE
grant android.permission.RECEIVE_SMS
grant android.permission.CAMERA

# App op / special (may need user once on some EMUI builds):
# cmd appops set "$PKG" SYSTEM_ALERT_WINDOW allow
# am start -a android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS -d package:$PKG

echo "Done. Open: am start -n $PKG/org.microg.gms.ui.SettingsActivity"