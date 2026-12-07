package com.google.android.gms.internal.wear_companion;

import okhttp3.Call;

/* loaded from: classes3.dex */
final class zzjyk extends zzjyn {
    private final zzjxt zza;

    public zzjyk(zzkab zzkabVar, Call.Factory factory, zzjyc zzjycVar, zzjxt zzjxtVar) {
        super(zzkabVar, factory, zzjycVar);
        this.zza = zzjxtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyn
    public final Object zza(zzjxr zzjxrVar, Object[] objArr) {
        return this.zza.zzb(zzjxrVar);
    }
}
