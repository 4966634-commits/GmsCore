package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdtj extends ContinuationImpl {
    int zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzdtp zzd;
    int zze;
    String zzf;
    com.google.android.clockwork.api.common.settings.zzi zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdtj(zzdtp zzdtpVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzdtpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzi(null, null, this);
    }
}
