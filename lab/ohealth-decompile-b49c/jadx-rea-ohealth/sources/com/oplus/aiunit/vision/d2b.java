package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes12.dex */
public class d2b {
    public static void a(int i, String str, String str2) {
        if (i >= 3) {
            String str3 = "OcrClient." + str;
            if (i == 2) {
                Log.v(str3, str2);
                return;
            }
            if (i == 3) {
                Log.d(str3, str2);
                return;
            }
            if (i == 4) {
                Log.i(str3, str2);
            } else if (i == 5) {
                Log.w(str3, str2);
            } else {
                if (i != 6) {
                    return;
                }
                Log.e(str3, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        a(3, str, str2);
    }

    public static void c(String str, String str2) {
        a(6, str, str2);
    }

    public static void d(String str, String str2, Throwable th) {
        a(6, str, str2 + ": " + th);
    }

    public static void e(String str, String str2) {
        a(4, str, str2);
    }

    public static void f(String str, String str2) {
        a(5, str, str2);
    }
}
