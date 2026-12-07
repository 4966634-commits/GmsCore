package com.oplus.aiunit.vision;

import android.os.Build;
import android.util.Log;
import com.oplus.os.OplusBuild;

/* loaded from: classes9.dex */
public class th2 {
    public static String a;
    public static String b;

    public static boolean a() throws ClassNotFoundException {
        try {
            Class.forName("com.oplus.os.OplusBuild");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(int i, int i2) {
        if (Build.VERSION.SDK_INT <= 31) {
            return false;
        }
        if (c() > i) {
            return true;
        }
        return c() == i && d() >= i2;
    }

    public static int c() {
        a = a() ? "com.oplus.os.OplusBuild" : yb2.c().d();
        b = a() ? "getOplusOSVERSION" : yb2.c().e();
        try {
            Class<?> cls = Class.forName(a);
            return Build.VERSION.SDK_INT > 31 ? OplusBuild.VERSION.SDK_VERSION : ((Integer) cls.getDeclaredMethod(b, null).invoke(cls, null)).intValue();
        } catch (Throwable th) {
            Log.e("COUIVersionUtil", "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static int d() {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                return OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static boolean e() {
        return c() != 0;
    }
}
