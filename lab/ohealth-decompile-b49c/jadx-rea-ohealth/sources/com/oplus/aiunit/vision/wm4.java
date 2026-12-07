package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes8.dex */
public class wm4 {
    public static final boolean a = ml0.n();

    public static void a(String str, String str2) {
        if (a) {
            v2b.b(str, str2);
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        v2b.c(str, str2);
        if (a) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2) {
        v2b.e(str, str2);
        if (a) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        v2b.j(str, str2);
        if (a) {
            Log.w(str, str2);
        }
    }
}
