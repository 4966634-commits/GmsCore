package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhcs extends ContinuationImpl {
    int zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzhcx zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhcs(zzhcx zzhcxVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzhcxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzp(this);
    }
}
