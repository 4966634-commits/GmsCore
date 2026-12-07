package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* loaded from: classes8.dex */
public class y12 {
    @SuppressLint({"HealthLint_AndroidReceiverDetector"})
    public static final void a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, "com.heytap.health.DEFAULT_PERMISSION", null, 4);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, "com.heytap.health.DEFAULT_PERMISSION", null);
        }
    }

    public static void b(Context context, Intent intent) {
        context.sendBroadcast(intent, "com.heytap.health.DEFAULT_PERMISSION");
    }

    public static final void c(Context context, BroadcastReceiver broadcastReceiver) {
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (Exception e) {
            km8.b("BroadcastManager", "Health_" + e.getMessage());
        }
    }
}
