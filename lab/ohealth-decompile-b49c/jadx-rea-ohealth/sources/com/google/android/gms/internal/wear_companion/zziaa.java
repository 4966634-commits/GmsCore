package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes3.dex */
final class zziaa extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zziaq zzb;
    int zzc;
    String zzd;
    String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziaa(zziaq zziaqVar, Continuation continuation) {
        super(continuation);
        this.zzb = zziaqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzV(null, null, this);
    }
}
