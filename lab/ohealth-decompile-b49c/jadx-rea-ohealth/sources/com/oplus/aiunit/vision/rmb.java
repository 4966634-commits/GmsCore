package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.notification.ClickNotificationReceiver;

/* loaded from: classes10.dex */
public class rmb {
    public final String a;
    public NotificationCompat.Builder b;
    public NotificationManager c;
    public Notification d;
    public Context e;

    public rmb(Context context, String str) {
        this.e = context;
        this.a = context.getString(com.heytap.health.base.R$string.lib_base_default_notification_name);
        c(str);
    }

    public static void a(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(com.heytap.health.operation.R$string.operation_medal_notify_name);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean b(NotificationManager notificationManager) {
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        if (activeNotifications != null && activeNotifications.length > 0) {
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification.getId() == com.heytap.health.operation.R$string.operation_medal_notify_name) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(String str) {
        if (this.e == null) {
            f2b.g("MedalNotificationHelper", "initNotification: mContext == null");
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("com.heytap.medalplugin", this.a, 4);
        notificationChannel.enableLights(false);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.enableVibration(false);
        notificationChannel.setVibrationPattern(new long[]{0});
        notificationChannel.setSound(null, null);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) this.e.getSystemService("notification")).createNotificationChannel(notificationChannel);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.e);
        this.b = builder;
        builder.setPriority(-2);
        this.b.setContentIntent(PendingIntent.getBroadcast(this.e, 100, new Intent(this.e, (Class<?>) ClickNotificationReceiver.class), BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
        int identifier = this.e.getResources().getIdentifier("icon_step_small", "mipmap", this.e.getPackageName());
        if (identifier != 0) {
            f2b.g("MedalNotificationHelper", "smallIcon");
            this.b.setSmallIcon(identifier);
        } else {
            this.b.setSmallIcon(R$mipmap.icon_notifycation);
        }
        NotificationCompat.Builder builder2 = this.b;
        Context context = this.e;
        int i = com.heytap.health.operation.R$string.operation_medal_notify_name;
        builder2.setTicker(context.getString(i));
        this.b.setContentTitle(this.e.getResources().getString(com.heytap.health.operation.R$string.operation_medal_notify_content_title));
        this.b.setAutoCancel(true);
        this.b.setChannelId("com.heytap.medalplugin");
        Notification notificationBuild = this.b.build();
        this.d = notificationBuild;
        notificationBuild.flags = 16;
        NotificationManager notificationManager = (NotificationManager) this.e.getSystemService("notification");
        this.c = notificationManager;
        if (b(notificationManager)) {
            return;
        }
        this.c.notify(i, this.d);
    }
}
