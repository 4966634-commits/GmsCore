package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzhns extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhnz zzb;
    int zzc;
    Ref.BooleanRef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhns(zzhnz zzhnzVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzhnzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzt(this);
    }
}
