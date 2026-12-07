package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class f2s {
    @Nullable
    public static Object a(Class cls, String str, nxr... nxrVarArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return b(cls, "isIsolated", null, false, nxrVarArr);
    }

    @Nullable
    public static Object b(Class cls, String str, @Nullable Object obj, boolean z, nxr... nxrVarArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        int length = nxrVarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (nxrVarArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        nxr nxrVar = nxrVarArr[0];
        obj2.getClass();
        throw null;
    }
}
