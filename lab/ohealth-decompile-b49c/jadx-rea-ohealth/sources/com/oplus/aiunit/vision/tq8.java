package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes10.dex */
public final class tq8 implements Interceptor {
    public static final Charset b = Charset.forName("UTF-8");
    public b a;

    public static class a implements b {
        public boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // com.oplus.aiunit.vision.tq8.b
        public boolean a(String str) {
            return this.a;
        }
    }

    public interface b {
        boolean a(String str);
    }

    public tq8(b bVar) {
        this.a = bVar == null ? new a(true) : bVar;
    }

    public final boolean a(String str) {
        return TextUtils.isEmpty(str) || !str.contains("v1/c2s/h5/auth");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        Headers headers = request.headers();
        if (!a(request.url().getUrl())) {
            return chain.proceed(request.newBuilder().headers(headers.newBuilder().add("Content-Type:application/json").build()).build());
        }
        if (requestBodyBody != null) {
            l22 l22Var = new l22();
            requestBodyBody.writeTo(l22Var);
            Charset charset = b;
            MediaType contentType = requestBodyBody.getContentType();
            Charset charset2 = contentType != null ? contentType.charset(charset) : charset;
            if (charset2 != null) {
                charset = charset2;
            }
            headers = headers.newBuilder().addAll(Headers.of(ti.a.a(jf8.a(), l22Var.x(charset), this.a.a(request.url().getUrl())))).build();
        }
        return chain.proceed(request.newBuilder().headers(headers.newBuilder().add("Content-Type:application/json").build()).build());
    }
}
