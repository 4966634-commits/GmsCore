package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzhzn extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zziaq zzb;
    int zzc;
    Ref.ObjectRef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzn(zziaq zziaqVar, Continuation continuation) {
        super(continuation);
        this.zzb = zziaqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzL(null, null, this);
    }
}
