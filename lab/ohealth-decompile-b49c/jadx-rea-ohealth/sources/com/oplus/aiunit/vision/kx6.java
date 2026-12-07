package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.accessory.BaseMessage;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes10.dex */
public class kx6 implements Interceptor {
    public static final Charset a = Charset.forName("UTF-8");

    public String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            f2b.c("EncryptInterceptor", "encrypt | str=" + str + " key=" + str2);
            return tv.b(str2, str).replaceAll("\\s*", "");
        } catch (Exception e) {
            f2b.h("EncryptInterceptor", "encrypt e=" + e.getMessage(), e);
            return str;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RequestBody requestBodyBody = request.body();
        MediaType contentType = requestBodyBody.getContentType();
        boolean z = contentType != null && contentType.type().equalsIgnoreCase("multipart");
        f2b.c("EncryptInterceptor", "intercept body=" + requestBodyBody.getClass().getName() + " isMultipart=" + z + " url=" + request.url().getUrl() + " method=" + request.method());
        if (z) {
            return chain.proceed(request);
        }
        Charset charset = a;
        if (contentType != null) {
            try {
                charset = contentType.charset(charset);
            } catch (UnsupportedCharsetException unused) {
                f2b.c("EncryptInterceptor", "intercept | Couldn't decode the response body");
            }
        }
        l22 l22Var = new l22();
        requestBodyBody.writeTo(l22Var);
        String strX = l22Var.x(charset);
        String strE = tka.e();
        f2b.c("EncryptInterceptor", "intercept | data=" + strX + ", key = " + strE);
        if (TextUtils.isEmpty(strX)) {
            return chain.proceed(request);
        }
        if (TextUtils.isEmpty(strE)) {
            return new Response.Builder().code(BaseMessage.ERROR_PEER_AGENT_NOT_SUPPORTED).protocol(Protocol.HTTP_2).request(chain.request()).message("获取秘钥失败").body(ResponseBody.create(contentType, "获取秘钥失败")).build();
        }
        String strA = a(strX, strE);
        f2b.c("EncryptInterceptor", "intercept encryptData=" + strA);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.post(RequestBody.create(contentType, strA));
        return chain.proceed(builderNewBuilder.build());
    }
}
