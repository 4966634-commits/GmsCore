package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.sports.receive.StepAlertReceive;
import java.util.Calendar;

/* loaded from: classes7.dex */
public class p7l {
    public final void a(Context context) {
        if (context != null) {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager == null) {
                f2b.c("StepAlertImpl", "alarmManager is null");
                return;
            }
            Intent intent = new Intent(context, (Class<?>) StepAlertReceive.class);
            intent.setAction("action_step_alert");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 301989888 : 268435456);
            if (broadcast != null) {
                alarmManager.cancel(broadcast);
                f2b.c("StepAlertImpl", "cancel0SeparateAlert cancel");
            }
        }
    }

    public final long b(long j) {
        long jRandom = j - (((long) (((Math.random() * 110.0d) * 60.0d) * 1000.0d)) + 300000);
        return jRandom < System.currentTimeMillis() ? j : jRandom;
    }

    public void c(Context context) {
        if (context == null) {
            return;
        }
        a(context);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, 1);
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        long jB = b(timeInMillis);
        f2b.c("StepAlertImpl", i55.a(jB, "yyyy-MM-dd HH:mm:ss"));
        Intent intent = new Intent(context, (Class<?>) StepAlertReceive.class);
        if (jB != timeInMillis) {
            intent.putExtra("INTENT_NAME_AWAKEN", true);
        } else {
            intent.putExtra("INTENT_NAME_AWAKEN", false);
        }
        intent.setAction("action_step_alert");
        d(context, jB, PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
    }

    public final void d(Context context, long j, PendingIntent pendingIntent) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            f2b.g("StepAlertImpl", "alarmManager is null");
            return;
        }
        try {
            alarmManager.set(0, j, pendingIntent);
        } catch (IllegalStateException unused) {
            f2b.g("StepAlertImpl", "setAlarmTask occur IllegalStateException");
            pendingIntent.cancel();
        }
    }
}
