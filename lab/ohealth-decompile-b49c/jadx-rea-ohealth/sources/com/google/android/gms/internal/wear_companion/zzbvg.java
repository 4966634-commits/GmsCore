package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzbvg extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbvt zzb;
    int zzc;
    String zzd;
    zzbvt zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvg(zzbvt zzbvtVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzbvtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzd(null, this);
    }
}
