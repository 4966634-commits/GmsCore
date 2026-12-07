package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class arg {
    public static Object a = null;
    public static Method b = null;
    public static int c = -9999;

    static {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Log.e("ReflectHelper", "getDeclaredMethod:" + declaredMethod2);
            Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
            b = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            a = method.invoke(null, null);
        } catch (Throwable unused) {
        }
    }

    public static boolean a(String... strArr) {
        Method method;
        Object obj = a;
        if (obj != null && (method = b) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean b() {
        return a("L");
    }

    public static void c(Context context) {
        if (b() || context == null) {
            return;
        }
        synchronized (arg.class) {
            try {
                if (c != -9999) {
                    return;
                }
                c = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
