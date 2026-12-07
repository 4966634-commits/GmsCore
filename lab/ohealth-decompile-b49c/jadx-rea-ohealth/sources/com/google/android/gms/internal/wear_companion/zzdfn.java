package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzdfn extends ContinuationImpl {
    boolean zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdft zzc;
    int zzd;
    String zze;
    zzph zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfn(zzdft zzdftVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzdftVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzJ(null, null, false, this);
    }
}
