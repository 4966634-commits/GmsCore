package com.oplus.aiunit.vision;

import com.google.android.material.timepicker.TimeModel;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes8.dex */
public class d3d {
    public static String a(int i, double d) {
        BigDecimal scale = new BigDecimal(String.valueOf(d)).setScale(i, RoundingMode.DOWN);
        return i1f.c() ? String.format(Locale.getDefault(), "%.2f", Double.valueOf(scale.doubleValue())) : scale.toString();
    }

    public static String b(double d, int i) {
        return String.format(Locale.getDefault(), "%." + i + "f", Double.valueOf(d));
    }

    public static String c(int i, int i2) {
        return "\u202a" + String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i), Integer.valueOf(i2)) + "\u202c";
    }

    public static String d(int i, int i2, int i3) {
        if (i > 0) {
            return "\u202a" + String.format(Locale.getDefault(), "%d:%02d:%02d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)) + "\u202c";
        }
        return "\u202a" + String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3)) + "\u202c";
    }

    public static String e(int i) {
        return String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Integer.valueOf(i));
    }

    public static String f(long j) {
        return String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Long.valueOf(j));
    }

    public static String g(double d) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setGroupingUsed(false);
        return numberFormat.format(d);
    }

    public static String h(int i, int i2) {
        return String.format(Locale.getDefault(), "%0" + i2 + "d", Integer.valueOf(i));
    }

    public static String i(int i) {
        return "\u202a" + e(i) + "%\u202c";
    }

    public static String j(int i, int i2) {
        return "\u202a" + e(i) + "-" + e(i2) + "\u202c";
    }
}
