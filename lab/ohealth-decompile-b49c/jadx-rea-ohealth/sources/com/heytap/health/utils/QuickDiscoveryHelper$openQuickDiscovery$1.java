package com.heytap.health.utils;

import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.u13;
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
@DebugMetadata(c = "com.heytap.health.utils.QuickDiscoveryHelper$openQuickDiscovery$1", f = "QuickDiscoveryHelper.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class QuickDiscoveryHelper$openQuickDiscovery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public QuickDiscoveryHelper$openQuickDiscovery$1(Continuation<? super QuickDiscoveryHelper$openQuickDiscovery$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuickDiscoveryHelper$openQuickDiscovery$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QuickDiscoveryHelper quickDiscoveryHelper = QuickDiscoveryHelper.j;
            this.label = 1;
            obj = quickDiscoveryHelper.g(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((u13) obj) != null) {
            gp4.d("QuickDiscoveryHelper", "openQuickDiscovery");
            QuickDiscoveryHelper.handler.removeMessages(1);
            QuickDiscoveryHelper.handler.removeMessages(2);
            QuickDiscoveryHelper.handler.sendEmptyMessageDelayed(2, 1000L);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuickDiscoveryHelper$openQuickDiscovery$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
