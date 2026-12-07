package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcck extends ContinuationImpl {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    long zzf;
    /* synthetic */ Object zzg;
    final /* synthetic */ zzccl zzh;
    int zzi;
    String zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcck(zzccl zzcclVar, Continuation continuation) {
        super(continuation);
        this.zzh = zzcclVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzg = obj;
        this.zzi |= Integer.MIN_VALUE;
        return this.zzh.zzd(null, null, null, this);
    }
}
