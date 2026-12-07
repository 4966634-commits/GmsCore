package com.oplus.aiunit.vision;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class rdn {
    public static int a = 3600000;
    public static int b = 60000;

    public static String a(int i) {
        return b(e(i), g(i));
    }

    public static String b(int i, int i2) {
        return String.format(ed7.c(com.heytap.health.band.R$string.band_settings_time_format), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static String c() {
        try {
            return h("persist.sys.timezone").split("/")[r0.length - 1].replace("_", " ");
        } catch (Exception e) {
            f2b.g("TimeFormatUtils", "[getDefaultTimezoneCity] --> " + e.getMessage());
            return "";
        }
    }

    public static int d(TimeZone timeZone) {
        if (timeZone == null) {
            return 0;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        return timeZone.getRawOffset() + (timeZone.inDaylightTime(calendar.getTime()) ? timeZone.getDSTSavings() : 0);
    }

    public static int e(int i) {
        return (i & 65280) >> 8;
    }

    public static int f(int i, int i2) {
        return (i << 8) | (i2 & 255);
    }

    public static int g(int i) {
        return i & 255;
    }

    public static String h(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            f2b.g("TimeFormatUtils", "[reflectGetZoneId] --> " + e.getMessage());
            return null;
        }
    }

    public static String i(int i) {
        return String.format("%s%+02d%s%02d", "GMT", Integer.valueOf((i / a) % 24), ":", Integer.valueOf(Math.abs((i / b) % 60)));
    }
}
