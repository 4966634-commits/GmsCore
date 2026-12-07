package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhvq extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhwf zzb;
    int zzc;
    zzhtz zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhvq(zzhwf zzhwfVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzhwfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzE(this);
    }
}
