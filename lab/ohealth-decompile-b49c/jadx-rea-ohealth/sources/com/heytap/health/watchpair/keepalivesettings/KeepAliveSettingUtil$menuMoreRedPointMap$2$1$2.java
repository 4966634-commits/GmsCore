package com.heytap.health.watchpair.keepalivesettings;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", IDeviceEvent.FLAG_MAC, ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2", f = "KeepAliveSettingUtil.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE}, m = "invokeSuspend", n = {IDeviceEvent.FLAG_MAC, "device"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2 extends SuspendLambda implements Function2<String, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    public KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2(Continuation<? super KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2 keepAliveSettingUtil$menuMoreRedPointMap$2$1$2 = new KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2(continuation);
        keepAliveSettingUtil$menuMoreRedPointMap$2$1$2.L$0 = obj;
        return keepAliveSettingUtil$menuMoreRedPointMap$2$1$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            return Boxing.boxBoolean(false);
        }
        KeepAliveSettingUtil keepAliveSettingUtil = KeepAliveSettingUtil.a;
        String mac = boundDeviceInfoByMac.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        String model = boundDeviceInfoByMac.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.L$1 = SpillingKt.nullOutSpilledVariable(boundDeviceInfoByMac);
        this.label = 1;
        Object objU = keepAliveSettingUtil.u(mac, model, this);
        return objU == coroutine_suspended ? coroutine_suspended : objU;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Boolean> continuation) {
        return ((KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
