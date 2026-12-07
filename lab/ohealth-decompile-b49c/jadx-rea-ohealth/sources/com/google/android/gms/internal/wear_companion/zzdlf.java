package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdlf extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzdlt zzd;
    int zze;
    zzdly zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdlf(zzdlt zzdltVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzdltVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzk(null, null, null, null, this);
    }
}
