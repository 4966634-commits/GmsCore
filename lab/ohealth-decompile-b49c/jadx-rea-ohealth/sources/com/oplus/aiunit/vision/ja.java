package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.x74;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes4.dex */
public class ja extends x74.a {
    public Gson a;

    public ja(Gson gson) {
        this.a = gson;
    }

    public static ja a() {
        return b(new GsonBuilder().disableHtmlEscaping().create());
    }

    public static ja b(Gson gson) {
        return new ja(gson);
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, g3h g3hVar) {
        return new ka(this.a, this.a.getAdapter(TypeToken.get(type)));
    }

    @Override // com.oplus.aiunit.vision.x74.a
    public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
        return new la(this.a, type);
    }
}
