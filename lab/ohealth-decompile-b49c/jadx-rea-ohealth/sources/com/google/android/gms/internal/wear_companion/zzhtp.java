package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhtp extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhtr zzb;
    int zzc;
    zzaja zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhtp(zzhtr zzhtrVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzhtrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzc(null, null, this);
    }
}
