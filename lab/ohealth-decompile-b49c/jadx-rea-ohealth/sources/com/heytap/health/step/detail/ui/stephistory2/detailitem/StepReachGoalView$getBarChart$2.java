package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$getBarChart$2", f = "StepReachGoalView.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$getBarChart$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WeekTrentChart>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$getBarChart$2(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super StepReachGoalView$getBarChart$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$getBarChart$2(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, this.$beforeStepStatList, this.$afterStepStatList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objW;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
            Context context = this.this$0.getContext();
            BaseItemView.CARD_MODE mode = this.this$0.getMode();
            LocalDate localDate = this.$beforeStartDate;
            LocalDate localDate2 = this.$beforeEndDate;
            LocalDate localDate3 = this.$startDate;
            LocalDate localDate4 = this.$endDate;
            List<StepStat> list = this.$beforeStepStatList;
            List<StepStat> list2 = this.$afterStepStatList;
            this.label = 1;
            objW = stepItemDataHandler.w(context, mode, localDate, localDate2, localDate3, localDate4, list, list2, true, (512 & 512) != 0 ? false : false, this);
            if (objW == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objW = obj;
        }
        return new WeekTrentChart.Builder(this.this$0.getContext(), (WeekTrentChart.StepTrent) objW, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null).build();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WeekTrentChart> continuation) {
        return ((StepReachGoalView$getBarChart$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
