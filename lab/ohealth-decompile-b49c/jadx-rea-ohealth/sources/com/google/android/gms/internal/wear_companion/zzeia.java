package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzeia extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzeid zzc;
    int zzd;
    zzvr zze;
    String zzf;
    String zzg;
    String zzh;
    String zzi;
    zzjiq zzj;
    zzedv zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeia(zzeid zzeidVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzeidVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzg(null, null, this);
    }
}
