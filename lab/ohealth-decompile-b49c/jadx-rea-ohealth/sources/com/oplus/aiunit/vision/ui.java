package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class ui {
    public static String a = "AcRefInvokeUtil";

    public static <T> T a(String str, Class<T> cls) throws ClassNotFoundException, SecurityException {
        try {
            Class<?> cls2 = Class.forName(str);
            if (cls.isAssignableFrom(cls2)) {
                Method methodB = b(cls2, "getInstance");
                if (methodB == null) {
                    return (T) cls2.newInstance();
                }
                methodB.setAccessible(true);
                return (T) methodB.invoke(null, null);
            }
        } catch (Exception e) {
            AcLogUtil.e(a, "createObject exception " + e);
        }
        return null;
    }

    @NonNull
    public static Method b(Class cls, String str) {
        try {
            return cls.getDeclaredMethod(str, null);
        } catch (NoSuchMethodException e) {
            AcLogUtil.e(a, "getMethod exception " + e.getMessage());
            return null;
        }
    }
}
