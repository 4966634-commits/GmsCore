package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzgbr extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    boolean zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzgch zzf;
    int zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbr(zzgch zzgchVar, Continuation continuation) {
        super(continuation);
        this.zzf = zzgchVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        return this.zzf.zzu(null, false, this);
    }
}
