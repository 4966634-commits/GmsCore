package com.heytap.health.core.widget.charts.renderer;

import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.renderer.CombinedChartRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class SleepCombinedChartRenderer extends CombinedChartRenderer {
    private HeartRateSpo2LineChartRenderer heartRateSpo2LineChartRenderer;
    private SleepDetailsChartRenderer sleepDetailsChartRenderer;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.SleepCombinedChartRenderer$1, reason: invalid class name */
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
                $SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder[CombinedChart.DrawOrder.BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SleepCombinedChartRenderer(CombinedChart combinedChart, ChartAnimator chartAnimator, ChartAnimator chartAnimator2, ViewPortHandler viewPortHandler) {
        super(combinedChart, chartAnimator, viewPortHandler);
        this.heartRateSpo2LineChartRenderer = new HeartRateSpo2LineChartRenderer(combinedChart, chartAnimator2, this.mViewPortHandler);
        this.sleepDetailsChartRenderer = new SleepDetailsChartRenderer(combinedChart, this.mAnimator, this.mViewPortHandler);
    }

    @Override // com.github.mikephil.charting.renderer.CombinedChartRenderer
    public void createRenderers() {
        HeartRateSpo2LineChartRenderer heartRateSpo2LineChartRenderer;
        SleepDetailsChartRenderer sleepDetailsChartRenderer;
        this.mRenderers.clear();
        CombinedChart combinedChart = (CombinedChart) this.mChart.get();
        if (combinedChart == null) {
            return;
        }
        for (CombinedChart.DrawOrder drawOrder : combinedChart.getDrawOrder()) {
            int i = AnonymousClass1.$SwitchMap$com$github$mikephil$charting$charts$CombinedChart$DrawOrder[drawOrder.ordinal()];
            if (i != 1) {
                if (i == 2 && combinedChart.getBarData() != null && (sleepDetailsChartRenderer = this.sleepDetailsChartRenderer) != null) {
                    this.mRenderers.add(sleepDetailsChartRenderer);
                }
            } else if (combinedChart.getLineData() != null && (heartRateSpo2LineChartRenderer = this.heartRateSpo2LineChartRenderer) != null) {
                this.mRenderers.add(heartRateSpo2LineChartRenderer);
            }
        }
    }

    public HeartRateSpo2LineChartRenderer getHeartRateSpo2LineChartRenderer() {
        return this.heartRateSpo2LineChartRenderer;
    }

    public SleepDetailsChartRenderer getSleepDetailsChartRenderer() {
        return this.sleepDetailsChartRenderer;
    }

    public void setLineDrawModel(int i) {
        HeartRateSpo2LineChartRenderer heartRateSpo2LineChartRenderer = this.heartRateSpo2LineChartRenderer;
        if (heartRateSpo2LineChartRenderer != null) {
            heartRateSpo2LineChartRenderer.setLineDrawModel(i);
        }
    }

    public void sleepAnimate() {
        this.sleepDetailsChartRenderer.animate();
    }
}
