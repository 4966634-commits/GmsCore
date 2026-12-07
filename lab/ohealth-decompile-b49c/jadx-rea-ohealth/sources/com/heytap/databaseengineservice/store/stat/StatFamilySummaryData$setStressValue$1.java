package com.heytap.databaseengineservice.store.stat;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.sync.responsebean.SummaryData;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.wm4;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.store.stat.StatFamilySummaryData$setStressValue$1", f = "StatFamilySummaryData.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class StatFamilySummaryData$setStressValue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataReadOption $dataReadOption;
    final /* synthetic */ DBStressDataStat $stressDataStat;
    final /* synthetic */ SummaryData $summaryData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatFamilySummaryData$setStressValue$1(DataReadOption dataReadOption, DBStressDataStat dBStressDataStat, SummaryData summaryData, Continuation<? super StatFamilySummaryData$setStressValue$1> continuation) {
        super(2, continuation);
        this.$dataReadOption = dataReadOption;
        this.$stressDataStat = dBStressDataStat;
        this.$summaryData = summaryData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StatFamilySummaryData$setStressValue$1(this.$dataReadOption, this.$stressDataStat, this.$summaryData, continuation);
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
        if (commonBackBean.getErrorCode() != 0) {
            wm4.b("StatFamilySummaryData", "readSportHealthData stress errorCode is " + commonBackBean.getErrorCode());
            return Unit.INSTANCE;
        }
        Object obj2 = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat>");
        wm4.a("StatFamilySummaryData", "stress balance start");
        if (((List) obj2).size() >= 12) {
            float averageStress = this.$stressDataStat.getAverageStress();
            float f = 45.0f;
            if (averageStress > 45.0f) {
                averageStress = (averageStress + 100.0f) - 90.0f;
                f = 55.0f;
            }
            this.$summaryData.setStressBalance(new BigDecimal(String.valueOf((averageStress / f) * 5.0f)).setScale(1, RoundingMode.HALF_UP).doubleValue());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StatFamilySummaryData$setStressValue$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
