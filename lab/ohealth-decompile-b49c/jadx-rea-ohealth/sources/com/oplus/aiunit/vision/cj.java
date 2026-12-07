package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class cj extends m9 {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Host", "ignore intercept!");
            return chain.proceed(request);
        }
        lj.c().f("" + request.url().scheme() + request.url().host());
        String strA = lj.c().a();
        if (TextUtils.isEmpty(strA)) {
            vb.b("AcIntercept.Host", "ignore intercept: global domain empty!");
            return chain.proceed(request);
        }
        vb.b("AcIntercept.Host", "change host to : " + strA);
        Request.Builder builderNewBuilder = request.newBuilder();
        HttpUrl httpUrlUrl = request.url();
        HttpUrl httpUrl = HttpUrl.parse(strA);
        return chain.proceed(builderNewBuilder.url(httpUrlUrl.newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build()).build());
    }
}
