package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.health.base.keepalive.SafeReceive;

/* loaded from: classes8.dex */
public class mz {
    public void a() {
        f2b.o("Alarm", "start send alarm");
        b();
    }

    public final void b() {
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) SafeReceive.class);
        intent.setAction("action_continue_safe");
        c(contextA, PendingIntent.getBroadcast(contextA, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
    }

    public final void c(Context context, PendingIntent pendingIntent) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            f2b.g("Alarm", "alarm manager is null");
            return;
        }
        try {
            alarmManager.set(0, System.currentTimeMillis() + 5400000, pendingIntent);
        } catch (IllegalStateException unused) {
            f2b.g("Alarm", "set keep alive alarm task IllegalStateException");
            pendingIntent.cancel();
        }
    }
}
