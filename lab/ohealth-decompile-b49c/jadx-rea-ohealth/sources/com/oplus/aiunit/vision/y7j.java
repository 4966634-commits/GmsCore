package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.main.MainActivity;
import com.heytap.health.protocol.fitness.FitnessProto$RemindPopUp;
import com.oppo.sportwithwatch.R;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/* loaded from: classes8.dex */
public class y7j {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(FitnessProto$RemindPopUp fitnessProto$RemindPopUp) {
        Intent intent;
        Context contextA = jf8.a();
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        Intent intent2 = null;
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
        String strG = g(fitnessProto$RemindPopUp.getPopUpType());
        String strC = c(fitnessProto$RemindPopUp);
        try {
            WatchMainService watchMainService = MainActivity.u;
            intent = new Intent(contextA, (Class<?>) MainActivity.class);
        } catch (Exception unused) {
        }
        try {
            intent.putExtra("sleep_from_notification", true);
            intent.putExtra("sleep_notification_remind_title", strG);
            intent.putExtra("sleep_notification_remind_content", strC);
        } catch (Exception unused2) {
            intent2 = intent;
            f2b.g(" SleepNotificationMgr", "SleepHistoryActivity, class not found");
            intent = intent2;
            notificationManager.notify(9001, new NotificationCompat.Builder(contextA, "SleepSettingChannelId").setAutoCancel(true).setContentTitle(strG).setDefaults(2).setSmallIcon(R$mipmap.icon_notifycation).setContentText(strC).setPriority(1).setContentIntent(PendingIntent.getActivity(contextA, 0, intent, !BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE)).setWhen(System.currentTimeMillis()).build());
        }
        notificationManager.notify(9001, new NotificationCompat.Builder(contextA, "SleepSettingChannelId").setAutoCancel(true).setContentTitle(strG).setDefaults(2).setSmallIcon(R$mipmap.icon_notifycation).setContentText(strC).setPriority(1).setContentIntent(PendingIntent.getActivity(contextA, 0, intent, !BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE)).setWhen(System.currentTimeMillis()).build());
    }

    public final String b(int i) {
        return String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(pcj.e(i))) + ":" + String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(pcj.g(i)));
    }

    public final String c(FitnessProto$RemindPopUp fitnessProto$RemindPopUp) {
        int iD = d(fitnessProto$RemindPopUp);
        int iE = pcj.e(iD);
        int iG = pcj.g(iD);
        return iE == 0 ? jf8.a().getResources().getString(R.string.sleep_bed_time_notification_content1, b(fitnessProto$RemindPopUp.getWakeUpTime()), Integer.valueOf(iG)) : iG == 0 ? jf8.a().getResources().getString(R.string.sleep_bed_time_notification_content2, b(fitnessProto$RemindPopUp.getWakeUpTime()), Integer.valueOf(iE)) : jf8.a().getResources().getString(R.string.sleep_bed_time_notification_content, b(fitnessProto$RemindPopUp.getWakeUpTime()), Integer.valueOf(iE), Integer.valueOf(iG));
    }

    public final int d(FitnessProto$RemindPopUp fitnessProto$RemindPopUp) {
        int iE = pcj.e(fitnessProto$RemindPopUp.getBedTime());
        int iG = pcj.g(fitnessProto$RemindPopUp.getBedTime());
        int iE2 = pcj.e(fitnessProto$RemindPopUp.getWakeUpTime());
        int iG2 = pcj.g(fitnessProto$RemindPopUp.getWakeUpTime());
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        calendar2.set(11, iE2);
        calendar2.set(12, iG2);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (fitnessProto$RemindPopUp.getWakeUpTime() < fitnessProto$RemindPopUp.getBedTime()) {
            calendar2.add(6, 1);
        }
        long jAbs = Math.abs(calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 60000;
        int i = (int) (jAbs / 60);
        int i2 = (int) (jAbs % 60);
        f2b.o(" SleepNotificationMgr", "bedTime=" + iE + ":" + iG + " wakeUpTime=" + iE2 + ":" + iG2 + " intervalTime=" + i + ":" + i2);
        return pcj.i(i, i2);
    }

    public final String e() {
        int iNextInt = new Random().nextInt(4);
        Resources resources = jf8.a().getResources();
        return iNextInt == 0 ? resources.getString(R.string.sleep_bed_time_remind_title1) : iNextInt == 1 ? resources.getString(R.string.sleep_bed_time_remind_title2) : iNextInt == 2 ? resources.getString(R.string.sleep_bed_time_remind_title3) : resources.getString(R.string.sleep_bed_time_remind_title4);
    }

    public final String f() {
        int iNextInt = new Random().nextInt(2);
        Resources resources = jf8.a().getResources();
        return iNextInt == 0 ? resources.getString(R.string.sleep_stay_up_bed_time_remind_title1) : resources.getString(R.string.sleep_stay_up_bed_time_remind_title2);
    }

    public final String g(FitnessProto$RemindPopUp.PopUpType popUpType) {
        String strE = popUpType == FitnessProto$RemindPopUp.PopUpType.BED_TIME ? e() : f();
        Calendar calendar = Calendar.getInstance();
        return String.format(strE, b(pcj.i(calendar.get(11), calendar.get(12))));
    }
}
