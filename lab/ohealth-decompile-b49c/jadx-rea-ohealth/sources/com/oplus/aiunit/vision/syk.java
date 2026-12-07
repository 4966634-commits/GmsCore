package com.oplus.aiunit.vision;

import java.util.Locale;

/* loaded from: classes7.dex */
public class syk {
    public static String a(int i) {
        if (i <= 0) {
            return "--'--\"";
        }
        int iA = (int) nv8.a(i);
        return String.format(Locale.getDefault(), "%1$d'%2$02d\"", Integer.valueOf(iA / 60), Integer.valueOf(iA % 60));
    }

    public static String b(int i) {
        if (i <= 0) {
            return "-- " + cwk.f(0);
        }
        double dM = fwk.m(3600.0d / i);
        return yyk.m(yyk.l(dM)) + " " + cwk.f((int) dM);
    }

    public static boolean c(int i) {
        if (bfk.j(i)) {
            return true;
        }
        return (bfk.i(i) && i != 34) || bfk.l(i);
    }
}
