package com.oplus.aiunit.vision;

import java.lang.reflect.Constructor;
import sun.reflect.ReflectionFactory;

/* loaded from: classes12.dex */
public final class qfd {
    public static <T> Constructor<T> a(Class<T> cls, Constructor<Object> constructor) {
        return ReflectionFactory.getReflectionFactory().newConstructorForSerialization(cls, constructor);
    }
}
