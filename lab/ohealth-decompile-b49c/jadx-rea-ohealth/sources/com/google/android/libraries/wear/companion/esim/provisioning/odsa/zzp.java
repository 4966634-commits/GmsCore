package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzp extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzq zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzp(zzq zzqVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzb(this);
    }
}
