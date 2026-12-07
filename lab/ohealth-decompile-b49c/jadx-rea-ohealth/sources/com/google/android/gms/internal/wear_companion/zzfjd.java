package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.oplus.aiunit.vision.l22;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes3.dex */
final class zzfjd implements Interceptor {
    final /* synthetic */ zzfjf zza;

    public /* synthetic */ zzfjd(zzfjf zzfjfVar, zzfiz zzfizVar) {
        this.zza = zzfjfVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (request.body() == null || request.header("Content-Encoding") != null || request.header("x-application-category") == null) {
            OdsaLog.d("urlencoding skip gzip");
            return chain.proceed(request);
        }
        Request.Builder builderHeader = request.newBuilder().header("Content-Encoding", "gzip");
        String strMethod = request.method();
        zzfjc zzfjcVar = new zzfjc(this, request.body());
        l22 l22Var = new l22();
        zzfjcVar.writeTo(l22Var);
        return chain.proceed(builderHeader.method(strMethod, new zzfjb(this, zzfjcVar, l22Var)).build());
    }
}
