package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes11.dex */
public class zcl {
    public static boolean a = ml0.n();

    public static void a(String str, String str2) {
        d(0, str, str2);
    }

    public static void b(int i, String str, String str2) {
        if (i == 0) {
            e(str, str2);
            return;
        }
        if (i == 1) {
            g(str, str2);
            return;
        }
        if (i == 2) {
            h(str, str2);
        } else if (i == 3) {
            i(str, str2);
        } else {
            if (i != 4) {
                return;
            }
            f(str, str2);
        }
    }

    public static void c(String str, String str2) {
        d(1, str, str2);
    }

    public static void d(int i, String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (bytes.length < 4000) {
            b(i, str, str2);
            return;
        }
        for (int i2 = 0; i2 < bytes.length; i2 += 4000) {
            b(i, str, new String(bytes, i2, Math.min(bytes.length - i2, 4000)));
        }
    }

    public static void e(String str, String str2) {
        if (a) {
            v2b.b(str, str2);
            Log.d(str, str2);
        }
    }

    public static void f(String str, String str2) {
        v2b.c(str, str2);
        f2b.c(str, str2);
    }

    public static void g(String str, String str2) {
        v2b.e(str, str2);
        f2b.c(str, str2);
    }

    public static void h(String str, String str2) {
        if (a) {
            v2b.i(str, str2);
            Log.v(str, str2);
        }
    }

    public static void i(String str, String str2) {
        v2b.j(str, str2);
        f2b.c(str, str2);
    }
}
