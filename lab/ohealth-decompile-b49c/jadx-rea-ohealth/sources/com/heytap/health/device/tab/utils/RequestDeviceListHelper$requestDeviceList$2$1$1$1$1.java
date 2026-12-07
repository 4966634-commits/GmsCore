package com.heytap.health.device.tab.utils;

import com.heytap.health.device.tab.utils.RequestDeviceListHelper;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$1$1$1$1", f = "RequestDeviceListHelper.kt", i = {1}, l = {67, 68}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class RequestDeviceListHelper$requestDeviceList$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<RequestDeviceListHelper.AssembleQueryResultWrapper> $$this$channelFlow;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestDeviceListHelper$requestDeviceList$2$1$1$1$1(ProducerScope<? super RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope, Continuation<? super RequestDeviceListHelper$requestDeviceList$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$$this$channelFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RequestDeviceListHelper$requestDeviceList$2$1$1$1$1(this.$$this$channelFlow, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r1.send(r5, r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            gp4.d(RequestDeviceListHelper.TAG, "getDeviceListByCache");
            RequestDeviceListHelper requestDeviceListHelper = RequestDeviceListHelper.a;
            this.label = 1;
            obj = requestDeviceListHelper.c(this);
            if (obj != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        RequestDeviceListHelper.AssembleQueryResultWrapper assembleQueryResultWrapper = (RequestDeviceListHelper.AssembleQueryResultWrapper) obj;
        ProducerScope<RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope = this.$$this$channelFlow;
        this.L$0 = SpillingKt.nullOutSpilledVariable(assembleQueryResultWrapper);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RequestDeviceListHelper$requestDeviceList$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
