package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public abstract class l4i<T> {
    public static <T> l4i<T> b(g3h g3hVar, Method method) {
        pyg pygVarB = pyg.b(g3hVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (Utils.j(genericReturnType)) {
            throw Utils.m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return retrofit2.a.f(g3hVar, method, pygVarB);
        }
        throw Utils.m(method, "Service methods cannot return void.", new Object[0]);
    }

    public abstract T a(Object[] objArr);
}
