package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.Headers;

/* loaded from: classes3.dex */
final class zzjzk extends zzjzu {
    private final Method zza;
    private final int zzb;

    public zzjzk(Method method, int i) {
        this.zza = method;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        Headers headers = (Headers) obj;
        if (headers == null) {
            throw zzkam.zzc(this.zza, this.zzb, "Headers parameter must not be null.", new Object[0]);
        }
        zzjzzVar.zzc(headers);
    }
}
