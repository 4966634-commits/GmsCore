package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.camera.core.processing.util.GLUtils;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class i55 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("yyyyMMdd");
    public static ThreadLocal<SimpleDateFormat> b = new ThreadLocal<>();
    public static final DecimalFormatSymbols c = new DecimalFormatSymbols(Locale.CHINA);
    public static final DecimalFormat d = new DecimalFormat("00");
    public static final DecimalFormat e = new DecimalFormat("0");
    public static final DecimalFormat f = new DecimalFormat(GLUtils.VERSION_UNKNOWN);
    public static final DecimalFormat g = new DecimalFormat("0.00");

    public static String a(long j, String str) {
        try {
            p().applyPattern(str);
            return p().format(new Date(j));
        } catch (Exception e2) {
            f2b.g("dateFormat", e2.getMessage());
            return String.valueOf(j);
        }
    }

    public static String b(long j, String str, TimeZone timeZone) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(date);
    }

    public static String c(long j) {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm", Locale.ENGLISH).format(Long.valueOf(j));
    }

    public static long d(String str) {
        try {
            return LocalDate.parse(str, a).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (Exception e2) {
            f2b.g("dateStrToTimeStamp() error", e2.getMessage());
            return 0L;
        }
    }

    public static boolean e(long j, long j2) {
        if (j >= 0 && j2 >= 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
                return true;
            }
        }
        return false;
    }

    public static String f(LocalDate localDate, String str) {
        return op9.d(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), str);
    }

    public static String g(String str) {
        p().applyPattern(str);
        return p().format(new Date(System.currentTimeMillis()));
    }

    public static long h(String str, String str2) {
        p().applyPattern(str2);
        try {
            return p().parse(str).getTime();
        } catch (ParseException e2) {
            f2b.g("DateUtils", "getDateMillis " + e2.getMessage());
            return 0L;
        }
    }

    public static int i(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.setTimeZone(TimeZone.getDefault());
        return calendar.get(5);
    }

    public static int j(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(7) - 1;
        if (i == 0) {
            return 7;
        }
        return i;
    }

    public static long k(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long l(long j, int i) {
        return j - (i * 86400000);
    }

    public static long m(long j, int i) {
        return j + (i * 86400000);
    }

    public static String n(double d2, double d3, int i, RoundingMode roundingMode) {
        double dO = o(d2, d3, i, roundingMode);
        if (i == 1) {
            DecimalFormat decimalFormat = new DecimalFormat(GLUtils.VERSION_UNKNOWN);
            decimalFormat.setRoundingMode(roundingMode);
            return decimalFormat.format(dO);
        }
        if (i != 2) {
            DecimalFormat decimalFormat2 = new DecimalFormat("0");
            decimalFormat2.setRoundingMode(roundingMode);
            return decimalFormat2.format(dO);
        }
        DecimalFormat decimalFormat3 = new DecimalFormat("0.00");
        decimalFormat3.setRoundingMode(roundingMode);
        return decimalFormat3.format(dO);
    }

    public static double o(double d2, double d3, int i, RoundingMode roundingMode) {
        if (d3 > d2) {
            return (d2 * 100.0d) / d3;
        }
        return 100.0d;
    }

    public static SimpleDateFormat p() {
        SimpleDateFormat simpleDateFormat = b.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat();
        b.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public static int q(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(1);
    }

    public static String r(Long l) {
        return DateUtils.formatDateTime(jf8.a(), l.longValue(), 17);
    }

    public static String s(LocalDate localDate) {
        Context contextA = jf8.a();
        String[] strArr = {contextA.getString(com.heytap.health.base.R$string.lib_base_date_monday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_tuesday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_wednesday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_thursday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_friday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_saturday), contextA.getString(com.heytap.health.base.R$string.lib_base_date_sunday)};
        return localDate.getYear() == LocalDate.now().getYear() ? String.format("%s，%s", f(localDate, "MMMdd"), strArr[localDate.getDayOfWeek().getValue() - 1]) : String.format("%s，%s", f(localDate, "yyyyMMMdd"), strArr[localDate.getDayOfWeek().getValue() - 1]);
    }

    public static boolean t(int i, int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(5, i4);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(System.currentTimeMillis()));
        calendar2.add(1, -i);
        return calendar2.before(calendar);
    }
}
