package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.accessory.BaseMessage;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes10.dex */
public class a3b implements Interceptor {
    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        if (au9.b().c() || zoh.INSTANCE.b(jf8.a())) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        f2b.c("LoginCheckIntercetor", "intercept url=" + String.valueOf(request.url().url()));
        return new Response.Builder().code(BaseMessage.ERROR_LOCAL_PEER_AGENT_NOT_SUPPORTED).request(chain.request()).message("NO_ACCESS_TO_NETWORK_ERROR no login").protocol(Protocol.HTTP_2).body(ResponseBody.create(request.body().getContentType(), "")).build();
    }
}
