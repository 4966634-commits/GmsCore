package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzehz extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzeid zze;
    int zzf;
    zztt zzg;
    String zzh;
    String zzi;
    Boolean zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzehz(zzeid zzeidVar, Continuation continuation) {
        super(continuation);
        this.zze = zzeidVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzi(null, null, this);
    }
}
