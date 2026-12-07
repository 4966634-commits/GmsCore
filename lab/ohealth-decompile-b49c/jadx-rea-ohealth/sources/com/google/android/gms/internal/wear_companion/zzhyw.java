package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzhyw extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    Object zzg;
    Object zzh;
    /* synthetic */ Object zzi;
    final /* synthetic */ zzhzg zzj;
    int zzk;
    zzif zzl;
    String zzm;
    String zzn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhyw(zzhzg zzhzgVar, Continuation continuation) {
        super(continuation);
        this.zzj = zzhzgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzi = obj;
        this.zzk |= Integer.MIN_VALUE;
        return this.zzj.zzp(null, this);
    }
}
