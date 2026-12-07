package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzday extends ContinuationImpl {
    Object zza;
    Object zzb;
    long zzc;
    long zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzdbb zzf;
    int zzg;
    zzapd zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzday(zzdbb zzdbbVar, Continuation continuation) {
        super(continuation);
        this.zzf = zzdbbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return this.zzf.zzT(null, 0L, 0L, this);
    }
}
