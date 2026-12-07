package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* loaded from: classes4.dex */
public final class crg {
    public static <T> T a(Class<T> cls, InvocationHandler invocationHandler) {
        jse.s(invocationHandler);
        jse.m(cls.isInterface(), "%s is not an interface", cls);
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
