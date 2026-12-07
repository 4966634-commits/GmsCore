package com.heytap.health.cardiovascular.model;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.v2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.model.CardiovascularRepository$queryQuicklyCheckUpDataList$2", f = "CardiovascularRepository.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularRepository$queryQuicklyCheckUpDataList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AssessmentRecord>>, Object> {
    final /* synthetic */ DataReadOptionV2 $dataReadOption;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularRepository$queryQuicklyCheckUpDataList$2(DataReadOptionV2 dataReadOptionV2, Continuation<? super CardiovascularRepository$queryQuicklyCheckUpDataList$2> continuation) {
        super(2, continuation);
        this.$dataReadOption = dataReadOptionV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularRepository$queryQuicklyCheckUpDataList$2(this.$dataReadOption, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(this.$dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            this.label = 1;
            obj = qeh.c(sportHealthData, this);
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
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        List listEmptyList = CollectionsKt.emptyList();
        if (commonBackBean.getObj() != null) {
            Object obj2 = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.AssessmentRecord>");
            List list = (List) obj2;
            v2b.e("CardiovascularRepository", "queryQuicklyCheckUpDataList() size = " + list.size() + "; result:" + commonBackBean.getObj());
            if (!list.isEmpty()) {
                listEmptyList = list;
            }
            f2b.c("CardiovascularRepository", "queryQuicklyCheckUpDataList() recordSize=" + list.size() + " data=" + commonBackBean.getObj());
        }
        return listEmptyList;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AssessmentRecord>> continuation) {
        return ((CardiovascularRepository$queryQuicklyCheckUpDataList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
