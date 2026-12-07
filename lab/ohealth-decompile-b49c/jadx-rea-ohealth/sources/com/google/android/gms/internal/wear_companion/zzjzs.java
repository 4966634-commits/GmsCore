package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class zzjzs extends zzjzu {
    private final Method zza;
    private final int zzb;

    public zzjzs(Method method, int i) {
        this.zza = method;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) {
        if (obj == null) {
            throw zzkam.zzc(this.zza, this.zzb, "@Url parameter is null.", new Object[0]);
        }
        zzjzzVar.zza(obj);
    }
}
