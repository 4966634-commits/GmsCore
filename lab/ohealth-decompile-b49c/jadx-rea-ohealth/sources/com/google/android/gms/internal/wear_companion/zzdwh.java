package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
public final class zzdwh extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;
    final /* synthetic */ zzdwi zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdwh(zzdwi zzdwiVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzdwiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return this.zzc.emit(null, this);
    }
}
