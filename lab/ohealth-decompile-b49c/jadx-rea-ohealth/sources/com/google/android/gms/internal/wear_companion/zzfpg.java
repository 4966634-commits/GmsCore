package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzfpg extends ContinuationImpl {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzfph zzc;
    int zzd;
    String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfpg(zzfph zzfphVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzfphVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzi(null, this);
    }
}
