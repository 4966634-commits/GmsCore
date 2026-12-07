package com.heytap.health.devicepair.manager.helper;

import com.heytap.health.devicepair.manager.helper.PairConnectHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.devicepair.manager.helper.PairConnectHelper$startPair$2", f = "PairConnectHelper.kt", i = {0, 1}, l = {62, 62}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class PairConnectHelper$startPair$2 extends SuspendLambda implements Function2<FlowCollector<? super PairConnectHelper.b>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PairConnectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairConnectHelper$startPair$2(PairConnectHelper pairConnectHelper, String str, Continuation<? super PairConnectHelper$startPair$2> continuation) {
        super(2, continuation);
        this.this$0 = pairConnectHelper;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PairConnectHelper$startPair$2 pairConnectHelper$startPair$2 = new PairConnectHelper$startPair$2(this.this$0, this.$reason, continuation);
        pairConnectHelper$startPair$2.L$0 = obj;
        return pairConnectHelper$startPair$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (r2.emit(r7, r6) == r1) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PairConnectHelper pairConnectHelper = this.this$0;
            String str = this.$reason;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = flowCollector2;
            this.label = 1;
            obj = pairConnectHelper.h(str, this);
            if (obj != coroutine_suspended) {
                flowCollector = flowCollector2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        flowCollector = (FlowCollector) this.L$1;
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
        this.L$1 = null;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super PairConnectHelper.b> flowCollector, Continuation<? super Unit> continuation) {
        return ((PairConnectHelper$startPair$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
