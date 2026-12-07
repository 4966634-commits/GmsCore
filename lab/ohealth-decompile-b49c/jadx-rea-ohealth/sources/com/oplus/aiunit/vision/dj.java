package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.nio.charset.StandardCharsets;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class dj extends m9 {
    public Context a;

    public dj(Context context) {
        this.a = context;
    }

    public final String a(RequestBody requestBody) {
        vb.b("AcIntercept.Encrypt", "generateEncryptV1Body begin!!!!");
        byte[] bArr = a9.b;
        byte[] bArr2 = a9.c;
        try {
            l22 l22Var = new l22();
            requestBody.writeTo(l22Var);
            String strX = l22Var.x(StandardCharsets.UTF_8);
            l22Var.close();
            vb.b("AcIntercept.Encrypt", "read body content is:" + strX);
            byte[] bArrC = vj.c(gj.b(this.a));
            String str = Base64.encodeToString(gj.a("RSA/NONE/OAEPPadding", bArr, bArrC), 2) + "." + Base64.encodeToString(gj.a("RSA/NONE/OAEPPadding", bArr2, bArrC), 2) + "." + a9.b("AES/CTR/NoPadding", strX, bArr, bArr2);
            vb.b("AcIntercept.Encrypt", "body is:" + strX + ",Encrypt result is:" + str);
            return str;
        } catch (Exception e) {
            vb.b("AcIntercept.Encrypt", "generateEncryptV1Body error：" + e.getMessage());
            return "";
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Encrypt", "ignore intercept!");
            return chain.proceed(request);
        }
        if (((AcNeedEncrypt) xa.a(request, AcNeedEncrypt.class)) == null) {
            vb.b("AcIntercept.Encrypt", "ignore intercept! AcNeedEncrypt null");
            return chain.proceed(request);
        }
        Annotation annotation = xa.a(request, ab8.class) != null ? (Annotation) xa.a(request, ab8.class) : (Annotation) xa.a(request, x1e.class);
        if (annotation == null) {
            vb.b("AcIntercept.Encrypt", "ignore intercept! httpMethodAnno null");
            return chain.proceed(request);
        }
        if (isDebugSkipInterceptor(request)) {
            vb.b("AcIntercept.Encrypt", "ignore intercept! debug skip");
            return chain.proceed(request);
        }
        if (annotation instanceof ab8) {
            vb.b("AcIntercept.Encrypt", "ignore intercept! Get Method Request");
            return chain.proceed(request.newBuilder().get().build());
        }
        vb.b("AcIntercept.Encrypt", "Post Method Request prepare to encrypt body:" + request.body());
        if (!(annotation instanceof x1e) || request.body() == null) {
            return chain.proceed(request);
        }
        vb.b("AcIntercept.Encrypt", "begin encrypt........");
        return chain.proceed(request.newBuilder().post(RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), a(request.body()))).build());
    }
}
