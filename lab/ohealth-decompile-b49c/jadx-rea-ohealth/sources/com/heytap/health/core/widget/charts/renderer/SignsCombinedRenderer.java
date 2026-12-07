package com.heytap.health.core.widget.charts.renderer;

import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/SignsCombinedRenderer;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "chart", "Lcom/github/mikephil/charting/charts/CombinedChart;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "baseBarChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/SignsStackedBarRenderer;", "lineChartRenderer", "Lcom/heytap/health/core/widget/charts/renderer/CrossAnaLineRenderer;", "createRenderers", "", "getBarRenderer", "Lcom/heytap/health/core/widget/charts/renderer/BaseBarChartRenderer;", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsCombinedRenderer extends CombinedChartRenderer {

    @NotNull
    private final SignsStackedBarRenderer baseBarChartRenderer;

    @NotNull
    private final CrossAnaLineRenderer lineChartRenderer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignsCombinedRenderer(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.baseBarChartRenderer = new SignsStackedBarRenderer(chart, this.mAnimator, this.mViewPortHandler);
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.lineChartRenderer = new CrossAnaLineRenderer(chart, mAnimator, mViewPortHandler);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        Chart chart = this.mChart.get();
        Intrinsics.checkNotNull(chart, "null cannot be cast to non-null type com.github.mikephil.charting.charts.CombinedChart");
        CombinedChart combinedChart = (CombinedChart) chart;
        this.mRenderers.clear();
        if (combinedChart.getBarData() != null) {
            this.mRenderers.add(this.baseBarChartRenderer);
        }
        if (combinedChart.getLineData() != null) {
            this.mRenderers.add(this.lineChartRenderer);
        }
    }

    @NotNull
    public final BaseBarChartRenderer getBarRenderer() {
        return this.baseBarChartRenderer;
    }
}
