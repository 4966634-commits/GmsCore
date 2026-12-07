package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhtq extends ContinuationImpl {
    int zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzhtr zzd;
    int zze;
    String zzf;
    zzaja zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhtq(zzhtr zzhtrVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzhtrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zza(null, null, this);
    }
}
