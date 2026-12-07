package com.oplus.aiunit.vision;

/* loaded from: classes11.dex */
public class ag {
    public static int a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(ug.a());
            return ((Integer) cls.getDeclaredMethod(ug.b(), null).invoke(cls, null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
