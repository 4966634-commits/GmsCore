package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhkw extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhkx zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhkw(zzhkx zzhkxVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzhkxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzhkx.zzb(this.zzb, null, null, this);
    }
}
