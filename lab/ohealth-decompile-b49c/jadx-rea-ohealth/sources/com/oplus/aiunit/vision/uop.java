package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.olc;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes2.dex */
public final class uop implements Interceptor {
    public static final Charset a = Charset.forName("UTF-8");

    private boolean a(String str) {
        return TextUtils.isEmpty(str) || !str.contains("v1/c2s/h5/auth");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        hnp.d("WfStoreHeaderInterceptor", "intercept ...");
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        Headers headers = request.headers();
        if (!a(request.url().getUrl())) {
            return chain.proceed(request.newBuilder().removeHeader("User-Agent").headers(headers.newBuilder().add("Content-Type:application/json").build()).build());
        }
        if (requestBodyBody != null) {
            l22 l22Var = new l22();
            if (requestBodyBody instanceof olc) {
                Iterator<olc.a> it = ((olc) requestBodyBody).a().iterator();
                while (it.hasNext()) {
                    l22Var.P(it.next().a());
                }
            } else {
                requestBodyBody.writeTo(l22Var);
            }
            Charset charset = a;
            MediaType contentType = requestBodyBody.getContentType();
            Charset charset2 = contentType != null ? contentType.charset(charset) : charset;
            if (charset2 != null) {
                charset = charset2;
            }
            headers = headers.newBuilder().addAll(Headers.of(vop.a(jf8.a(), l22Var.x(charset)))).build();
        }
        return chain.proceed(request.newBuilder().removeHeader("User-Agent").headers(headers.newBuilder().add("Content-Type:application/json").build()).build());
    }
}
