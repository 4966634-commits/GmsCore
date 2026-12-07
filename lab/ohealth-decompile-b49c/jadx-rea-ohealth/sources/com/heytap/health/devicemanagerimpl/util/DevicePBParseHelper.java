package com.heytap.health.devicemanagerimpl.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/util/DevicePBParseHelper;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lkotlin/Function1;", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", "block", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevicePBParseHelper {

    @NotNull
    public static final DevicePBParseHelper a = new DevicePBParseHelper();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object b(DevicePBParseHelper devicePBParseHelper, String str, Function1 function1, Continuation continuation, int i, Object obj) throws IllegalStateException {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return devicePBParseHelper.a(str, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull String str, @Nullable Function1<? super MessageEvent, Unit> function1, @NotNull Continuation<? super DMProto$ConnectDeviceInfo> continuation) throws IllegalStateException {
        DevicePBParseHelper$getDeviceInfoByDevice$1 devicePBParseHelper$getDeviceInfoByDevice$1;
        if (continuation instanceof DevicePBParseHelper$getDeviceInfoByDevice$1) {
            devicePBParseHelper$getDeviceInfoByDevice$1 = (DevicePBParseHelper$getDeviceInfoByDevice$1) continuation;
            int i = devicePBParseHelper$getDeviceInfoByDevice$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                devicePBParseHelper$getDeviceInfoByDevice$1.label = i - Integer.MIN_VALUE;
            } else {
                devicePBParseHelper$getDeviceInfoByDevice$1 = new DevicePBParseHelper$getDeviceInfoByDevice$1(this, continuation);
            }
        }
        DevicePBParseHelper$getDeviceInfoByDevice$1 devicePBParseHelper$getDeviceInfoByDevice$12 = devicePBParseHelper$getDeviceInfoByDevice$1;
        Object objB = devicePBParseHelper$getDeviceInfoByDevice$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = devicePBParseHelper$getDeviceInfoByDevice$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                try {
                    MessageEvent messageEventQ = d5c.q("", str);
                    if (function1 != null) {
                        Intrinsics.checkNotNull(messageEventQ);
                        function1.invoke(messageEventQ);
                    }
                    nn4 nn4Var = lo4.devicePrimary.callApi;
                    Intrinsics.checkNotNull(messageEventQ);
                    devicePBParseHelper$getDeviceInfoByDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    devicePBParseHelper$getDeviceInfoByDevice$12.L$1 = SpillingKt.nullOutSpilledVariable(function1);
                    devicePBParseHelper$getDeviceInfoByDevice$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEventQ);
                    devicePBParseHelper$getDeviceInfoByDevice$12.label = 1;
                    objB = nn4.b(nn4Var, str, messageEventQ, null, 0L, 0, devicePBParseHelper$getDeviceInfoByDevice$12, 28, null);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("reportDeviceInfo makeRequestDeviceInfoEvent error " + e.getMessage());
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            MessageEvent messageEvent = (MessageEvent) objB;
            if (messageEvent == null) {
                throw new IllegalStateException("reportDeviceInfo sendMessageWithCoroutine null");
            }
            try {
                DMProto$ConnectDeviceInfo from = DMProto$ConnectDeviceInfo.parseFrom(messageEvent.getData());
                if (from != null) {
                    return from;
                }
                throw new IllegalStateException("reportDeviceInfo parseFrom null");
            } catch (InvalidProtocolBufferException e2) {
                throw new IllegalStateException("reportDeviceInfo parseFrom error " + e2.getMessage());
            }
        } catch (Exception e3) {
            throw new IllegalStateException("reportDeviceInfo sendMessageWithCoroutine error " + e3.getMessage());
        }
    }
}
