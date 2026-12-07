package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzecb extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzedm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzecb(zzedm zzedmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzedmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzecb zzecbVar = new zzecb(this.zzb, continuation);
        zzecbVar.zza = obj;
        return zzecbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzecb) create((zzeim) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzb.zzs((zzeim) this.zza);
        return Unit.INSTANCE;
    }
}
