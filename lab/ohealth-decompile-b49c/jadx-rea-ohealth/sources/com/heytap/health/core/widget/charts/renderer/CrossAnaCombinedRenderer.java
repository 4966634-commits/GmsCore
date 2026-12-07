package com.heytap.health.core.widget.charts.renderer;

import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.renderer.CrossAnaCombinedRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/CrossAnaCombinedRenderer;", "Lcom/github/mikephil/charting/renderer/CombinedChartRenderer;", "chart", "Lcom/github/mikephil/charting/charts/CombinedChart;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "barRenderer", "Lcom/heytap/health/core/widget/charts/renderer/BaseBarChartRenderer;", "getBarRenderer", "()Lcom/heytap/health/core/widget/charts/renderer/BaseBarChartRenderer;", "barRenderer$delegate", "Lkotlin/Lazy;", "lineRenderer", "Lcom/heytap/health/core/widget/charts/renderer/CrossAnaLineRenderer;", "getLineRenderer", "()Lcom/heytap/health/core/widget/charts/renderer/CrossAnaLineRenderer;", "lineRenderer$delegate", "createRenderers", "", "setBarRadius", "radius", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CrossAnaCombinedRenderer extends CombinedChartRenderer {

    /* renamed from: barRenderer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy barRenderer;

    /* renamed from: lineRenderer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lineRenderer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossAnaCombinedRenderer(@NotNull final CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.barRenderer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mc4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrossAnaCombinedRenderer.barRenderer_delegate$lambda$0(chart, this);
            }
        });
        this.lineRenderer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nc4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrossAnaCombinedRenderer.lineRenderer_delegate$lambda$1(chart, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseBarChartRenderer barRenderer_delegate$lambda$0(CombinedChart combinedChart, CrossAnaCombinedRenderer crossAnaCombinedRenderer) {
        return new BaseBarChartRenderer(combinedChart, crossAnaCombinedRenderer.mAnimator, crossAnaCombinedRenderer.mViewPortHandler);
    }

    private final BaseBarChartRenderer getBarRenderer() {
        return (BaseBarChartRenderer) this.barRenderer.getValue();
    }

    private final CrossAnaLineRenderer getLineRenderer() {
        return (CrossAnaLineRenderer) this.lineRenderer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CrossAnaLineRenderer lineRenderer_delegate$lambda$1(CombinedChart combinedChart, CrossAnaCombinedRenderer crossAnaCombinedRenderer) {
        ChartAnimator mAnimator = crossAnaCombinedRenderer.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = crossAnaCombinedRenderer.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        return new CrossAnaLineRenderer(combinedChart, mAnimator, mViewPortHandler);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        this.mRenderers.clear();
        Chart chart = this.mChart.get();
        Intrinsics.checkNotNull(chart, "null cannot be cast to non-null type com.github.mikephil.charting.charts.CombinedChart");
        CombinedChart combinedChart = (CombinedChart) chart;
        if (combinedChart.getBarData() != null) {
            this.mRenderers.add(getBarRenderer());
        }
        if (combinedChart.getLineData() != null) {
            this.mRenderers.add(getLineRenderer());
        }
    }

    public final void setBarRadius(float radius) {
        getBarRenderer().setRadius(radius);
    }
}
