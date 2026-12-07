package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzgzj extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbyb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzj(zzbyb zzbybVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbybVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgzj zzgzjVar = new zzgzj(this.zzb, continuation);
        zzgzjVar.zza = obj;
        return zzgzjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgzj) create((zzchx) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzchz zzchzVarZza = zzchz.zza.zza((zzchv) ((zzchx) this.zza).zzas());
        zzchzVarZza.zzd(zzchzVarZza.zzb(), this.zzb.zza());
        return zzchzVarZza.zza();
    }
}
