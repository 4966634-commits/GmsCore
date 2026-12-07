package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import okhttp3.Call;

/* loaded from: classes3.dex */
final class zzjyl extends zzjyn {
    private final zzjxt zza;

    public zzjyl(zzkab zzkabVar, Call.Factory factory, zzjyc zzjycVar, zzjxt zzjxtVar, boolean z) {
        super(zzkabVar, factory, zzjycVar);
        this.zza = zzjxtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyn
    public final Object zza(zzjxr zzjxrVar, Object[] objArr) {
        zzjxr zzjxrVar2 = (zzjxr) this.zza.zzb(zzjxrVar);
        Continuation continuation = (Continuation) objArr[objArr.length - 1];
        try {
            return zzjyv.zza(zzjxrVar2, continuation);
        } catch (Exception e) {
            return zzjyv.zzc(e, continuation);
        }
    }
}
