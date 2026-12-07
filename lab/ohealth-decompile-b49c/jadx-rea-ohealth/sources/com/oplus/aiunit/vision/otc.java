package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes10.dex */
public class otc implements Interceptor {
    public static final Charset a = StandardCharsets.UTF_8;

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strC = tka.c();
        f2b.c("RsaEncryptInterceptor", "encrypt | publicKey= " + strC);
        try {
            String strC2 = p8h.c(str, strC);
            if (strC2 != null) {
                return strC2.replaceAll("\\s*", "");
            }
        } catch (Exception e) {
            f2b.h("RsaEncryptInterceptor", "encrypt e= " + e.getMessage(), e);
            f2b.g("RsaEncryptInterceptor", e.getMessage());
        }
        return str;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        MediaType contentType = requestBodyBody.getContentType();
        boolean z = contentType != null && contentType.type().equalsIgnoreCase("multipart");
        f2b.c("RsaEncryptInterceptor", "intercept body=" + requestBodyBody.getClass().getName() + " isMultipart=" + z + " url=" + request.url().getUrl() + " method=" + request.method());
        if (z) {
            return chain.proceed(request);
        }
        Charset charset = a;
        if (contentType != null) {
            try {
                charset = contentType.charset(charset);
            } catch (UnsupportedCharsetException unused) {
                f2b.c("RsaEncryptInterceptor", "intercept | Couldn't decode the response body");
            }
        }
        l22 l22Var = new l22();
        requestBodyBody.writeTo(l22Var);
        String strX = l22Var.x(charset);
        f2b.c("RsaEncryptInterceptor", "intercept | data=" + strX);
        if (TextUtils.isEmpty(strX)) {
            return chain.proceed(request);
        }
        String strA = a(strX);
        f2b.c("RsaEncryptInterceptor", "intercept encryptData=" + strA);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.post(RequestBody.create(contentType, strA));
        return chain.proceed(builderNewBuilder.build());
    }
}
