package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class tb extends m9 {
    public final MediaType a = MediaType.parse("application/json; charset=UTF-8");

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept._NetAvailable", "ignore intercept!");
            return chain.proceed(request);
        }
        vb.b("AcIntercept._NetAvailable", "net available!");
        return chain.proceed(request);
    }
}
