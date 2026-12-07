package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class zqg {
    public static String a = "ReflectHelp";
    public static boolean b = false;

    public static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable th) {
            if (!b) {
                return null;
            }
            Log.w(a, "reflect:" + th.getMessage());
            return null;
        }
    }

    public static Method b(Class cls, String str, Class[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Exception unused) {
                    return cls.getMethod(str, clsArr);
                }
            } catch (Exception unused2) {
                if (cls.getSuperclass() != null) {
                    return b(cls.getSuperclass(), str, clsArr);
                }
            }
        }
        return null;
    }

    public static Object c(Class cls, String str, Class[] clsArr, Object[] objArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                Method methodB = b(cls, str, clsArr);
                if (methodB != null) {
                    methodB.setAccessible(true);
                    return methodB.invoke(null, objArr);
                }
            } catch (Throwable th) {
                if (b) {
                    Log.w(a, "reflect:" + th.getMessage());
                }
            }
        }
        return null;
    }
}
