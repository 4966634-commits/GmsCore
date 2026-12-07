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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepItemDataHandler$getStepTrentData$2", f = "StepItemDataHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepItemDataHandler$getStepTrentData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WeekTrentChart.StepTrent>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ BaseItemView.CARD_MODE $cardMode;
    final /* synthetic */ Context $context;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ boolean $isFromInsight;
    final /* synthetic */ boolean $isStepGoalView;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepItemDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepItemDataHandler$getStepTrentData$2(boolean z, StepItemDataHandler stepItemDataHandler, Context context, LocalDate localDate, LocalDate localDate2, boolean z2, BaseItemView.CARD_MODE card_mode, List<StepStat> list, List<StepStat> list2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepItemDataHandler$getStepTrentData$2> continuation) {
        super(2, continuation);
        this.$isFromInsight = z;
        this.this$0 = stepItemDataHandler;
        this.$context = context;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$isStepGoalView = z2;
        this.$cardMode = card_mode;
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepItemDataHandler$getStepTrentData$2(this.$isFromInsight, this.this$0, this.$context, this.$beforeStartDate, this.$beforeEndDate, this.$isStepGoalView, this.$cardMode, this.$beforeStepStatList, this.$afterStepStatList, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String strS = this.$isFromInsight ? this.this$0.s(this.$context, true, this.$beforeStartDate, this.$beforeEndDate) : this.this$0.p(this.$context, true, this.$beforeStartDate, this.$beforeEndDate);
        int iO = this.this$0.o(this.$context, true, this.$isStepGoalView);
        StepItemDataHandler stepItemDataHandler = this.this$0;
        Context context = this.$context;
        BaseItemView.CARD_MODE card_mode = this.$cardMode;
        List<StepStat> list = this.$beforeStepStatList;
        WeekTrentChart.SingleChartData singleChartData = new WeekTrentChart.SingleChartData(strS, iO, stepItemDataHandler.g(context, card_mode, true, list, this.$afterStepStatList, list, this.$isStepGoalView));
        String strS2 = this.$isFromInsight ? this.this$0.s(this.$context, false, this.$startDate, this.$endDate) : this.this$0.p(this.$context, false, this.$startDate, this.$endDate);
        int iO2 = this.this$0.o(this.$context, false, this.$isStepGoalView);
        StepItemDataHandler stepItemDataHandler2 = this.this$0;
        Context context2 = this.$context;
        BaseItemView.CARD_MODE card_mode2 = this.$cardMode;
        List<StepStat> list2 = this.$beforeStepStatList;
        List<StepStat> list3 = this.$afterStepStatList;
        return new WeekTrentChart.StepTrent(singleChartData, new WeekTrentChart.SingleChartData(strS2, iO2, stepItemDataHandler2.g(context2, card_mode2, false, list2, list3, list3, this.$isStepGoalView)), this.this$0.f(this.$context, this.$cardMode, this.$beforeStepStatList, this.$afterStepStatList, this.$isStepGoalView));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WeekTrentChart.StepTrent> continuation) {
        return ((StepItemDataHandler$getStepTrentData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
