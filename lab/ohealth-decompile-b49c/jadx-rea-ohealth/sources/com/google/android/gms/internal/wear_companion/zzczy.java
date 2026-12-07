package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzczy extends ContinuationImpl {
    Object zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzczz zzd;
    int zze;
    String zzf;
    zzapd zzg;
    zzapa zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczy(zzczz zzczzVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzczzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zza(null, null, null, this);
    }
}
