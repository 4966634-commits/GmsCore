package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import okhttp3.Call;

/* loaded from: classes3.dex */
final class zzjym extends zzjyn {
    private final zzjxt zza;

    public zzjym(zzkab zzkabVar, Call.Factory factory, zzjyc zzjycVar, zzjxt zzjxtVar) {
        super(zzkabVar, factory, zzjycVar);
        this.zza = zzjxtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyn
    public final Object zza(zzjxr zzjxrVar, Object[] objArr) {
        zzjxr zzjxrVar2 = (zzjxr) this.zza.zzb(zzjxrVar);
        Continuation continuation = (Continuation) objArr[objArr.length - 1];
        try {
            return zzjyv.zzb(zzjxrVar2, continuation);
        } catch (Exception e) {
            return zzjyv.zzc(e, continuation);
        }
    }
}
