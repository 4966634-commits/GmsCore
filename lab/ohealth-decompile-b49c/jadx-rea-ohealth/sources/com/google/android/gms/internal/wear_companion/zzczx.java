package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzczx extends ContinuationImpl {
    long zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzczz zzd;
    int zze;
    String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczx(zzczz zzczzVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzczzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzf(null, 0L, 0, this);
    }
}
