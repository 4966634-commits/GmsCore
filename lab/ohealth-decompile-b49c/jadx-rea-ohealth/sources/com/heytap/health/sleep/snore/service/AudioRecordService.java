package com.heytap.health.sleep.snore.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.base.BaseService;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.SleepHistoryActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j1d;

/* loaded from: classes11.dex */
public class AudioRecordService extends BaseService {
    private void b() {
        f2b.o("AudioEditService", "showNotification");
        if (!bt.j().c("SleepHistoryActivity")) {
            f2b.g("AudioEditService", "SleepHistoryActivity do not exit");
            stopForeground(true);
            return;
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) SleepHistoryActivity.class), BuildCompat.isAtLeastS() ? 301989888 : 268435456);
        NotificationChannel notificationChannel = new NotificationChannel("record_notification_id", "record_notification_name", 4);
        notificationChannel.enableLights(false);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannel);
        Notification notificationBuild = new NotificationCompat.Builder(this, "record_notification_id").setContentTitle(getString(R$string.health_sleep_snore_record_notification_title)).setOngoing(true).setChannelId("record_notification_id").setContentText(getString(R$string.health_sleep_snore_record_notification_content)).setSmallIcon(R$mipmap.icon_notifycation).setContentIntent(activity).build();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(j1d.SLEEP_NOTIFY_ID_FOREGROUND, notificationBuild, 128);
        } else {
            startForeground(j1d.SLEEP_NOTIFY_ID_FOREGROUND, notificationBuild);
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!bt.j().c("SleepHistoryActivity")) {
            f2b.g("AudioEditService", "onCreate");
            stopForeground(true);
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        b();
        return 2;
    }
}
