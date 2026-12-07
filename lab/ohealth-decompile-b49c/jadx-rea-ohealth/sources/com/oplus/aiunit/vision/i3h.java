package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import com.oplus.aiunit.vision.g3h;
import com.oplus.aiunit.vision.x74;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;

/* loaded from: classes10.dex */
public class i3h {

    public static final class a<T> implements x74<T, RequestBody> {
        public static final MediaType c = MediaType.get("application/json; charset=UTF-8");
        public static final Charset d = Charset.forName("UTF-8");
        public final Gson a;
        public final TypeAdapter<T> b;

        public a(Gson gson, TypeAdapter<T> typeAdapter) {
            this.a = gson;
            this.b = typeAdapter;
        }

        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody convert(T t) throws IOException {
            l22 l22Var = new l22();
            JsonWriter jsonWriterNewJsonWriter = this.a.newJsonWriter(new OutputStreamWriter(l22Var.i0(), d));
            this.b.write(jsonWriterNewJsonWriter, t);
            jsonWriterNewJsonWriter.close();
            return RequestBody.create(c, l22Var.A());
        }
    }

    public static class b extends x74.a {
        public Gson a;

        @Override // com.oplus.aiunit.vision.x74.a
        public x74<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, g3h g3hVar) {
            return new a(this.a, this.a.getAdapter(TypeToken.get(type)));
        }

        @Override // com.oplus.aiunit.vision.x74.a
        public x74<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, g3h g3hVar) {
            return new c();
        }

        public b() {
            this.a = new Gson();
        }
    }

    public static final class c implements x74<ResponseBody, String> {
        @Override // com.oplus.aiunit.vision.x74
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(ResponseBody responseBody) throws IOException {
            return responseBody.string();
        }
    }

    public static g3h b(String str) {
        return new g3h.b().c(oi.b.i(str)).g(c()).b(new b()).e();
    }

    public static OkHttpClient c() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.oplus.aiunit.vision.h3h
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                f2b.u("Retrofit", str);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        return new OkHttpClient.Builder().addInterceptor(httpLoggingInterceptor).build();
    }
}
