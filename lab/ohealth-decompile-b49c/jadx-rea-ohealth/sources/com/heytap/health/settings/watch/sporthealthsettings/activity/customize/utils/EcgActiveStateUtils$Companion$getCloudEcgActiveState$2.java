package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils;

import com.heytap.health.base.switchManager.UserSetting;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.syl;
import java.util.HashMap;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils$Companion$getCloudEcgActiveState$2", f = "EcgActiveStateUtils.kt", i = {0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE}, m = "invokeSuspend", n = {"map"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class EcgActiveStateUtils$Companion$getCloudEcgActiveState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EcgActiveStateBean>, Object> {
    Object L$0;
    int label;

    public EcgActiveStateUtils$Companion$getCloudEcgActiveState$2(Continuation<? super EcgActiveStateUtils$Companion$getCloudEcgActiveState$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcgActiveStateUtils$Companion$getCloudEcgActiveState$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = new HashMap();
                EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
                map.put("settingKey", companion.x() ? "ECG_RTOS_ACTIVATION_STATE_WITH_INFO" : "ECG_ACTIVATION_STATE_WITH_INFO");
                f2b.o(companion.w(), "settingKey = " + map.get("settingKey"));
                ocd<BaseResponse<UserSetting>> ocdVarA = ((syl) k3h.b(syl.class)).a(map);
                Intrinsics.checkNotNullExpressionValue(ocdVarA, "queryUserSetting(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.label = 1;
                obj = qeh.c(ocdVarA, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            BaseResponse baseResponse = (BaseResponse) obj;
            EcgActiveStateUtils.Companion companion2 = EcgActiveStateUtils.INSTANCE;
            f2b.c(companion2.w(), "getCloudEcgActiveState() errorCode=" + baseResponse.getErrorCode() + "; response:" + baseResponse.getBody() + "; response:" + baseResponse.getMessage());
            if (baseResponse.isSuccess() && baseResponse.getBody() != null) {
                Object body = baseResponse.getBody();
                Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.health.base.switchManager.UserSetting");
                EcgActiveStateBean ecgActiveStateBean = (EcgActiveStateBean) GsonUtil.a(((UserSetting) body).getSettingValue().toString(), EcgActiveStateBean.class);
                if (ecgActiveStateBean == null) {
                    return null;
                }
                f2b.c(companion2.w(), "getCloudEcgActiveState() state = " + ecgActiveStateBean);
                return ecgActiveStateBean;
            }
        } catch (Exception e) {
            f2b.g(EcgActiveStateUtils.INSTANCE.w(), "getCloudEcgActiveState() error = " + e.getMessage());
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EcgActiveStateBean> continuation) {
        return ((EcgActiveStateUtils$Companion$getCloudEcgActiveState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
