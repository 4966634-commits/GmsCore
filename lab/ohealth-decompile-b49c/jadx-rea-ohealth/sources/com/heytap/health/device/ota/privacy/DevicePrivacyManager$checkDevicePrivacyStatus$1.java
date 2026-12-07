package com.heytap.health.device.ota.privacy;

import com.heytap.accessory.constant.Constants;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h26;
import com.oplus.aiunit.vision.k3h;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.ota.privacy.DevicePrivacyManager$checkDevicePrivacyStatus$1", f = "DevicePrivacyManager.kt", i = {0, 0, 0, 0}, l = {93}, m = "invokeSuspend", n = {"$this$launch", Constants.EXTRA_PARAMS, "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-DevicePrivacyManager$checkDevicePrivacyStatus$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class DevicePrivacyManager$checkDevicePrivacyStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DMProto$ConnectDeviceInfo $deviceInfo;
    final /* synthetic */ String $language;
    final /* synthetic */ Function1<Boolean, Unit> $onResult;
    final /* synthetic */ OTAVersion $otaVersion;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DevicePrivacyManager$checkDevicePrivacyStatus$1(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, String str, OTAVersion oTAVersion, Function1<? super Boolean, Unit> function1, Continuation<? super DevicePrivacyManager$checkDevicePrivacyStatus$1> continuation) {
        super(2, continuation);
        this.$deviceInfo = dMProto$ConnectDeviceInfo;
        this.$language = str;
        this.$otaVersion = oTAVersion;
        this.$onResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DevicePrivacyManager$checkDevicePrivacyStatus$1 devicePrivacyManager$checkDevicePrivacyStatus$1 = new DevicePrivacyManager$checkDevicePrivacyStatus$1(this.$deviceInfo, this.$language, this.$otaVersion, this.$onResult, continuation);
        devicePrivacyManager$checkDevicePrivacyStatus$1.L$0 = obj;
        return devicePrivacyManager$checkDevicePrivacyStatus$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        String content;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Pair pair = TuplesKt.to("deviceType", Boxing.boxInt(this.$deviceInfo.getDeviceType()));
                Pair pair2 = TuplesKt.to("model", this.$deviceInfo.getDeviceModel());
                Pair pair3 = TuplesKt.to("systemVersion", this.$deviceInfo.getOsVersion());
                DevicePrivacyManager devicePrivacyManager = DevicePrivacyManager.a;
                String deviceOtaVersion = this.$deviceInfo.getDeviceOtaVersion();
                Intrinsics.checkNotNullExpressionValue(deviceOtaVersion, "getDeviceOtaVersion(...)");
                Pair pair4 = TuplesKt.to("firmwareVersion", devicePrivacyManager.h(deviceOtaVersion));
                Pair pair5 = TuplesKt.to("langCode", this.$language);
                Pair pair6 = TuplesKt.to("osType", Boxing.boxInt(1));
                Pair pair7 = TuplesKt.to("contentType", Boxing.boxInt(1));
                String otaVersion = this.$otaVersion.otaVersion;
                Intrinsics.checkNotNullExpressionValue(otaVersion, "otaVersion");
                Map<String, Object> mapMapOf = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("newFirmwareVersion", devicePrivacyManager.h(otaVersion)));
                f2b.c("DevPrivacy", "params: " + mapMapOf);
                Result.Companion companion = Result.INSTANCE;
                h26 h26Var = (h26) k3h.c(h26.class);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = h26Var.a(mapMapOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl((BaseResponse) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.$deviceInfo;
        OTAVersion oTAVersion = this.$otaVersion;
        Function1<Boolean, Unit> function1 = this.$onResult;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            BaseResponse baseResponse = (BaseResponse) objM4889constructorimpl;
            int errorCode = baseResponse.getErrorCode();
            PrivacyDiff privacyDiff = (PrivacyDiff) baseResponse.getBody();
            f2b.o("DevPrivacy", "checkDevicePrivacyStatus onSuccess: " + errorCode + ", id: " + (privacyDiff != null ? Boxing.boxInt(privacyDiff.getId()) : null));
            if (!baseResponse.isSuccess() || baseResponse.getBody() == null) {
                DevicePrivacyManager.mContentMap.remove(dMProto$ConnectDeviceInfo.getDeviceBtMac() + "-" + oTAVersion.otaVersion);
                function1.invoke(Boxing.boxBoolean(false));
            } else {
                HashMap map = DevicePrivacyManager.mContentMap;
                String str = dMProto$ConnectDeviceInfo.getDeviceBtMac() + "-" + oTAVersion.otaVersion;
                PrivacyDiff privacyDiff2 = (PrivacyDiff) baseResponse.getBody();
                if (privacyDiff2 == null || (content = privacyDiff2.getContent()) == null) {
                    content = "";
                }
                map.put(str, content);
                function1.invoke(Boxing.boxBoolean(true));
            }
        }
        Function1<Boolean, Unit> function12 = this.$onResult;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("DevPrivacy", "checkDevicePrivacyStatus fail: " + thM4892exceptionOrNullimpl.getMessage());
            function12.invoke(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DevicePrivacyManager$checkDevicePrivacyStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
