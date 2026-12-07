package com.oplus.aiunit.vision;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public interface do2<R, T> {

    public static abstract class a {
        public static Type b(int i, ParameterizedType parameterizedType) {
            return Utils.g(i, parameterizedType);
        }

        public static Class<?> c(Type type) {
            return Utils.h(type);
        }

        public abstract do2<?, ?> a(Type type, Annotation[] annotationArr, g3h g3hVar);
    }

    Type a();

    T b(bo2<R> bo2Var);
}
