package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.accessory.BaseMessage;
import com.heytap.health.base.oplus.RegionUtils;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes10.dex */
public class q8h implements Interceptor {
    public static final String[] a = {"v1/c2s/survey/privacy"};

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String strValueOf = String.valueOf(request.url().url());
        RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
        f2b.c("RuBlackListInterceptor", "intercept url=" + strValueOf + ", region=" + accountRegionB);
        if (accountRegionB != RegionUtils.AccountRegion.RU) {
            return chain.proceed(request);
        }
        for (String str : a) {
            f2b.c("RuBlackListInterceptor", "intercept bingo url=" + strValueOf);
            if (strValueOf.contains(str)) {
                return new Response.Builder().code(BaseMessage.ERROR_LOCAL_PEER_AGENT_NOT_SUPPORTED).request(chain.request()).message("RuBlackListInterceptor black url").protocol(Protocol.HTTP_2).body(ResponseBody.create(request.body().getContentType(), "")).build();
            }
        }
        return chain.proceed(request);
    }
}
