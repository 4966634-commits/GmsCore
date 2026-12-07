/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.Manifest;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;

import androidx.core.content.ContextCompat;

import org.microg.gms.wearable.WearableMediaBridge;

/** Runtime permission / power states for Wear diagnostics export. */
public final class WearPermissionSnapshot {

    private WearPermissionSnapshot() {}

    public static void appendTo(StringBuilder sb, Context context) {
        Context app = context.getApplicationContext();
        sb.append("--- Permission / power state ---\n");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            sb.append("BLUETOOTH_CONNECT: ")
                    .append(permissionGranted(app, Manifest.permission.BLUETOOTH_CONNECT))
                    .append('\n');
            sb.append("BLUETOOTH_SCAN: ")
                    .append(permissionGranted(app, Manifest.permission.BLUETOOTH_SCAN))
                    .append('\n');
        } else {
            sb.append("BLUETOOTH (legacy): ")
                    .append(permissionGranted(app, Manifest.permission.BLUETOOTH))
                    .append('\n');
            sb.append("BLUETOOTH_ADMIN (legacy): ")
                    .append(permissionGranted(app, Manifest.permission.BLUETOOTH_ADMIN))
                    .append('\n');
        }
        sb.append("notification_listener_wear_media_bridge: ")
                .append(notificationListenerEnabled(app))
                .append('\n');
        PowerManager pm = (PowerManager) app.getSystemService(Context.POWER_SERVICE);
        boolean ignoringBattery = pm != null && pm.isIgnoringBatteryOptimizations(app.getPackageName());
        sb.append("battery_optimization_ignored: ").append(ignoringBattery).append('\n');
        sb.append("wear_service_init_status: ")
                .append(WearableServiceInitStatus.describeForExport(app))
                .append('\n');
        String initErr = WearableServiceInitStatus.getLastError();
        if (!WearableServiceInitStatus.isServiceInitializedForExport(app)
                && !TextUtils.isEmpty(initErr)) {
            sb.append("wear_service_last_error: ").append(initErr).append('\n');
        }
        sb.append('\n');
    }

    private static boolean permissionGranted(Context context, String permission) {
        return ContextCompat.checkSelfPermission(context, permission)
                == PackageManager.PERMISSION_GRANTED;
    }

    private static boolean notificationListenerEnabled(Context context) {
        String pkg = context.getPackageName();
        String bridge = WearableMediaBridge.class.getName();
        String enabled = Settings.Secure.getString(
                context.getContentResolver(), "enabled_notification_listeners");
        if (TextUtils.isEmpty(enabled)) return false;
        for (String part : enabled.split(":")) {
            ComponentName cn = ComponentName.unflattenFromString(part);
            if (cn != null && pkg.equals(cn.getPackageName()) && bridge.equals(cn.getClassName())) {
                return true;
            }
        }
        return false;
    }
}