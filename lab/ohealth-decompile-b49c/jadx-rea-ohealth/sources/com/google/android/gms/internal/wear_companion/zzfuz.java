package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzfuz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfva zzb;
    final /* synthetic */ CoroutineExceptionHandler zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfuz(zzfva zzfvaVar, CoroutineExceptionHandler coroutineExceptionHandler, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfvaVar;
        this.zzc = coroutineExceptionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfuz(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfuz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (kotlinx.coroutines.SupervisorKt.supervisorScope(r3, r5) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzfva zzfvaVar = this.zzb;
        SendChannel sendChannel = zzfvaVar.zzd;
        zzfvs zzfvsVar = zzfvaVar.zzh;
        if (zzfvsVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btNode");
            zzfvsVar = null;
        }
        zzfvb zzfvbVar = new zzfvb(zzfvsVar);
        this.zza = 1;
        if (sendChannel.send(zzfvbVar, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzfva zzfvaVar2 = this.zzb;
        zzfvaVar2.zzc.zza();
        zzfuy zzfuyVar = new zzfuy(zzfvaVar2, this.zzc, null);
        this.zza = 2;
    }
}
