package com.heytap.health.cervical_vertebra.sync;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cervical_vertebra.sync.CervicalSpineSyncUtil$syncData$1", f = "CervicalSpineSyncUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CervicalSpineSyncUtil$syncData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public CervicalSpineSyncUtil$syncData$1(Continuation<? super CervicalSpineSyncUtil$syncData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CervicalSpineSyncUtil$syncData$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long jR = hnh.m("SP_NAME_CERVICAL_SPINE").r("SP_KEY_CERVICAL_SPINE_LAST_SYNC_TIME_" + hnh.l().t("user_ssoid"), 0L);
        f2b.c("CervicalSpineSyncUtil", "syncData lastDataTime:" + jR);
        CervicalSpineSyncUtil.a.d(Math.max(jR - 3600000, 1640966400000L));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CervicalSpineSyncUtil$syncData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
