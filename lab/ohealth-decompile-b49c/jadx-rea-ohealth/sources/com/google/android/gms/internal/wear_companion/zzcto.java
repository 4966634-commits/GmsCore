package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzcto extends ContinuationImpl {
    long zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzctp zzc;
    int zzd;
    Ref.LongRef zze;
    Ref.LongRef zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcto(zzctp zzctpVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzctpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.emit(null, this);
    }
}
