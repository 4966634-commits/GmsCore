package com.oplus.aiunit.vision;

import com.heytap.accessory.BaseMessage;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes10.dex */
public class brc implements Interceptor {
    public static final String a = "brc";
    public static boolean b = false;

    public static boolean a() {
        String str = a;
        f2b.o(str, "queryNetworkState() begin");
        boolean zC = wrc.c();
        f2b.o(str, "queryNetworkState(), hasInternet: " + zC);
        return zC;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String str = a;
        f2b.c(str, "url is " + request.url());
        if (!b) {
            if (!a()) {
                f2b.o(str, "network permission not grant, do nothing");
                return new Response.Builder().code(BaseMessage.ERROR_PEER_AGENT_NO_RESPONSE).request(chain.request()).protocol(Protocol.HTTP_2).message("").body(ResponseBody.create((MediaType) null, "")).build();
            }
            f2b.o(str, "network grant");
            b = true;
        }
        return chain.proceed(request);
    }
}
