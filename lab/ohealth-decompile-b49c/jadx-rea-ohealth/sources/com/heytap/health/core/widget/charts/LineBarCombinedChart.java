package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.IMarker;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.core.widget.charts.data.LineBarCombinedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineBarCombinedChartRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.lib_chart.R$drawable;
import com.oplus.aiunit.vision.ml0;

/* loaded from: classes10.dex */
public class LineBarCombinedChart extends ControllableOffsetCombinedChart {
    protected int barColor;
    protected boolean barTouchable;
    protected float barWidth;
    protected LineBarCombinedData combinedData;
    protected int gridColor;
    protected AxisValueFormatter leftYAxisValueFormatter;
    protected float lineCircleRadius;
    protected int lineColor;
    protected Drawable lineFillDrawable;
    protected int lineSelectIndex;
    protected boolean lineTouchable;
    protected float lineWidth;
    protected float radius;
    protected AxisValueFormatter rightYAxisValueFormatter;
    protected boolean showYAxisStartLine;
    protected int textColor;
    protected int xAxisLabelCount;
    protected AxisValueFormatter xAxisValueFormatter;
    protected int yAxisLabelCount;

    public LineBarCombinedChart(Context context) {
        super(context);
        this.showYAxisStartLine = false;
        this.lineTouchable = false;
        this.barTouchable = false;
        this.xAxisLabelCount = 7;
        this.yAxisLabelCount = 2;
        this.lineWidth = 1.0f;
        this.lineCircleRadius = 3.3f;
        this.barWidth = 0.35f;
        this.radius = 0.0f;
        this.lineSelectIndex = 0;
        config();
    }

    private void config() {
        getAxisLeft().setEnabled(false);
        setScaleEnabled(false);
        setPinchZoom(false);
        setHighlightPerDragEnabled(false);
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        customOffsetsEnabled(true, false, true, false);
        XAxis xAxis = getXAxis();
        xAxis.setGridLineWidth(0.7f);
        xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        xAxis.setGranularity(1.0f);
        xAxis.setDrawLabels(true);
        xAxis.setDrawAxisLine(false);
        xAxis.setLabelCount(this.xAxisLabelCount, true);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGridColor(this.gridColor);
        xAxis.setTextColor(this.textColor);
        xAxis.setTextSize(10.0f);
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.LineBarCombinedChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                int i = 0;
                while (true) {
                    float[] fArr = axisBase.mEntries;
                    if (i >= fArr.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr[i]) {
                        break;
                    }
                    i++;
                }
                AxisValueFormatter axisValueFormatter = LineBarCombinedChart.this.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, f) : super.getAxisLabel(f, axisBase);
            }
        });
        YAxis axisRight = getAxisRight();
        axisRight.setGridLineWidth(0.7f);
        axisRight.setGridColor(this.gridColor);
        axisRight.setTextColor(this.textColor);
        axisRight.setDrawAxisLine(false);
        axisRight.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        axisRight.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.LineBarCombinedChart.2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                AxisValueFormatter axisValueFormatter;
                int i = 0;
                while (true) {
                    float[] fArr = axisBase.mEntries;
                    if (i >= fArr.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr[i]) {
                        break;
                    }
                    i++;
                }
                LineBarCombinedChart lineBarCombinedChart = LineBarCombinedChart.this;
                boolean z = lineBarCombinedChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = lineBarCombinedChart.rightYAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        YAxis axisLeft = getAxisLeft();
        axisLeft.setGridLineWidth(0.7f);
        axisLeft.setGridColor(this.gridColor);
        axisLeft.setTextColor(this.textColor);
        axisLeft.setDrawAxisLine(false);
        axisLeft.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        axisLeft.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.LineBarCombinedChart.3
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                AxisValueFormatter axisValueFormatter;
                int i = 0;
                while (true) {
                    float[] fArr = axisBase.mEntries;
                    if (i >= fArr.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr[i]) {
                        break;
                    }
                    i++;
                }
                LineBarCombinedChart lineBarCombinedChart = LineBarCombinedChart.this;
                boolean z = lineBarCombinedChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = lineBarCombinedChart.leftYAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public float getBarWidth() {
        return this.barWidth;
    }

    public int getLineSelectIndex() {
        return this.lineSelectIndex;
    }

    public float getRadius() {
        return this.radius;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.LINE};
        this.mRenderer = new LineBarCombinedChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mRightAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        this.lineFillDrawable = getContext().getDrawable(R$drawable.lib_core_charts_line_bar_chart_fill);
        this.lineColor = getContext().getColor(R$color.lib_core_charts_disturb_line);
        this.barColor = getContext().getColor(R$color.lib_core_charts_disturb_bar);
        if (ml0.o(getContext())) {
            this.gridColor = getContext().getColor(R$color.lib_core_charts_grid_line_night);
            this.textColor = getContext().getColor(R$color.lib_core_charts_axis_label_night);
        } else {
            this.gridColor = getContext().getColor(R$color.lib_core_charts_grid_line);
            this.textColor = getContext().getColor(R$color.lib_core_charts_axis_label);
        }
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.9f);
    }

    public void setBarColor(int i) {
        this.barColor = i;
    }

    public void setBarTouchable(boolean z) {
        this.barTouchable = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setBarWidth(float f) {
        if (this.barWidth != f) {
            this.barWidth = f;
            if (getData() != 0) {
                ((CombinedData) getData()).getBarData().setBarWidth(f);
            }
            XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
            if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
                ((LineCombinedXAxisRenderer) xAxisRenderer).setBarWidth(f);
            }
            this.barWidth = f;
            super.setBarWidth(f);
        }
    }

    public void setCombinedData(LineBarCombinedData lineBarCombinedData) {
        this.combinedData = lineBarCombinedData;
        if (lineBarCombinedData.getLineDataSets().isEmpty()) {
            lineBarCombinedData.setData(new LineData());
        } else {
            LineDataSet lineDataSet = lineBarCombinedData.getLineDataSets().get(this.lineSelectIndex);
            if (lineDataSet != null) {
                lineDataSet.setDrawCircles(true);
                lineDataSet.setDrawValues(false);
                lineDataSet.setDrawHighlightIndicators(false);
                lineDataSet.setCircleColor(this.lineColor);
                lineDataSet.setCircleRadius(this.lineCircleRadius);
                lineDataSet.setDrawCircleHole(false);
                lineDataSet.setLineWidth(this.lineWidth);
                lineDataSet.setColor(this.lineColor);
                lineDataSet.setMode(LineDataSet.Mode.LINEAR);
                lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
                lineDataSet.setDrawFilled(false);
                lineDataSet.setFillDrawable(this.lineFillDrawable);
                lineDataSet.setHighlightEnabled(this.lineTouchable);
                lineBarCombinedData.setData(new LineData(lineDataSet));
            }
        }
        BarDataSet barDataSet = lineBarCombinedData.getBarDataSet();
        if (barDataSet != null) {
            barDataSet.setDrawValues(false);
            barDataSet.setHighLightAlpha(0);
            barDataSet.setDrawIcons(false);
            barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
            BarData barData = new BarData(barDataSet);
            barData.setBarWidth(this.barWidth);
            barData.setHighlightEnabled(this.barTouchable);
            barDataSet.setColor(this.barColor);
            lineBarCombinedData.setData(barData);
        }
        setData((CombinedData) lineBarCombinedData);
        invalidate();
    }

    public void setLeftYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.leftYAxisValueFormatter = axisValueFormatter;
    }

    public void setLimitLine(float f, String str) {
        LimitLine limitLine = new LimitLine(f, str);
        limitLine.setLineColor(this.gridColor);
        limitLine.setLineWidth(this.lineWidth);
        limitLine.setTextColor(this.textColor);
        limitLine.enableDashedLine(4.0f, 4.0f, 0.0f);
        getAxisRight().addLimitLine(limitLine);
    }

    public void setLineCircleRadius(float f) {
        this.lineCircleRadius = f;
    }

    public void setLineColor(int i) {
        this.lineColor = i;
    }

    public void setLineFillDrawable(Drawable drawable) {
        this.lineFillDrawable = drawable;
    }

    public void setLineSelectDataIndex(int i) {
        this.lineSelectIndex = i;
        if (i == 0) {
            setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.1f);
        } else {
            setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        }
        postInvalidate();
    }

    public void setLineTouchable(boolean z) {
        this.lineTouchable = z;
    }

    public void setLineWidth(float f) {
        this.lineWidth = f;
    }

    @Override // com.github.mikephil.charting.charts.Chart
    public void setMarker(IMarker iMarker) {
        if (iMarker instanceof MarkerView) {
            ((MarkerView) iMarker).setChartView(this);
        }
        super.setMarker(iMarker);
    }

    public void setRadius(float f) {
        this.radius = f;
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineBarCombinedChartRenderer) {
            ((LineBarCombinedChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(f));
        }
    }

    public void setRightYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.rightYAxisValueFormatter = axisValueFormatter;
    }

    public void setShowYAxisStartLine(boolean z) {
        if (this.showYAxisStartLine == z) {
            return;
        }
        this.showYAxisStartLine = z;
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(z);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawZeroGridLine(z);
        postInvalidate();
    }

    public void setUseDefaultLabelPosition(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setUseDefaultLabelPosition(z);
        }
    }

    public void setXAxisGridLineColor(int i) {
        getXAxis().setGridColor(i);
        postInvalidate();
    }

    public void setXAxisLabelCount(int i) {
        if (this.xAxisLabelCount == i) {
            return;
        }
        this.xAxisLabelCount = i;
        getXAxis().setLabelCount(i);
        postInvalidate();
    }

    public void setXAxisMaximum(float f) {
        getXAxis().setAxisMaximum(f + (getBarWidth() / 2.0f));
        postInvalidate();
    }

    public void setXAxisMinimum(float f) {
        getXAxis().setAxisMinimum(f - (getBarWidth() / 2.0f));
        postInvalidate();
    }

    public void setXAxisTextColor(int i) {
        getXAxis().setTextColor(i);
        postInvalidate();
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setYAxisLabelCount(int i) {
        if (this.yAxisLabelCount == i) {
            return;
        }
        this.yAxisLabelCount = i;
        if (this.showYAxisStartLine) {
            getAxisRight().setLabelCount(i, true);
        } else {
            getAxisRight().setLabelCount(i + 1, true);
        }
        postInvalidate();
    }

    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
    }

    public void setYLabelsIndent(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer).setYLabelsIndent(z);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer2).setYLabelsIndent(z);
        }
    }

    public LineBarCombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.showYAxisStartLine = false;
        this.lineTouchable = false;
        this.barTouchable = false;
        this.xAxisLabelCount = 7;
        this.yAxisLabelCount = 2;
        this.lineWidth = 1.0f;
        this.lineCircleRadius = 3.3f;
        this.barWidth = 0.35f;
        this.radius = 0.0f;
        this.lineSelectIndex = 0;
        config();
    }

    public LineBarCombinedChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.showYAxisStartLine = false;
        this.lineTouchable = false;
        this.barTouchable = false;
        this.xAxisLabelCount = 7;
        this.yAxisLabelCount = 2;
        this.lineWidth = 1.0f;
        this.lineCircleRadius = 3.3f;
        this.barWidth = 0.35f;
        this.radius = 0.0f;
        this.lineSelectIndex = 0;
        config();
    }
}
