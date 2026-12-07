package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.network.core.BaseResponse;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1", f = "ResearchProjectUtils.kt", i = {0, 0}, l = {413}, m = "invokeSuspend", n = {"map", "valueStr"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SyncProjectBean $projectState;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1(SyncProjectBean syncProjectBean, Continuation<? super ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1> continuation) {
        super(2, continuation);
        this.$projectState = syncProjectBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1(this.$projectState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = new HashMap();
                map.put("settingKey", "JOIN_PROJECT_SETTING_KEY");
                String strE = GsonUtil.e(this.$projectState);
                map.put("settingValue", strE);
                ocd<BaseResponse<String>> ocdVarD = ((syl) k3h.b(syl.class)).d(map);
                Intrinsics.checkNotNullExpressionValue(ocdVarD, "syncUserSetting(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strE);
                this.label = 1;
                obj = qeh.c(ocdVarD, this);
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
            if (baseResponse.isSuccess()) {
                ResearchProjectUtils.INSTANCE.H(System.currentTimeMillis());
            }
            f2b.o(ResearchProjectUtils.INSTANCE.x(), "saveAccountResearchProjectStateToCloud() result code:" + baseResponse.getErrorCode() + ", msg:" + baseResponse.getMessage());
        } catch (Exception e) {
            f2b.g(ResearchProjectUtils.INSTANCE.x(), "saveAccountResearchProjectStateToCloud() error = " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResearchProjectUtils$Companion$saveAccountResearchProjectStateToCloud$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
