package com.oplus.aiunit.vision;

import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class w9 extends m9 {
    public final HttpUrl a(HttpUrl httpUrl, String str) {
        HttpUrl httpUrl2 = HttpUrl.parse(str);
        return httpUrl.newBuilder().scheme(httpUrl2.scheme()).host(httpUrl2.host()).port(httpUrl2.port()).build();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept._AcDynamicHostInterceptor", "ignore intercept!");
            return chain.proceed(request);
        }
        String strHeader = request.header("X-Dynamic-Host");
        if (strHeader == null || strHeader.isEmpty()) {
            vb.b("AcIntercept._AcDynamicHostInterceptor", "no dynamic host, ignore intercept!");
            return chain.proceed(request);
        }
        try {
            vb.b("AcIntercept._AcDynamicHostInterceptor", "replace " + request.url() + " to new host: " + strHeader);
            return chain.proceed(request.newBuilder().removeHeader("X-Dynamic-Host").url(a(request.url(), strHeader)).build());
        } catch (Throwable th) {
            vb.a("AcIntercept._AcDynamicHostInterceptor", "intercept exception " + th.getMessage());
            return chain.proceed(request);
        }
    }
}
