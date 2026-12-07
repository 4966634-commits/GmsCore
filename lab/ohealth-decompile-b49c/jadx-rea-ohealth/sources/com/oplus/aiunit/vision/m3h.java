package com.oplus.aiunit.vision;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes7.dex */
public class m3h implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws InterruptedException, IOException, NumberFormatException {
        int i;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        int i2 = 0;
        while (responseProceed.code() == 204 && i2 < 3) {
            i2++;
            String strHeader = responseProceed.header("Retry-After");
            if (strHeader == null || strHeader.isEmpty()) {
                i = 2;
            } else {
                try {
                    i = Integer.parseInt(strHeader);
                } catch (RuntimeException unused) {
                }
            }
            if (i > 0) {
                try {
                    Thread.sleep(TimeUnit.SECONDS.toMillis(i));
                } catch (InterruptedException unused2) {
                }
            }
            responseProceed = chain.proceed(request);
        }
        return responseProceed;
    }
}
