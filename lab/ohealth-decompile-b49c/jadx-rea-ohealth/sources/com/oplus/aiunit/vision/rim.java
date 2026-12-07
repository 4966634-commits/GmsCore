package com.oplus.aiunit.vision;

import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class rim {
    public static volatile Method a;

    public static String a(String str, String str2) {
        try {
            if (a == null) {
                synchronized (rim.class) {
                    try {
                        if (a == null) {
                            a = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                        }
                    } finally {
                    }
                }
            }
            return (String) a.invoke(null, str, str2);
        } catch (Throwable th) {
            lm.c(rim.class.getSimpleName(), "get system properties failed! exception:" + th.getMessage());
            return str2;
        }
    }
}
