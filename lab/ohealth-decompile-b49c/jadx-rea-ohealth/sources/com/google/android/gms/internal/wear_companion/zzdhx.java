package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdhx extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdic zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhx(zzdic zzdicVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzQ(null, false, this);
    }
}
