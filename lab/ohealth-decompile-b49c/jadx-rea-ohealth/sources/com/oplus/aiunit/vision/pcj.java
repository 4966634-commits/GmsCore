package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.internal.view.SupportMenu;
import com.google.gson.Gson;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.protocol.fitness.FitnessProto$BedTimeReminder;
import com.heytap.health.protocol.fitness.FitnessProto$SleepModelSetting;
import com.heytap.health.protocol.fitness.FitnessProto$SleepSetting;
import com.heytap.health.protocol.fitness.FitnessProto$StayUpBedTimeReminder;
import com.heytap.health.protocol.fitness.FitnessProto$UserRest;
import com.heytap.wsport.data.SleepSettingBean;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class pcj {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.BED_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.SLEEP_MODEL_SETTINGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SportHealthSetting.CLOSE_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SportHealthSetting.USER_REST_NEW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SportHealthSetting.USER_REST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SportHealthSetting.SLEEP_GOAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static FitnessProto$SleepSetting A(List<NewSleepRest> list) {
        ArrayList arrayList = new ArrayList();
        for (NewSleepRest nscVar : list) {
            arrayList.add(FitnessProto$UserRest.newBuilder().setTimeStamp((int) nscVar.getCreateTime()).setBedTime(nscVar.getBedTime()).setWakeUpTime(nscVar.getWakeUpTime()).setRestType(nscVar.getRestType()).setRestDateList(1 << (nscVar.getWakeUpTimeDayOfWeek() - 1)).setExcludeHoliday(nscVar.q()).build());
        }
        return FitnessProto$SleepSetting.newBuilder().addAllUsersRest(arrayList).setUserHabitsSwitch(1).build();
    }

    public static FitnessProto$BedTimeReminder B(SleepSettingBean.SleepRemind sleepRemind) {
        return FitnessProto$BedTimeReminder.newBuilder().setBedTimeSwitch(sleepRemind.getRemindSwitch()).setReminderBedTime(sleepRemind.getRemindTime()).build();
    }

    public static FitnessProto$SleepModelSetting C(SleepModelSettings sleepModelSettings) {
        return FitnessProto$SleepModelSetting.newBuilder().setTime((int) sleepModelSettings.getTimestamp()).setStartNow(sleepModelSettings.getStartNow()).setAccordRestSwitch(sleepModelSettings.getAccordRestSwitch()).setStateSync(sleepModelSettings.getStateSync()).setStateSyncTime((int) sleepModelSettings.getStateSyncUpdateTime()).build();
    }

    public static FitnessProto$SleepSetting D(SleepSettingBean.SleepRestSetting sleepRestSetting) {
        if (sleepRestSetting == null) {
            f2b.o("SleepSettingUtil", "ToSleepSettingBean sleepRestSetting is null");
            return null;
        }
        List<SleepSettingBean.SleepRest> sleepRests = sleepRestSetting.getSleepRests();
        ArrayList arrayList = new ArrayList();
        if (sleepRests != null) {
            for (SleepSettingBean.SleepRest sleepRest : sleepRests) {
                arrayList.add(FitnessProto$UserRest.newBuilder().setTimeStamp((int) sleepRest.getCreateTime()).setBedTime(sleepRest.getBedTime()).setWakeUpTime(sleepRest.getWakeUpTime()).setRestType(sleepRest.getRestType()).setRestDateList(sleepRest.getUserDefinedDate()).setExcludeHoliday(false).build());
            }
        } else {
            f2b.o("SleepSettingUtil", "toSleepSetting sleepRestList is null ");
        }
        return FitnessProto$SleepSetting.newBuilder().addAllUsersRest(arrayList).setUserHabitsSwitch(sleepRestSetting.getSleepRestSwitch()).build();
    }

    public static FitnessProto$StayUpBedTimeReminder E(SleepSettingBean.SleepRemind sleepRemind) {
        return FitnessProto$StayUpBedTimeReminder.newBuilder().setStayUpBedTimeSwitch(sleepRemind.getRemindSwitch()).setStayUpBedTime(sleepRemind.getRemindTime()).build();
    }

    public static String b() {
        return lo4.managerApi.getCurrActiveMac();
    }

    public static String c(SportHealthSetting sportHealthSetting) {
        switch (a.a[sportHealthSetting.ordinal()]) {
            case 1:
                return l(15);
            case 2:
                return l(0);
            case 3:
                SleepModelSettings sleepModelSettings = new SleepModelSettings();
                sleepModelSettings.setStartNow(0);
                sleepModelSettings.setTimestamp(0L);
                sleepModelSettings.setAccordRestSwitch(0);
                sleepModelSettings.setStateSync(0);
                sleepModelSettings.setStateSyncUpdateTime(0L);
                return sleepModelSettings.toDbJSON();
            case 4:
                return l(1);
            case 5:
            case 6:
                return l(0);
            case 7:
            case 8:
                SleepSettingBean.SleepRestSetting sleepRestSetting = new SleepSettingBean.SleepRestSetting();
                sleepRestSetting.setSleepRestSwitch(0);
                sleepRestSetting.setSleepRests(new ArrayList());
                return w(sleepRestSetting);
            case 9:
                return l(0);
            default:
                return "";
        }
    }

    public static int d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            Matcher matcher = Pattern.compile("[a-zA-Z].\\d{2}_\\d{4}").matcher(str);
            if (matcher.find()) {
                int iStart = matcher.start();
                String[] strArrSplit = str.substring(iStart, (matcher.end() - iStart) + iStart).split("_");
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue() | (Integer.valueOf(strArrSplit[0].split("\\.")[1]).intValue() << 16);
                f2b.c("SleepSettingUtil", "version:" + ((iIntValue >> 16) & 65535) + " " + (iIntValue & 65535));
                return iIntValue;
            }
        } catch (Exception e) {
            f2b.g("SleepSettingUtil", "getFirmwareVersion error:" + e.getMessage());
        }
        return 0;
    }

    public static int e(int i) {
        return (i >> 8) & 255;
    }

    public static int f() {
        String strB = b();
        if (!strB.isEmpty() && y9k.a(strB).b6()) {
            return y9k.a(strB).h0();
        }
        return 1;
    }

    public static int g(int i) {
        return i & 255;
    }

    public static String h() {
        Context contextA = jf8.a();
        return contextA.getString(contextA.getResources().getIdentifier("settings_sleep_notification_channel_name", TypedValues.Custom.S_STRING, contextA.getPackageName()));
    }

    public static int i(int i, int i2) {
        return (i << 8) | i2;
    }

    public static boolean j() {
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(jf8.a());
        NotificationChannel notificationChannel = notificationManagerCompatFrom.getNotificationChannel("SleepSettingChannelId");
        if (notificationChannel != null) {
            return notificationChannel.getImportance() == 4;
        }
        NotificationChannel notificationChannel2 = new NotificationChannel("SleepSettingChannelId", h(), 4);
        notificationChannel2.enableLights(false);
        notificationChannel2.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel2.setShowBadge(false);
        notificationChannel2.enableVibration(false);
        notificationChannel2.setVibrationPattern(new long[]{0});
        notificationChannel2.setSound(null, null);
        notificationChannel2.setLockscreenVisibility(1);
        notificationManagerCompatFrom.createNotificationChannel(notificationChannel2);
        return true;
    }

    public static boolean k(int i) {
        return i == 1;
    }

    public static String l(int i) {
        return String.valueOf(i);
    }

    public static boolean m() {
        String strB = b();
        if (strB.isEmpty()) {
            return false;
        }
        return y9k.a(strB).b6();
    }

    public static boolean n() {
        return t() || s();
    }

    public static boolean o() {
        b().isEmpty();
        return false;
    }

    public static boolean p() {
        String strB = b();
        if (strB.isEmpty()) {
            return false;
        }
        return y9k.a(strB).f4();
    }

    public static boolean q() {
        return Build.VERSION.SDK_INT >= 30 && xim.o() > 0;
    }

    public static boolean r() {
        return t() && q();
    }

    public static boolean s() {
        return ((Boolean) ur5.d(b()).a(new Function1() { // from class: com.oplus.aiunit.vision.ncj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.o8() || uv5Var.p8());
            }
        })).booleanValue();
    }

    public static boolean t() {
        String strB = b();
        if (strB.isEmpty()) {
            return false;
        }
        return y9k.a(strB).a6();
    }

    public static boolean u() {
        return t() || s();
    }

    public static boolean v() {
        String strB = b();
        if (strB.isEmpty()) {
            return false;
        }
        return ((Boolean) ur5.d(strB).a(new ocj())).booleanValue();
    }

    public static String w(SleepSettingBean.SleepRestSetting sleepRestSetting) {
        return new Gson().toJson(sleepRestSetting);
    }

    public static boolean x(String str) {
        return TextUtils.equals(str, "1");
    }

    public static int y(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            f2b.g("SleepSettingUtil", "str to int error :" + str);
            return 0;
        }
    }

    public static int z(int i) {
        return (e(i) * 60) + g(i);
    }
}
