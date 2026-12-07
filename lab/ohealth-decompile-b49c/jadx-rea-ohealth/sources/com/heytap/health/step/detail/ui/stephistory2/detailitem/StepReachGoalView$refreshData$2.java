package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.View;
import com.github.mikephil.charting.components.XAxis;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$refreshData$2", f = "StepReachGoalView.kt", i = {}, l = {418}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$refreshData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$refreshData$2(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, List<StepStat> list, List<StepStat> list2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepReachGoalView$refreshData$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$startDate = localDate2;
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
        this.$beforeEndDate = localDate3;
        this.$endDate = localDate4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(StepReachGoalView stepReachGoalView) {
        View view = stepReachGoalView.chart;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$refreshData$2(this.this$0, this.$beforeStartDate, this.$startDate, this.$beforeStepStatList, this.$afterStepStatList, this.$beforeEndDate, this.$endDate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objW;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getMode() == BaseItemView.CARD_MODE.YEAR && (this.this$0.chart instanceof HealthLineChart)) {
                f2b.o("StepDetailReachGoalView", "=== refreshData lineChart ==");
                View view = this.this$0.chart;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                XAxis xAxis = ((HealthLineChart) view).getXAxis();
                LocalDate localDate = this.$startDate;
                xAxis.setAxisMinimum(localDate.getMonthValue());
                xAxis.setAxisMaximum(localDate.getMonthValue() + 11);
                View view2 = this.this$0.chart;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view2).setData((HealthLineChart) this.this$0.K(this.$beforeStartDate, this.$startDate, this.$beforeStepStatList, this.$afterStepStatList));
                View view3 = this.this$0.chart;
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view3).notifyDataSetChanged();
                View view4 = this.this$0.chart;
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
                ((HealthLineChart) view4).invalidate();
                return Unit.INSTANCE;
            }
            if (!(this.this$0.chart instanceof WeekTrentChart)) {
                f2b.g("StepDetailReachGoalView", "=== refreshData skipped, chart=" + this.this$0.chart + " ==");
                return Unit.INSTANCE;
            }
            f2b.o("StepDetailReachGoalView", "=== refreshData weekTrentChart ==");
            StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
            Context context = this.this$0.getContext();
            BaseItemView.CARD_MODE mode = this.this$0.getMode();
            LocalDate localDate2 = this.$beforeStartDate;
            LocalDate localDate3 = this.$beforeEndDate;
            LocalDate localDate4 = this.$startDate;
            LocalDate localDate5 = this.$endDate;
            List<StepStat> list = this.$beforeStepStatList;
            List<StepStat> list2 = this.$afterStepStatList;
            this.label = 1;
            objW = stepItemDataHandler.w(context, mode, localDate2, localDate3, localDate4, localDate5, list, list2, true, (512 & 512) != 0 ? false : false, this);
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
        View view5 = this.this$0.chart;
        Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrentChart");
        ((WeekTrentChart) view5).refreshData((WeekTrentChart.StepTrent) objW, false);
        View view6 = this.this$0.chart;
        if (view6 == null) {
            return null;
        }
        final StepReachGoalView stepReachGoalView = this.this$0;
        return Boxing.boxBoolean(view6.post(new Runnable() { // from class: com.heytap.health.step.detail.ui.stephistory2.detailitem.g
            @Override // java.lang.Runnable
            public final void run() {
                StepReachGoalView$refreshData$2.invokeSuspend$lambda$1(stepReachGoalView);
            }
        }));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((StepReachGoalView$refreshData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
