package com.heytap.health.insight.device;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g8a;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.device.InsightDeviceApi$commonSendDeviceFun$1", f = "InsightDeviceApi.kt", i = {0, 0}, l = {417}, m = "invokeSuspend", n = {"$this$launch", IDeviceEvent.FLAG_MAC}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InsightDeviceApi$commonSendDeviceFun$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CoroutineScope, MessageEvent> $buildMessageEvent;
    final /* synthetic */ Function1<Integer, Unit> $onObtainResult;
    final /* synthetic */ Function0<Unit> $onSendCommonNotify;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InsightDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InsightDeviceApi$commonSendDeviceFun$1(InsightDeviceApi insightDeviceApi, Function1<? super CoroutineScope, ? extends MessageEvent> function1, Function1<? super Integer, Unit> function12, Function0<Unit> function0, Continuation<? super InsightDeviceApi$commonSendDeviceFun$1> continuation) {
        super(2, continuation);
        this.this$0 = insightDeviceApi;
        this.$buildMessageEvent = function1;
        this.$onObtainResult = function12;
        this.$onSendCommonNotify = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InsightDeviceApi$commonSendDeviceFun$1 insightDeviceApi$commonSendDeviceFun$1 = new InsightDeviceApi$commonSendDeviceFun$1(this.this$0, this.$buildMessageEvent, this.$onObtainResult, this.$onSendCommonNotify, continuation);
        insightDeviceApi$commonSendDeviceFun$1.L$0 = obj;
        return insightDeviceApi$commonSendDeviceFun$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InvalidProtocolBufferException, DMCallException {
        Object objB;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ip4 ip4Var = lo4.managerApi;
            String currActiveMac = ip4Var.getCurrActiveMac();
            if (!this.this$0.y() || !this.this$0.w().a()) {
                if (g8a.a(ip4Var.getCurrActiveMac()).n4()) {
                    f2b.o("InsightDeviceApi", "unsupport device, send common notify");
                    this.$onSendCommonNotify.invoke();
                }
                return Unit.INSTANCE;
            }
            nn4 nn4Var = lo4.devicePrimary.callApi;
            MessageEvent messageEventInvoke = this.$buildMessageEvent.invoke(coroutineScope);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(currActiveMac);
            this.label = 1;
            objB = nn4.b(nn4Var, currActiveMac, messageEventInvoke, null, 0L, 0, this, 28, null);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        MessageEvent messageEvent = (MessageEvent) objB;
        if (messageEvent == null) {
            f2b.o("InsightDeviceApi", "sendNotify result is null");
            this.$onObtainResult.invoke(Boxing.boxInt(-1));
            return Unit.INSTANCE;
        }
        this.$onObtainResult.invoke(Boxing.boxInt(WorkoutProto$ErrorCode.parseFrom(messageEvent.getData()).getCode()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightDeviceApi$commonSendDeviceFun$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
