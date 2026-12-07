package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzdfe extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdft zzb;
    int zzc;
    Ref.ObjectRef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfe(zzdft zzdftVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdftVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzf(null, this);
    }
}
