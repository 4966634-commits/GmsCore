package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfoc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfod zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfoc(zzfod zzfodVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfodVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfoc(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfoc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzfoc zzfocVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzfocVar = this;
        } else {
            zzbib zzbibVar = this.zzb.zza;
            String strZza = zzfs.zzi.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            zzfocVar = this;
            obj = zzbibVar.zzc(strZza, false, zzfocVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzfocVar.zzb.zzj.zzb((Set) obj);
        return Unit.INSTANCE;
    }
}
