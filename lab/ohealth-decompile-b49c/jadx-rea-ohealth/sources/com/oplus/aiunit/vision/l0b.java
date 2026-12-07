package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.internal.view.SupportMenu;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.map.ui.movement.MovementTrackActivity;
import com.heytap.sports.move.moving.MovingActivity;

/* loaded from: classes7.dex */
public class l0b {
    public NotificationCompat.Builder a;
    public NotificationManager b;
    public final Context c;
    public MovingGoal d;

    public l0b(Context context) {
        this.c = context;
        b();
    }

    public final PendingIntent a() {
        Class cls;
        cls = MovementTrackActivity.class;
        Intent intent = new Intent(this.c, bt.j().b(cls) ? MovementTrackActivity.class : MovingActivity.class);
        if (this.d != null && intent.getComponent() != null && MovingActivity.class.getName().equals(intent.getComponent().getClassName())) {
            intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", this.d);
        }
        return PendingIntent.getActivity(this.c, 551465, intent, 201326592);
    }

    public final void b() {
        if (this.c == null) {
            f2b.g("LockNotificationHelper", "initNotification: mContext == null");
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("com.heytap.sportlockplugin", "lock_sport", 4);
        notificationChannel.enableLights(false);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.enableVibration(false);
        notificationChannel.setVibrationPattern(new long[]{0});
        notificationChannel.setSound(null, null);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) this.c.getSystemService("notification")).createNotificationChannel(notificationChannel);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.c, "com.heytap.sportlockplugin");
        this.a = builder;
        builder.setPriority(-2);
        this.a.setSmallIcon(R$mipmap.icon_notifycation);
        this.a.setTicker(this.c.getString(com.heytap.sports.R$string.sports_app_name));
        this.a.setOnlyAlertOnce(true);
        this.a.setOngoing(true);
        this.a.setChannelId("com.heytap.sportlockplugin");
        this.a.setContentIntent(a());
        if (Build.VERSION.SDK_INT >= 34) {
            ((Service) this.c).startForeground(2, this.a.build(), 256);
        } else {
            ((Service) this.c).startForeground(2, this.a.build());
        }
        this.b = (NotificationManager) this.c.getSystemService("notification");
    }

    public boolean c() {
        if (!TextUtils.isEmpty("com.heytap.sportlockplugin")) {
            NotificationChannel notificationChannel = this.b.getNotificationChannel("com.heytap.sportlockplugin");
            if (notificationChannel == null) {
                return NotificationManagerCompat.from(this.c).areNotificationsEnabled();
            }
            if (notificationChannel.getImportance() != 0 && NotificationManagerCompat.from(this.c).areNotificationsEnabled()) {
                return true;
            }
        }
        return false;
    }

    public void d(MovingGoal movingGoal) {
        this.d = movingGoal;
        NotificationCompat.Builder builder = this.a;
        if (builder == null) {
            return;
        }
        builder.setContentIntent(a());
        NotificationManager notificationManager = this.b;
        if (notificationManager != null) {
            notificationManager.notify(2, this.a.build());
        }
    }

    public void e() {
        NotificationCompat.Builder builder;
        if (this.b == null || (builder = this.a) == null) {
            return;
        }
        builder.setContentIntent(a());
        this.b.notify(2, this.a.build());
    }

    public final void f(int i, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        NotificationCompat.Builder builder = this.a;
        if (builder == null || this.b == null) {
            f2b.g("LockNotificationHelper", "updateSpeedNotification has null");
            return;
        }
        if (!z) {
            if (i == 1) {
                str5 = str + " " + cwk.c() + " | " + this.c.getString(com.heytap.sports.R$string.sports_walk_step) + " " + str4;
            } else {
                str5 = str + " " + cwk.c() + " | " + this.c.getString(com.heytap.sports.R$string.sports_pace) + " " + str3;
            }
            this.a.setContentTitle(str5);
        } else if (i == 1) {
            builder.setContentTitle(this.c.getString(com.heytap.sports.R$string.sports_lock_walk_pause_i));
        } else {
            builder.setContentTitle(this.c.getString(com.heytap.sports.R$string.sports_lock_running_pause_i));
        }
        this.a.setContentText(this.c.getString(com.heytap.sports.R$string.sports_run_notification_content, str2));
        this.a.setSound(null);
        this.a.setVibrate(new long[]{0});
        this.b.notify(2, this.a.build());
    }

    public void g(String str, String str2, String str3, boolean z) {
        f(2, str, str2, str3, "0", z);
    }

    public void h(String str, String str2, String str3, boolean z) {
        f(1, str, str2, "--'--\"", str3, z);
    }
}
