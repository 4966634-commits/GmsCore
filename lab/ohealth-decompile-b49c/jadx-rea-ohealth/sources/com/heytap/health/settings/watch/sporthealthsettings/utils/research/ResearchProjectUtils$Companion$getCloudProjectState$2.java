package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import com.heytap.health.base.switchManager.UserSetting;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.syl;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils$Companion$getCloudProjectState$2", f = "ResearchProjectUtils.kt", i = {0}, l = {371}, m = "invokeSuspend", n = {"map"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class ResearchProjectUtils$Companion$getCloudProjectState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SyncProjectBean>, Object> {
    Object L$0;
    int label;

    public ResearchProjectUtils$Companion$getCloudProjectState$2(Continuation<? super ResearchProjectUtils$Companion$getCloudProjectState$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResearchProjectUtils$Companion$getCloudProjectState$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!bm.a().isLogin()) {
                    f2b.o(ResearchProjectUtils.INSTANCE.x(), "getCloudProjectState() no login return null");
                    return null;
                }
                HashMap map = new HashMap();
                map.put("settingKey", "JOIN_PROJECT_SETTING_KEY");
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
            ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
            f2b.o(companion.x(), "getCloudProjectState() errorCode=" + baseResponse.getErrorCode() + "; response:" + baseResponse.getBody() + "; response:" + baseResponse.getMessage());
            if (baseResponse.isSuccess() && baseResponse.getBody() != null) {
                Object body = baseResponse.getBody();
                Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.health.base.switchManager.UserSetting");
                SyncProjectBean syncProjectBean = (SyncProjectBean) GsonUtil.a(((UserSetting) body).getSettingValue().toString(), SyncProjectBean.class);
                f2b.c(companion.x(), "getCloudProjectState() state = " + syncProjectBean);
                return syncProjectBean == null ? new SyncProjectBean(CollectionsKt.emptyList()) : syncProjectBean;
            }
        } catch (Exception e) {
            f2b.g(ResearchProjectUtils.INSTANCE.x(), "getCloudProjectState() error = " + e.getMessage());
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SyncProjectBean> continuation) {
        return ((ResearchProjectUtils$Companion$getCloudProjectState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
