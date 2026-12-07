package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n8h implements Interceptor {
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

    public final String b(String str) {
        try {
            return new JSONObject(str).getString("symmetricKey");
        } catch (JSONException e) {
            f2b.g("RsaEncryptInterceptor", e.getMessage());
            return "";
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        MediaType contentType = requestBodyBody.getContentType();
        boolean z = contentType != null && contentType.type().equalsIgnoreCase("multipart");
        f2b.c("RsaEncryptInterceptor", "intercept body=" + requestBodyBody.getClass().getName() + " isMultipart=" + z + " url=" + request.url().getUrl() + " method=" + request.method());
        if (z) {
            return chain.proceed(request);
        }
        Charset charset = a;
        l22 l22Var = new l22();
        requestBodyBody.writeTo(l22Var);
        String strDecode = URLDecoder.decode(l22Var.x(charset).trim(), "utf-8");
        f2b.c("RsaEncryptInterceptor", "intercept | data=" + strDecode);
        if (TextUtils.isEmpty(strDecode)) {
            return chain.proceed(request);
        }
        String strA = a(strDecode);
        String strB = b(strDecode);
        f2b.c("RsaEncryptInterceptor", "intercept encryptData= " + strA + " symmetricKey=" + strB);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.tag(strB);
        builderNewBuilder.post(RequestBody.create(contentType, strA));
        return chain.proceed(builderNewBuilder.build());
    }
}
