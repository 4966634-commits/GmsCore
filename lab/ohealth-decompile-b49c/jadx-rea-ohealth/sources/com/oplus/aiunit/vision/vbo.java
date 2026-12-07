package com.oplus.aiunit.vision;

import android.os.Build;
import android.util.Log;
import com.oplus.os.OplusBuild;

/* loaded from: classes7.dex */
public final class vbo {
    public static final String a = c();
    public static final String b = a();

    public static String a() {
        return e() ? "com.oplus.appplatform" : (String) b();
    }

    public static Object b() {
        return aco.a();
    }

    public static String c() {
        return e() ? "com.oplus.appplatform.dispatcher" : (String) d();
    }

    public static Object d() {
        return aco.b();
    }

    public static boolean e() {
        try {
            return OplusBuild.getOplusOSVERSION() >= 22;
        } catch (Throwable th) {
            Log.d("VersionUtils", "Get OsVersion Exception : " + th.toString());
            return false;
        }
    }

    public static boolean f() {
        return true;
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 31 || "S".equals(Build.VERSION.CODENAME);
    }
}
