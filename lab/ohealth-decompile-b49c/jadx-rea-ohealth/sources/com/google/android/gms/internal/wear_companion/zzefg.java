package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzefg extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzegc zzc;
    int zzd;
    zzvl zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzefg(zzegc zzegcVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzegcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzs(null, this);
    }
}
