package com.heytap.device.sleep;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.main.MainActivity;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStateChangeNotify;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pcj;
import com.oppo.sportwithwatch.R;

/* loaded from: classes8.dex */
public class b {

    public static class a {
        public static final b a = new b();
    }

    /* renamed from: com.heytap.device.sleep.b$b, reason: collision with other inner class name */
    public static class C0311b extends BroadcastReceiver {
        public final void a() {
            Context contextA = jf8.a();
            NotificationCompat.Builder builderF = b.f();
            if (builderF == null) {
                return;
            }
            builderF.setContentIntent(b.h()).setContentText(contextA.getString(R.string.sleep_pause_sound_content));
            ((NotificationManager) contextA.getSystemService("notification")).notify(11002, builderF.build());
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            String action = intent.getAction();
            int iHashCode = action.hashCode();
            if (iHashCode == -750122252) {
                action.equals("PAUSE_MUSIC_IGORE_ACTION");
            } else if (iHashCode == -746356359 && action.equals("PAUSE_MUSIC_ACTION")) {
                com.heytap.health.watch.music.api.a.c();
                a();
            }
            notificationManager.cancel(11001);
            context.unregisterReceiver(this);
            b.e();
        }
    }

    public static void e() {
        Context contextA = jf8.a();
        Intent intent = new Intent("PAUSE_MUSIC_ACTION");
        intent.setPackage(contextA.getPackageName());
        ((AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(contextA, 11003, intent, BuildCompat.isAtLeastS() ? 1107296256 : 1073741824));
    }

    public static NotificationCompat.Builder f() {
        Context contextA = jf8.a();
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService("notification");
        if (notificationManager == null) {
            return null;
        }
        if (notificationManager.getNotificationChannel("SleepSettingChannelId") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("SleepSettingChannelId", pcj.h(), 4);
            notificationChannel.enableLights(false);
            notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
            notificationChannel.setShowBadge(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            notificationChannel.setSound(null, null);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        return new NotificationCompat.Builder(contextA, "SleepSettingChannelId").setAutoCancel(true).setDefaults(2).setSmallIcon(R$mipmap.icon_notifycation).setPriority(1);
    }

    public static void g() {
        Context contextA = jf8.a();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent("PAUSE_MUSIC_ACTION");
        intent.setPackage(contextA.getPackageName());
        alarmManager.set(2, SystemClock.elapsedRealtime() + 300000, PendingIntent.getBroadcast(contextA, 11003, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
    }

    public static PendingIntent h() {
        Intent intent;
        try {
            WatchMainService watchMainService = MainActivity.u;
            intent = new Intent(jf8.a(), (Class<?>) MainActivity.class);
        } catch (Exception unused) {
            f2b.g("SleepSoundMgr", "SleepHistoryActivity, class not found");
            intent = null;
        }
        return PendingIntent.getActivity(jf8.a(), 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public static b i() {
        return a.a;
    }

    public final /* synthetic */ void j() {
        f2b.o("SleepSoundMgr", "pauseMusicPlayIfNeed");
        if (!SleepModeRepository.INSTANCE.d()) {
            f2b.o("SleepSoundMgr", "NO need to pause music play because closeMusicSwitch is false");
        } else {
            f2b.o("SleepSoundMgr", "closeMusicSwitch is true, pause music without user rest time range");
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kdj
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.m();
                }
            });
        }
    }

    public void k(FitnessProto$SleepStateChangeNotify fitnessProto$SleepStateChangeNotify) {
        f2b.o("SleepSoundMgr", "onReceivedSleepStateMessage sleepState =" + fitnessProto$SleepStateChangeNotify.getState());
        boolean zB = com.heytap.health.watch.music.api.a.b();
        f2b.o("SleepSoundMgr", "isPlaying: " + zB);
        if (fitnessProto$SleepStateChangeNotify.getState() == 1 && zB) {
            l();
        }
    }

    public final void l() {
        ThreadUtils.doInBackground("", new Runnable() { // from class: com.oplus.aiunit.vision.jdj
            @Override // java.lang.Runnable
            public final void run() {
                this.i.j();
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    public void m() {
        Context contextA = jf8.a();
        Intent intent = new Intent();
        intent.setAction("PAUSE_MUSIC_IGORE_ACTION");
        intent.setPackage(contextA.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(contextA, 11002, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        NotificationCompat.Builder builderF = f();
        if (builderF == null) {
            return;
        }
        builderF.setContentIntent(h()).setContentText(contextA.getString(R.string.sleep_pause_music_later_content)).addAction(R$mipmap.lib_base_ic_launcher, contextA.getString(R.string.sleep_pause_music_igore), broadcast);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("PAUSE_MUSIC_ACTION");
        intentFilter.addAction("PAUSE_MUSIC_IGORE_ACTION");
        orf.a(contextA, new C0311b(), intentFilter, 4);
        g();
        ((NotificationManager) contextA.getSystemService("notification")).notify(11001, builderF.build());
    }
}
