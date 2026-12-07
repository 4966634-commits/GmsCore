package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzhue extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzhul zzc;
    int zzd;
    Ref.ObjectRef zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhue(zzhul zzhulVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzhulVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzo(null, this);
    }
}
