package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzior extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zziot zzc;
    int zzd;
    String zze;
    zzt zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzior(zziot zziotVar, Continuation continuation) {
        super(continuation);
        this.zzc = zziotVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzc(null, null, null, this);
    }
}
