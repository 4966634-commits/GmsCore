package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.x74;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public final class gpd extends x74.a {
    public static final x74.a a = new gpd();

    public static final class a<T> implements x74<ResponseBody, Optional<T>> {
        public final x74<ResponseBody, T> a;

        public a(x74<ResponseBody, T> x74Var) {
            this.a = x74Var;
        }

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.a.convert(responseBody));
        }
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
        if (x74.a.getRawType(type) != Optional.class) {
            return null;
        }
        return new a(g3hVar.i(x74.a.getParameterUpperBound(0, (ParameterizedType) type), annotationArr));
    }
}
