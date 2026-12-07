package com.google.android.gms.internal.wear_companion;

import okhttp3.Call;

/* loaded from: classes3.dex */
abstract class zzjyn extends zzkag {
    private final zzkab zza;
    private final Call.Factory zzb;
    private final zzjyc zzc;

    public zzjyn(zzkab zzkabVar, Call.Factory factory, zzjyc zzjycVar) {
        this.zza = zzkabVar;
        this.zzb = factory;
        this.zzc = zzjycVar;
    }

    public abstract Object zza(zzjxr zzjxrVar, Object[] objArr);

    @Override // com.google.android.gms.internal.wear_companion.zzkag
    public final Object zzb(Object[] objArr) {
        return zza(new zzjza(this.zza, objArr, this.zzb, this.zzc), objArr);
    }
}
