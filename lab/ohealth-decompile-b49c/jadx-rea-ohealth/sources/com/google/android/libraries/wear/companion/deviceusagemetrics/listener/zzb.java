package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import androidx.concurrent.futures.ListenableFutureKt;
import androidx.work.Operation;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.oplus.aiunit.vision.dwa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(zzf zzfVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzb(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzf zzfVar = this.zzb;
            StreamDisposable streamDisposable = zzfVar.zzh;
            if (streamDisposable != null) {
                streamDisposable.dispose();
            }
            dwa<Operation.State.SUCCESS> result = zzfVar.zzb.cancelUniqueWork("DeviceMetricsWorker").getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            this.zza = 1;
            if (ListenableFutureKt.await(result, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
