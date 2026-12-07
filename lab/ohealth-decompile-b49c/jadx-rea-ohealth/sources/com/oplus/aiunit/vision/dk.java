package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcRequestTimeOut;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class dk extends m9 {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        AcRequestTimeOut acRequestTimeOut = (AcRequestTimeOut) xa.a(request, AcRequestTimeOut.class);
        if (acRequestTimeOut == null) {
            vb.b("AcIntercept.AcTimeout", "ignore intercept!");
            return chain.proceed(request);
        }
        int timeOut = acRequestTimeOut.readTimeOut();
        int iConnectTimeOut = acRequestTimeOut.connectTimeOut();
        int iWriteTimeOut = acRequestTimeOut.writeTimeOut();
        vb.b("AcIntercept.AcTimeout", "Set readTimeOut:" + timeOut + ", connectTimeOut:" + iConnectTimeOut + ", writeTimeOut:" + iWriteTimeOut);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return chain.withReadTimeout(timeOut, timeUnit).withConnectTimeout(iConnectTimeOut, timeUnit).withWriteTimeout(iWriteTimeOut, timeUnit).proceed(request);
    }
}
