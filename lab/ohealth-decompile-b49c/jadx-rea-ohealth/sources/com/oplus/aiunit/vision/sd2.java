package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes9.dex */
public class sd2 {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;
    public static Boolean h;
    public static int i;

    static {
        boolean zE = e("COUI", 2);
        a = zE;
        boolean zE2 = e("COUI", 3);
        b = zE2;
        boolean zE3 = e("COUI", 4);
        c = zE3;
        boolean zE4 = e("COUI", 5);
        d = zE4;
        boolean zE5 = e("COUI", 6);
        e = zE5;
        boolean zE6 = e("COUI", 7);
        f = zE6;
        g = (zE || zE2 || zE3 || zE4 || zE5 || zE6) ? false : true;
        h = null;
        i = 4;
    }

    public static void a(String str, String str2) {
        if (i <= 3 || Log.isLoggable(str, 3) || b) {
            Log.d(str, str2);
        }
    }

    public static void b(boolean z, String str, String str2) {
        if (z) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (i <= 6 || Log.isLoggable(str, 6) || e) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (i <= 4 || Log.isLoggable(str, 4) || c) {
            Log.i(str, str2);
        }
    }

    public static boolean e(String str, int i2) {
        return Log.isLoggable(str, i2);
    }

    public static void f(String str, String str2) {
        if (i <= 2 || Log.isLoggable(str, 2) || a) {
            Log.v(str, str2);
        }
    }

    public static void g(String str, String str2) {
        if (i <= 5 || Log.isLoggable(str, 5) || d) {
            Log.w(str, str2);
        }
    }
}
