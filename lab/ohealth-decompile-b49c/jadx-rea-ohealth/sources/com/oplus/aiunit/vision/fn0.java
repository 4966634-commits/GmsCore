package com.oplus.aiunit.vision;

import java.lang.reflect.Array;

/* loaded from: classes9.dex */
public final class fn0 {
    public static Object a(Class cls, int i) {
        return Array.newInstance((Class<?>) cls, i);
    }

    public static void b(Object obj, int i, Object obj2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Array.set(obj, i, obj2);
    }
}
