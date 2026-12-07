package com.heytap.mspsdk.util;

import android.annotation.SuppressLint;
import com.heytap.mspsdk.log.MspLog;

/* loaded from: classes9.dex */
public class h {
    public static Class<?> a;

    @SuppressLint({"PrivateApi"})
    public static Class<?> a() {
        try {
            return Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e) {
            MspLog.w("SystemPropertyReflect", e.getMessage());
            return null;
        }
    }

    public static String b(String str, String str2) {
        if (!c()) {
            return str2;
        }
        try {
            return (String) a.getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            MspLog.w("SystemPropertyReflect", th.getMessage());
            return str2;
        }
    }

    public static boolean c() {
        if (a != null) {
            return true;
        }
        Class<?> clsA = a();
        a = clsA;
        return clsA != null;
    }
}
