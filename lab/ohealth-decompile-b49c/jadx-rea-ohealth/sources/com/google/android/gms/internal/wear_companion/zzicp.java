package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzicp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzicq zzb;
    final /* synthetic */ zzaqz zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzicp(zzicq zzicqVar, zzaqz zzaqzVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzicqVar;
        this.zzc = zzaqzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzicp(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzicp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzicq zzicqVar = this.zzb;
            zzaqz zzaqzVar = this.zzc;
            this.zza = 1;
            if (zzicqVar.zzs(zzaqzVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
