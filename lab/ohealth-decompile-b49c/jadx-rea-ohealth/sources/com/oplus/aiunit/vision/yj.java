package com.oplus.aiunit.vision;

import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class yj {
    public static volatile Method a;

    public static String a(String str, String str2) {
        try {
            if (a == null) {
                synchronized (yj.class) {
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
            AcLogUtil.e("AcSystemPropertyUtils", th.toString());
            return str2;
        }
    }
}
