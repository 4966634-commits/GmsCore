package com.oplus.aiunit.vision;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public interface x74<F, T> {

    public static abstract class a {
        public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
            return Utils.g(i, parameterizedType);
        }

        public static Class<?> getRawType(Type type) {
            return Utils.h(type);
        }

        public x74<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, g3h g3hVar) {
            return null;
        }

        public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
            return null;
        }

        public x74<?, String> stringConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
            return null;
        }
    }

    T convert(F f) throws IOException;
}
