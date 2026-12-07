package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdhl extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdic zzb;
    int zzc;
    zzdic zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhl(zzdic zzdicVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzdic.zzb(this.zzb, null, null, false, false, this);
    }
}
