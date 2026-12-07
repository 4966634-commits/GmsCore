package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

/* loaded from: classes4.dex */
public class la<T> implements x74<ResponseBody, T> {
    public Gson a;
    public Type b;

    public la(Gson gson, Type type) {
        this.a = gson;
        this.b = type;
    }

    @Override // com.oplus.aiunit.vision.x74
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(ResponseBody responseBody) throws IOException {
        try {
            try {
                return (T) this.a.fromJson(responseBody.string(), this.b);
            } catch (Exception e) {
                vb.a("AcIntercept.RespBodyConverter", "convert Exception " + e.getMessage());
                responseBody.close();
                return null;
            }
        } finally {
            responseBody.close();
        }
    }
}
