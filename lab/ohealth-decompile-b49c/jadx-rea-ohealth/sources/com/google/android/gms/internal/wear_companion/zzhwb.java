package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhwb extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzhwf zzc;
    int zzd;
    zzhtw zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhwb(zzhwf zzhwfVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzhwfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzN(null, this);
    }
}
