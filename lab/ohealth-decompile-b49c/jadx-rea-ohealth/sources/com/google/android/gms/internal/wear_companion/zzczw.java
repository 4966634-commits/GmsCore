package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzczw extends ContinuationImpl {
    int zza;
    long zzb;
    long zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzczz zze;
    int zzf;
    String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczw(zzczz zzczzVar, Continuation continuation) {
        super(continuation);
        this.zze = zzczzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzg(null, 0L, 0, this);
    }
}
