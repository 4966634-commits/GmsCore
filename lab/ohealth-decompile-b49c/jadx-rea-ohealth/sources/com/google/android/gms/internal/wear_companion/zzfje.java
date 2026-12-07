package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: classes3.dex */
final class zzfje implements Interceptor {
    final /* synthetic */ zzfjf zza;

    public /* synthetic */ zzfje(zzfjf zzfjfVar, zzfiz zzfizVar) {
        this.zza = zzfjfVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Response responseProceed = chain.proceed(chain.request());
        if (!responseProceed.headers("Set-Cookie").isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(responseProceed.headers("Set-Cookie"));
            zzfit.zzv(arrayList);
        }
        return responseProceed;
    }
}
