package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes10.dex */
public class n3h implements Interceptor {
    public int a = 0;

    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        int i;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        f2b.c("Retry", "num:" + this.a);
        while (!responseProceed.isSuccessful() && (i = this.a) < 2) {
            this.a = i + 1;
            responseProceed = chain.proceed(request);
        }
        return responseProceed;
    }
}
