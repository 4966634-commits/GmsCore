package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class op9 {
    public static final Object a = new Object();

    @Deprecated
    public static String a(Context context, long j) {
        String[][] strArr = {new String[]{"MONDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_monday)}, new String[]{"TUESDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_tuesday)}, new String[]{"WEDNESDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_wednesday)}, new String[]{"THURSDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_thursday)}, new String[]{"FRIDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_friday)}, new String[]{"SATURDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_saturday)}, new String[]{"SUNDAY", context.getString(com.heytap.health.base.R$string.lib_base_date_sunday)}};
        String strValueOf = String.valueOf(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().getDayOfWeek());
        for (int i = 0; i < 7; i++) {
            if (strValueOf.equals(strArr[i][0])) {
                return strArr[i][1];
            }
        }
        return strValueOf;
    }

    public static boolean b(long j, long j2) {
        if (Math.abs(j - j2) > 86400000) {
            return false;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate().toEpochDay() == 0;
    }

    public static boolean c(long j, long j2) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate();
        return localDate.getYear() == localDate2.getYear() && localDate.getMonthValue() == localDate2.getMonthValue();
    }

    public static String d(long j, String str) {
        return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), str), new Date(j)).toString();
    }
}
