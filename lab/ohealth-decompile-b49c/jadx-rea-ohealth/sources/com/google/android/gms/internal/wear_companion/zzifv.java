package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zzifv extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zziic zzc;
    int zzd;
    ComponentName zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzifv(zziic zziicVar, Continuation continuation) {
        super(continuation);
        this.zzc = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzaE(null, this);
    }
}
