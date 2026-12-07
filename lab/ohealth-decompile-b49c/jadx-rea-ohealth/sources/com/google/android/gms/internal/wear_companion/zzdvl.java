package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdvl extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzdvn zzd;
    int zze;
    zzdzu zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvl(zzdvn zzdvnVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzdvnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzo(null, false, null, null, null, this);
    }
}
