package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziii extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zziit zzb;
    int zzc;
    String zzd;
    Integer zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziii(zziit zziitVar, Continuation continuation) {
        super(continuation);
        this.zzb = zziitVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzc(null, null, null, this);
    }
}
