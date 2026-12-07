package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class p9 extends m9 {
    public Context a;

    public p9(Context context) {
        this.a = context;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Code222", "ignore intercept!");
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        if (responseProceed == null || 222 != responseProceed.code()) {
            StringBuilder sb = new StringBuilder();
            sb.append("not intercept!, response http code is: ");
            sb.append(responseProceed != null ? Integer.valueOf(responseProceed.code()) : AbstractJsonLexerKt.NULL);
            vb.b("AcIntercept.Code222", sb.toString());
            return responseProceed;
        }
        if (responseProceed.body() == null) {
            vb.b("AcIntercept.Code222", "Server Code 222 but body null return.");
            return responseProceed;
        }
        String strA = vj.a(Base64.decode(responseProceed.body().bytes(), 2));
        if (TextUtils.isEmpty(strA)) {
            vb.b("AcIntercept.Code222", "decode key failed then return");
            return responseProceed;
        }
        gj.c(this.a, strA);
        vb.b("AcIntercept.Code222", "Server Code 222 create newRequest proceed request.");
        return chain.proceed(request.newBuilder().build());
    }
}
