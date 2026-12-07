package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.x74;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public final class kk8 extends x74.a {
    public final Gson a;

    public kk8(Gson gson) {
        this.a = gson;
    }

    public static kk8 a() {
        return b(new Gson());
    }

    public static kk8 b(Gson gson) {
        if (gson != null) {
            return new kk8(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, g3h g3hVar) {
        return new lk8(this.a, this.a.getAdapter(TypeToken.get(type)));
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
        return new mk8(this.a, this.a.getAdapter(TypeToken.get(type)));
    }
}
