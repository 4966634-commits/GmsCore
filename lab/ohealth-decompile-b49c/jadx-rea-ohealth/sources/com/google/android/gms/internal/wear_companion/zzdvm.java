package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdvm extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdvn zzb;
    int zzc;
    zzdzu zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvm(zzdvn zzdvnVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdvnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzn(null, null, this);
    }
}
