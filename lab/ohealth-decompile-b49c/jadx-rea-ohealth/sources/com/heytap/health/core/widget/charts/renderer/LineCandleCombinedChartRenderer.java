package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.counter.VisibleHighestCounter;
import com.heytap.health.core.widget.charts.listener.OnCandleHighestAllMiddleIndexListener;

/* loaded from: classes10.dex */
public class LineCandleCombinedChartRenderer extends CombinedChartRenderer {
    private HealthRateChartRenderer healthRateChartRenderer;
    private HeartRateCandleChartRenderer heartRateCandleChartRenderer;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.LineCandleCombinedChartRenderer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder;

        static {
            int[] iArr = new int[CombinedChart.DrawOrder.values().length];
            $SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder = iArr;
            try {
                iArr[CombinedChart.DrawOrder.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder[CombinedChart.DrawOrder.CANDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LineCandleCombinedChartRenderer(CombinedChart combinedChart, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(combinedChart, chartAnimator, viewPortHandler);
        this.healthRateChartRenderer = new HealthRateChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
        this.heartRateCandleChartRenderer = new HeartRateCandleChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
        this.healthRateChartRenderer.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        HealthRateChartRenderer healthRateChartRenderer;
        HeartRateCandleChartRenderer heartRateCandleChartRenderer;
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            for (CombinedChart.DrawOrder drawOrder : combinedChart.getDrawOrder()) {
                int i = AnonymousClass1.$SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder[drawOrder.ordinal()];
                if (i != 1) {
                    if (i == 2 && combinedChart.getCandleData() != null && (heartRateCandleChartRenderer = this.heartRateCandleChartRenderer) != null) {
                        this.mRenderers.add(heartRateCandleChartRenderer);
                    }
                } else if (combinedChart.getLineData() != null && (healthRateChartRenderer = this.healthRateChartRenderer) != null) {
                    this.mRenderers.add(healthRateChartRenderer);
                }
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        HealthRateChartRenderer healthRateChartRenderer = this.healthRateChartRenderer;
        if (healthRateChartRenderer != null) {
            ChartAnimator chartAnimator = this.mAnimator;
            if (chartAnimator instanceof CustomChartAnimator) {
                healthRateChartRenderer.setPhaseY(chartAnimator.getPhaseY() / ((CustomChartAnimator) this.mAnimator).getPhyEnd());
            }
        }
        super.drawData(canvas);
    }

    public void enableLastBarNotDraw() {
        this.heartRateCandleChartRenderer.enableLastBarNotDraw();
    }

    public HeartRateCandleChartRenderer getCandleChartRenderer() {
        return this.heartRateCandleChartRenderer;
    }

    public float getCandleRadius() {
        return this.heartRateCandleChartRenderer.getRadius();
    }

    public int getHighestVisibleIndexInAllBar() {
        return this.heartRateCandleChartRenderer.getHighestVisibleIndexInAllBar();
    }

    public int getHighestVisibleIndexInMiddleBar() {
        return this.heartRateCandleChartRenderer.getHighestVisibleIndexInMiddleBar();
    }

    public int getHighestVisibleIndexInMiddleV2Bar() {
        return this.heartRateCandleChartRenderer.getHighestVisibleIndexInMiddleV2Bar();
    }

    public float getHighestYValueInAllBar() {
        return this.heartRateCandleChartRenderer.getHighestVisibleValueInAllBar();
    }

    public HealthRateChartRenderer getLineChartRenderer() {
        return this.healthRateChartRenderer;
    }

    public VisibleHighestCounter getLineVisibleHighestCounter() {
        return this.healthRateChartRenderer.getVisibleHighestCounter();
    }

    public float getLowestYValueInAllBar() {
        return this.heartRateCandleChartRenderer.getLowestVisibleValueInAllBar();
    }

    public void setCandleBarDp(float f) {
        this.heartRateCandleChartRenderer.setBarWidth(f);
    }

    public void setCandleRadius(float f) {
        this.heartRateCandleChartRenderer.setRadius(f);
    }

    public void setOnCandleHighestAllMiddleIndexListener(OnCandleHighestAllMiddleIndexListener onCandleHighestAllMiddleIndexListener) {
        this.heartRateCandleChartRenderer.setOnCandleHighestAllMiddleIndexListener(onCandleHighestAllMiddleIndexListener);
    }
}
