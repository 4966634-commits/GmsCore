package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class SnoreChartRenderer extends CombinedChartRenderer {
    private BaseBarChartRenderer snoreBarChartRenderer;
    private SnoreCandleChartRenderer snoreCandleChartRenderer;
    private SnoreLineChartRenderer snoreLineChartRenderer;

    public SnoreChartRenderer(CombinedChart combinedChart, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(combinedChart, chartAnimator, viewPortHandler);
        this.snoreLineChartRenderer = new SnoreLineChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
        this.snoreCandleChartRenderer = new SnoreCandleChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
        this.snoreBarChartRenderer = new BaseBarChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
        this.snoreLineChartRenderer.getPaintRender().setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        BaseBarChartRenderer baseBarChartRenderer;
        SnoreCandleChartRenderer snoreCandleChartRenderer;
        SnoreLineChartRenderer snoreLineChartRenderer;
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart != null) {
            if (combinedChart.getLineData() != null && (snoreLineChartRenderer = this.snoreLineChartRenderer) != null) {
                this.mRenderers.add(snoreLineChartRenderer);
            }
            if (combinedChart.getCandleData() != null && (snoreCandleChartRenderer = this.snoreCandleChartRenderer) != null) {
                this.mRenderers.add(snoreCandleChartRenderer);
            }
            if (combinedChart.getBarData() == null || (baseBarChartRenderer = this.snoreBarChartRenderer) == null) {
                return;
            }
            this.mRenderers.add(baseBarChartRenderer);
        }
    }

    public void setBarWidth(float f) {
        this.snoreCandleChartRenderer.setBarWidth(f);
    }

    public void setXCutInterval(float f) {
        this.snoreLineChartRenderer.setXCutInterval(f);
    }
}
