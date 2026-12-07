package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.sports.receive.AutomaticPauseReceiver;

/* loaded from: classes7.dex */
public class s5k {
    public static boolean a = false;

    public static void a(Context context) {
        f2b.c("SportDataAlarm", "cancelAll");
        d(context);
        c(context);
        b(context);
    }

    public static void b(Context context) {
        f2b.c("SportDataAlarm", "cancelAutoFinish");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_do_auto_finish");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager == null || broadcast == null) {
            return;
        }
        alarmManager.cancel(broadcast);
    }

    public static void c(Context context) {
        f2b.c("SportDataAlarm", "cancelAutoPause");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_do_auto_pause");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager == null || broadcast == null) {
            return;
        }
        alarmManager.cancel(broadcast);
        a = false;
    }

    public static void d(Context context) {
        f2b.c("SportDataAlarm", "cancelAutoPauseCheck");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_pause_check");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager == null || broadcast == null) {
            return;
        }
        alarmManager.cancel(broadcast);
    }

    public static void e(Context context) {
        d(context);
        c(context);
        f2b.c("SportDataAlarm", "startAutoFinishDelay");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_do_auto_finish");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager != null) {
            alarmManager.set(0, System.currentTimeMillis() + 3600000, broadcast);
        }
    }

    public static void f(Context context) {
        b(context);
        d(context);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_pause_check");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 123544612, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager != null) {
            f2b.c("SportDataAlarm", "startAutoPauseCheck");
            alarmManager.set(0, System.currentTimeMillis() + 300000, broadcast);
        }
    }

    public static void g(Context context) {
        f2b.c("SportDataAlarm", "startAutoPauseDelay");
        if (a) {
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) AutomaticPauseReceiver.class);
        intent.setAction("action_do_auto_pause");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        if (alarmManager != null) {
            a = true;
            alarmManager.set(0, System.currentTimeMillis() + 360000, broadcast);
        }
    }
}
