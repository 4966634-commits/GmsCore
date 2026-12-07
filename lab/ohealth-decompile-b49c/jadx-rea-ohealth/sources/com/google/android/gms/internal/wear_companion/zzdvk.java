package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdvk extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzdvn zze;
    int zzf;
    zzrv zzg;
    zzdzu zzh;
    zzrq zzi;
    zzrq zzj;
    zzrv zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvk(zzdvn zzdvnVar, Continuation continuation) {
        super(continuation);
        this.zze = zzdvnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzq(null, null, null, this);
    }
}
