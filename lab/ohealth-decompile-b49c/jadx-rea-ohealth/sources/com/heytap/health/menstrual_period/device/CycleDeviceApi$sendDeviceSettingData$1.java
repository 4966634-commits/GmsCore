package com.heytap.health.menstrual_period.device;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.menstrual_period.device.a;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleSetting;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.CycleDeviceApi$sendDeviceSettingData$1", f = "CycleDeviceApi.kt", i = {1}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE}, m = "invokeSuspend", n = {"setting"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi$sendDeviceSettingData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CycleDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleDeviceApi$sendDeviceSettingData$1(CycleDeviceApi cycleDeviceApi, Continuation<? super CycleDeviceApi$sendDeviceSettingData$1> continuation) {
        super(2, continuation);
        this.this$0 = cycleDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleDeviceApi$sendDeviceSettingData$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        if (r7 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InvalidProtocolBufferException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (fl4.INSTANCE.w()) {
                CycleNetRepository cycleNetRepositoryH = this.this$0.H();
                this.label = 1;
                if (cycleNetRepositoryH.k(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MessageEvent messageEvent = (MessageEvent) obj;
                if (messageEvent != null) {
                    WorkoutProto$ErrorCode from = WorkoutProto$ErrorCode.parseFrom(messageEvent.getData());
                    a.Companion companion = a.INSTANCE;
                    Intrinsics.checkNotNull(from);
                    f2b.o("CycleDeviceApi", "sendDeviceSettingData result.error:" + companion.g(from));
                } else {
                    f2b.g("CycleDeviceApi", "sendDeviceSettingData obtain result error");
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        MenstrualCycle$CycleSetting menstrualCycle$CycleSettingW = this.this$0.w();
        f2b.o("CycleDeviceApi", "sendDeviceSettingData:" + a.INSTANCE.h(menstrualCycle$CycleSettingW));
        CycleDeviceApi cycleDeviceApi = this.this$0;
        byte[] byteArray = menstrualCycle$CycleSettingW.toByteArray();
        this.L$0 = SpillingKt.nullOutSpilledVariable(menstrualCycle$CycleSettingW);
        this.label = 2;
        obj = cycleDeviceApi.h0(126, byteArray, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleDeviceApi$sendDeviceSettingData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
