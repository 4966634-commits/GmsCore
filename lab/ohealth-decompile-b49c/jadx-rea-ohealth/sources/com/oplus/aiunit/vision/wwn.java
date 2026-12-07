package com.oplus.aiunit.vision;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes4.dex */
public abstract class wwn<T> {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        jse.m(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
