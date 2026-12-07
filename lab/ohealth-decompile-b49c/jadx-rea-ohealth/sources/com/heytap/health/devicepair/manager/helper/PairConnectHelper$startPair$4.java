package com.heytap.health.devicepair.manager.helper;

import com.heytap.health.devicepair.manager.helper.PairConnectHelper;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$b;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.devicepair.manager.helper.PairConnectHelper$startPair$4", f = "PairConnectHelper.kt", i = {0, 0, 0, 0}, l = {95}, m = "invokeSuspend", n = {"$this$catch", "it", "sb", "node"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class PairConnectHelper$startPair$4 extends SuspendLambda implements Function3<FlowCollector<? super PairConnectHelper.b>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PairConnectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairConnectHelper$startPair$4(PairConnectHelper pairConnectHelper, Continuation<? super PairConnectHelper$startPair$4> continuation) {
        super(3, continuation);
        this.this$0 = pairConnectHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Node node;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Throwable th = (Throwable) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder("catch mac:" + d7b.a(this.this$0.pairContext.getPairParams().getId()) + ",msg:" + th.getMessage());
            if (th instanceof PairConnectHelper.ConnectIllegalStateException) {
                PairConnectHelper.ConnectIllegalStateException connectIllegalStateException = (PairConnectHelper.ConnectIllegalStateException) th;
                sb.append(" retryCount:" + connectIllegalStateException.getRetryCount());
                node = connectIllegalStateException.getNode();
            } else {
                node = new Node(this.this$0.pairContext.getPairParams().getId());
            }
            gp4.b(this.this$0.TAG, sb.toString());
            PairConnectHelper.b bVar = new PairConnectHelper.b(node, false);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(th);
            this.L$2 = SpillingKt.nullOutSpilledVariable(sb);
            this.L$3 = SpillingKt.nullOutSpilledVariable(node);
            this.label = 1;
            if (flowCollector.emit(bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super PairConnectHelper.b> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        PairConnectHelper$startPair$4 pairConnectHelper$startPair$4 = new PairConnectHelper$startPair$4(this.this$0, continuation);
        pairConnectHelper$startPair$4.L$0 = flowCollector;
        pairConnectHelper$startPair$4.L$1 = th;
        return pairConnectHelper$startPair$4.invokeSuspend(Unit.INSTANCE);
    }
}
