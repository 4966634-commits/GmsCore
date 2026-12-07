package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* loaded from: classes3.dex */
final class zzdwc extends SuspendLambda implements Function3 {
    final /* synthetic */ zzdwk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdwc(zzdwk zzdwkVar, Continuation continuation) {
        super(3, continuation);
        this.zza = zzdwkVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return new zzdwc(this.zza, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zza.zzv();
        return Unit.INSTANCE;
    }
}
