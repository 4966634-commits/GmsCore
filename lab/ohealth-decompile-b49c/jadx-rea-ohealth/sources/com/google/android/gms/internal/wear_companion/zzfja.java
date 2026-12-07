package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.io.IOException;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes3.dex */
final class zzfja implements Interceptor {
    final /* synthetic */ zzfjf zza;

    public /* synthetic */ zzfja(zzfjf zzfjfVar, zzfiz zzfizVar) {
        this.zza = zzfjfVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        List<String> listZzw = zzfit.zzw();
        if (listZzw != null && !listZzw.isEmpty()) {
            for (String str : listZzw) {
                builderNewBuilder.addHeader("Cookie", str);
                OdsaLog.d("Adding Header: ".concat(String.valueOf(str)));
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
