package com.heytap.health.operation.ecg.helper;

import com.op.proto.ECGMeasureType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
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
@DebugMetadata(c = "com.heytap.health.operation.ecg.helper.EcgDeviceApi$sendEcgHrThreshold$1", f = "EcgDeviceApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EcgDeviceApi$sendEcgHrThreshold$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public EcgDeviceApi$sendEcgHrThreshold$1(Continuation<? super EcgDeviceApi$sendEcgHrThreshold$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcgDeviceApi$sendEcgHrThreshold$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("EcgDeviceApi", "sendEcgHrThreshold");
        lo4.devicePrimary.messageApi.b(new MessageEvent(5, 26, ECGMeasureType.ecg_measure_type_request_set_t.newBuilder().setMeasureType(hnh.m("ecg_setting_table").h("testModeOpen", false) ? 1 : 0).setMaximumValue(100).setLowestValue(50).build().toByteArray()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EcgDeviceApi$sendEcgHrThreshold$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
