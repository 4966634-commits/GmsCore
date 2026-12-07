package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzebt extends ContinuationImpl {
    int zza;
    int zzb;
    Object zzc;
    Object zzd;
    Object zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzebu zzg;
    int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebt(zzebu zzebuVar, Continuation continuation) {
        super(continuation);
        this.zzg = zzebuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzf = obj;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zza(null, false, this);
    }
}
