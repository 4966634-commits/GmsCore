package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;

/* loaded from: classes8.dex */
public class nwc {
    public void a() {
        f2b.o("KeepAliveAlarm", "stop keep alive alarm");
        Context contextA = jf8.a();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            f2b.g("KeepAliveAlarm", "alarm manager is null");
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(contextA.getPackageName(), "com.heytap.health.watch.systemui.notification.keepalive.NotificationKeepAliveReceiver"));
        intent.setAction("heytap.wearable.intent.action.notification.ACTION_KEEP_ALIVE");
        PendingIntent broadcast = PendingIntent.getBroadcast(contextA, 0, intent, BuildCompat.isAtLeastS() ? 301989888 : 268435456);
        if (broadcast != null) {
            alarmManager.cancel(broadcast);
            f2b.o("KeepAliveAlarm", "cancel keep alive broadcast");
        }
    }

    public void b() {
        f2b.o("KeepAliveAlarm", "start send alarm");
        c(false);
    }

    public final void c(boolean z) {
        Context contextA = jf8.a();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(contextA.getPackageName(), "com.heytap.health.watch.systemui.notification.keepalive.NotificationKeepAliveReceiver"));
        intent.setPackage(contextA.getPackageName());
        intent.setAction("heytap.wearable.intent.action.notification.ACTION_KEEP_ALIVE");
        if (z) {
            contextA.sendBroadcast(intent);
        } else {
            e(contextA, PendingIntent.getBroadcast(contextA, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
        }
    }

    public void d() {
        f2b.o("KeepAliveAlarm", "start alarm immediately");
        c(true);
    }

    public final void e(Context context, PendingIntent pendingIntent) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            f2b.g("KeepAliveAlarm", "alarm manager is null");
            return;
        }
        try {
            alarmManager.set(0, System.currentTimeMillis() + 43200000, pendingIntent);
        } catch (IllegalStateException unused) {
            f2b.g("KeepAliveAlarm", "set keep alive alarm task IllegalStateException");
            pendingIntent.cancel();
        }
    }
}
