package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.wsport.data.SleepSettingBean;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class bbo {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.HIGH_RATE_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.STEP_GOAL_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.CALORIE_GOAL_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SportHealthSetting.EXERCISE_TIME_GOAL_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SportHealthSetting.ACTIVITY_GOAL_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SportHealthSetting.STRESS_HIGH_NOTIFY_ENABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SportHealthSetting.EXPERIENCE_PLAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SportHealthSetting.SEDENTARY_REMIND_ENABLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[SportHealthSetting.DISABLE_IN_LUNCH_BREAK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[SportHealthSetting.STRESS_AUTO_MEASURE_ENABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[SportHealthSetting.DAY_EXERCISE_NOTIFICATION_ENABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[SportHealthSetting.SLEEP_BREATHING_RATE_ENABLE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[SportHealthSetting.CONTINUE_SPORT_REMINDER_ENABLE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[SportHealthSetting.END_SPORT_REMINDER_ENABLE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[SportHealthSetting.SLEEP_REM_ENABLE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[SportHealthSetting.ACHIEVEMENT_REMINDER_ENABLE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[SportHealthSetting.HEART_RATE_TYPE.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[SportHealthSetting.AUTO_PAUSE_SPORT_ENABLE.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                a[SportHealthSetting.OXIMETRY.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                a[SportHealthSetting.FALL_DOWN_ENABLE.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                a[SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                a[SportHealthSetting.LOW_SPO2_WARNING_ENABLE.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                a[SportHealthSetting.OSA_ENABLE.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                a[SportHealthSetting.BUTTON_TO_PAUSE_OR_RESUME_ENABLE.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_CLIMBE_ENABLE.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                a[SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                a[SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                a[SportHealthSetting.AFIB_ENABLE.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                a[SportHealthSetting.OXIMETRY_TYPE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                a[SportHealthSetting.QUIET_RATE_VALUE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                a[SportHealthSetting.QUIET_RATE_LOW_VALUE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                a[SportHealthSetting.BED_TIME.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                a[SportHealthSetting.SLEEP_MODEL_SETTINGS.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                a[SportHealthSetting.CLOSE_MUSIC.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                a[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME_SWITCH.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                a[SportHealthSetting.USER_REST.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                a[SportHealthSetting.SPO2_WARNING_VALUE.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                a[SportHealthSetting.AUTO_RECOGNIZE_SPORT_CLIMB_RECORDTYPE.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                a[SportHealthSetting.MEDITATION_BREATH_VALUE.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                a[SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                a[SportHealthSetting.CONSUME_UNIT_VALUE.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                a[SportHealthSetting.WEIGHT_UNIT_VALUE.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                a[SportHealthSetting.MENSTRUAL_CYCLE_ENABLE.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                a[SportHealthSetting.SPORT_CAST_QUERY_MODE.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                a[SportHealthSetting.SLEEP_GOAL.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
        }
    }

    public static int g(boolean z) {
        return z ? 1 : 0;
    }

    public static String h(boolean z) {
        return z ? "1" : "0";
    }

    public static String i(SportHealthSetting sportHealthSetting, String str, String str2) {
        int iV = v(str);
        int i = a.a[sportHealthSetting.ordinal()];
        if (i != 1) {
            if (i != 48) {
                if (i == 49 && (iV < 40 || iV > 50)) {
                    return p(sportHealthSetting, str2);
                }
            } else if (iV < 100 || iV > 150) {
                return p(sportHealthSetting, str2);
            }
        } else if (iV < 100 || iV > 220) {
            return p(sportHealthSetting, str2);
        }
        return str;
    }

    public static int j(String str) {
        try {
            LocalDate localDate = LocalDate.parse(str, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            int year = localDate.getYear();
            int monthValue = localDate.getMonthValue();
            int dayOfMonth = localDate.getDayOfMonth();
            LocalDate localDateNow = LocalDate.now();
            int year2 = localDateNow.getYear();
            int monthValue2 = localDateNow.getMonthValue();
            int i = year2 - year;
            return monthValue2 <= monthValue ? (monthValue2 != monthValue || localDateNow.getDayOfMonth() < dayOfMonth) ? i - 1 : i : i;
        } catch (DateTimeParseException unused) {
            f2b.g("ValueFormatUtils", "data format exception");
            return 30;
        }
    }

    public static String k(SportHealthSetting sportHealthSetting, int i) {
        return a.a[sportHealthSetting.ordinal()] != 1 ? "190" : String.valueOf(220 - i);
    }

    public static long l() {
        return Calendar.getInstance().getTimeInMillis() / 1000;
    }

    public static String m() {
        SleepModelSettings sleepModelSettings = new SleepModelSettings();
        sleepModelSettings.setTimestamp(l());
        sleepModelSettings.setTimestamp(0L);
        sleepModelSettings.setAccordRestSwitch(0);
        sleepModelSettings.setStateSync(0);
        return t(sleepModelSettings);
    }

    public static String n() {
        SleepSettingBean.SleepRestSetting sleepRestSetting = new SleepSettingBean.SleepRestSetting();
        sleepRestSetting.setSleepRestSwitch(0);
        sleepRestSetting.setSleepRests(new ArrayList());
        return u(sleepRestSetting);
    }

    public static String o(SportHealthSetting sportHealthSetting) {
        return null;
    }

    public static String p(SportHealthSetting sportHealthSetting, String str) {
        f2b.c("ValueFormatUtils", "item=" + sportHealthSetting.name() + " deviceModel=" + str);
        switch (a.a[sportHealthSetting.ordinal()]) {
            case 1:
                return "190";
            case 2:
                return b36.b(str).b() ? UserGoalInfo.DEVICE_STEPS_GOAL_DEFAULT : UserGoalInfo.STEPS_GOAL_DEFAULT;
            case 3:
                return "300";
            case 4:
                return b36.b(str).b() ? "10" : UserGoalInfo.WORKOUT_GOAL_DEFAULT;
            case 5:
                return b36.b(str).b() ? "10" : UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT;
            case 6:
                return b36.b(str).v2() ? "0" : "1";
            case 27:
                if (b36.b(str).i6()) {
                    return "0";
                }
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return "1";
            case 28:
                return ((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.vao
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DeviceModel deviceModel = (DeviceModel) obj;
                        return Boolean.valueOf(deviceModel.F7() || deviceModel.j8() || deviceModel.I7());
                    }
                })).booleanValue() ? "0" : "1";
            case 29:
                return (((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.wao
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((DeviceModel) obj).F7());
                    }
                })).booleanValue() || ((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.xao
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((DeviceModel) obj).R7());
                    }
                })).booleanValue()) ? String.valueOf(1) : ((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.yao
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DeviceModel deviceModel = (DeviceModel) obj;
                        return Boolean.valueOf(deviceModel.I7() || deviceModel.j8());
                    }
                })).booleanValue() ? String.valueOf(2) : String.valueOf(3);
            case 30:
                return ((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.zao
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((DeviceModel) obj).j8());
                    }
                })).booleanValue() ? "0" : "1";
            case 31:
            case 32:
                return ((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.abo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((DeviceModel) obj).F7());
                    }
                })).booleanValue() ? "0" : "1";
            case 46:
                if (b36.b(str).s3()) {
                    return "1";
                }
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
                return "0";
            case 47:
                return String.valueOf(1);
            case 48:
                return "120";
            case 49:
                return "45";
            case 50:
                return s(15);
            case 51:
                return s(0);
            case 52:
                return m();
            case 53:
            case 54:
            case 55:
                return s(0);
            case 56:
                return n();
            case 57:
                return "90";
            case 66:
            case 67:
            case 68:
                if (nl0.a(jf8.a()).equals("US")) {
                    return "2";
                }
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
                return "1";
            case 69:
                return ((MenstrualService) u1.c().a("/menstrual/MenstrualService").navigation()).F() ? "1" : "0";
            case 70:
                return String.valueOf(0);
            default:
                return "";
        }
    }

    public static String q(SportHealthSetting sportHealthSetting, int i) {
        int i2 = a.a[sportHealthSetting.ordinal()];
        return i2 != 1 ? i2 != 34 ? "190" : i > 55 ? "1" : "0" : String.valueOf(220 - i);
    }

    public static boolean r(int i) {
        return i == 1;
    }

    public static String s(int i) {
        return String.valueOf(i);
    }

    public static String t(SleepModelSettings sleepModelSettings) {
        return new Gson().toJson(sleepModelSettings);
    }

    public static String u(SleepSettingBean.SleepRestSetting sleepRestSetting) {
        return new Gson().toJson(sleepRestSetting);
    }

    public static int v(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            f2b.g("ValueFormatUtils", "str to int error :" + str);
            return 0;
        }
    }

    public static boolean w(String str) {
        return TextUtils.equals(str, "1");
    }
}
