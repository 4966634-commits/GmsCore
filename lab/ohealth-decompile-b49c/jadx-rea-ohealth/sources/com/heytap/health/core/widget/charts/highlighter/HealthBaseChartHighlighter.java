package com.heytap.health.core.widget.charts.highlighter;

import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.highlight.ChartHighlighter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider;
import com.github.mikephil.charting.utils.MPPointD;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class HealthBaseChartHighlighter extends ChartHighlighter {
    private boolean yAxisLeftIsEnabled;
    private boolean yAxisRightIsEnabled;

    public HealthBaseChartHighlighter(BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider, boolean z, boolean z2) {
        super(barLineScatterCandleBubbleDataProvider);
        this.yAxisLeftIsEnabled = z;
        this.yAxisRightIsEnabled = z2;
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter, com.github.mikephil.charting.highlight.IHighlighter
    public Highlight getHighlight(float f, float f2) {
        return super.getHighlight(f, f2);
    }

    @Override // com.github.mikephil.charting.highlight.ChartHighlighter
    public MPPointD getValsForTouch(float f, float f2) {
        MPPointD valuesByTouchPoint = this.mChart.getTransformer(this.yAxisRightIsEnabled ? YAxis.AxisDependency.RIGHT : YAxis.AxisDependency.LEFT).getValuesByTouchPoint(f, f2);
        if (!this.yAxisLeftIsEnabled && !this.yAxisRightIsEnabled) {
            f2b.o(Chart.LOG_TAG, "warning , Y axis is not enabled !");
        }
        return valuesByTouchPoint;
    }
}
