package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.graphics.Paint;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.c3d;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$getLineChart$2", f = "StepReachGoalView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$getLineChart$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HealthLineChart>, Object> {
    final /* synthetic */ List<StepStat> $afterStatList;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStatList;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$getLineChart$2(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, List<StepStat> list, List<StepStat> list2, Continuation<? super StepReachGoalView$getLineChart$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$startDate = localDate2;
        this.$beforeStatList = list;
        this.$afterStatList = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$2(int i, double d) {
        return d > 12.0d ? c3d.h((int) (d - 12)) : c3d.h((int) d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$3(int i, double d) {
        return c3d.h((int) d);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$getLineChart$2(this.this$0, this.$beforeStartDate, this.$startDate, this.$beforeStatList, this.$afterStatList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HealthLineChart healthLineChart = new HealthLineChart(this.this$0.getContext());
        healthLineChart.getRenderer().getPaintRender().setStrokeJoin(Paint.Join.MITER);
        XAxis xAxis = healthLineChart.getXAxis();
        LocalDate localDate = this.$startDate;
        xAxis.setAxisMinimum(localDate.getMonthValue());
        xAxis.setAxisMaximum(localDate.getMonthValue() + 11);
        xAxis.setGranularity(1.0f);
        xAxis.setLabelCount(12);
        YAxis axisRight = healthLineChart.getAxisRight();
        axisRight.setAxisMinimum(-0.4f);
        axisRight.setAxisMaximum(33.0f);
        axisRight.setDrawGridLines(false);
        axisRight.setXOffset(10.0f);
        if (healthLineChart.getYAxisRenderer() != null) {
            healthLineChart.getYAxisRenderer().setDrawZeroGridLine(true);
            healthLineChart.getYAxisRenderer().setUseDefaultLabelPosition(true);
            healthLineChart.getYAxisRenderer().setYAxisValues(new float[]{0.0f, 10.0f, 21.0f, 31.0f});
        }
        healthLineChart.setShowYAxisStartLine(true);
        healthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.heytap.health.step.detail.ui.stephistory2.detailitem.e
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepReachGoalView$getLineChart$2.invokeSuspend$lambda$2(i, d);
            }
        });
        healthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.heytap.health.step.detail.ui.stephistory2.detailitem.f
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepReachGoalView$getLineChart$2.invokeSuspend$lambda$3(i, d);
            }
        });
        healthLineChart.setData((HealthLineChart) this.this$0.K(this.$beforeStartDate, this.$startDate, this.$beforeStatList, this.$afterStatList));
        return healthLineChart;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HealthLineChart> continuation) {
        return ((StepReachGoalView$getLineChart$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
