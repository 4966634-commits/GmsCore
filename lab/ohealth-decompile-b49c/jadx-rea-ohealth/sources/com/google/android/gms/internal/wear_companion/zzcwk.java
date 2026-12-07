package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzcwk extends ContinuationImpl {
    boolean zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzcwm zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcwk(zzcwm zzcwmVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzcwmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzx(null, false, this);
    }
}
