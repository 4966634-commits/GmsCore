package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdvj extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    boolean zzf;
    /* synthetic */ Object zzg;
    final /* synthetic */ zzdvn zzh;
    int zzi;
    zzabv zzj;
    zzduh zzk;
    zzabs zzl;
    zzabs zzm;
    zzabv zzn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvj(zzdvn zzdvnVar, Continuation continuation) {
        super(continuation);
        this.zzh = zzdvnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzg = obj;
        this.zzi |= Integer.MIN_VALUE;
        return this.zzh.zzr(null, null, false, null, null, this);
    }
}
