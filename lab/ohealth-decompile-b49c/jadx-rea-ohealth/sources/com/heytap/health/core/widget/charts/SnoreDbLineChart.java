package com.heytap.health.core.widget.charts;

import android.R;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SnoreChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class SnoreDbLineChart extends ControllableOffsetCombinedChart implements IFillFormatter {
    private float barWidth;
    protected float circleRadius;
    protected int lineColor;
    protected float lineWidth;
    private YAxis rightAxis;
    protected boolean showYAxisStartLine;
    private XAxis xAxis;
    protected int xAxisLabelCount;
    private TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    private float xMinuteOffset;
    private double xStart;
    protected AxisValueFormatter yAxisValueFormatter;

    public SnoreDbLineChart(Context context) {
        super(context);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.circleRadius = 1.5f;
        this.lineWidth = 0.7f;
        this.barWidth = 0.6f;
        this.xMinuteOffset = 0.0f;
        config();
    }

    private void initXAxisFormatter() {
        this.xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SnoreDbLineChart.1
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
                SnoreDbLineChart snoreDbLineChart = SnoreDbLineChart.this;
                AxisValueFormatter axisValueFormatter = snoreDbLineChart.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, snoreDbLineChart.xStart + f) : super.getAxisLabel(f, axisBase);
            }
        });
    }

    private void initYAxisFormatter() {
        this.rightAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SnoreDbLineChart.2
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
                SnoreDbLineChart snoreDbLineChart = SnoreDbLineChart.this;
                boolean z = snoreDbLineChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = snoreDbLineChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
    }

    public void config() {
        this.mXAxis.setDrawGridLinesBehindData(false);
        this.lineColor = ContextCompat.getColor(getContext(), R.color.white);
        XAxis xAxis = getXAxis();
        this.xAxis = xAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        this.xAxis.setDrawLabels(true);
        this.xAxis.setDrawAxisLine(false);
        this.xAxis.setLabelCount(this.xAxisLabelCount);
        this.xAxis.setTextSize(10.0f);
        this.xAxis.setGridLineWidth(0.7f);
        this.xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        YAxis axisRight = getAxisRight();
        this.rightAxis = axisRight;
        axisRight.setDrawAxisLine(false);
        this.rightAxis.setDrawZeroLine(false);
        getAxisLeft().setEnabled(false);
        setScaleEnabled(false);
        setPinchZoom(false);
        setHighlightPerDragEnabled(false);
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        initXAxisFormatter();
        initYAxisFormatter();
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 35.0f, 0.0f);
        if (ml0.o(getContext())) {
            XAxis xAxis2 = this.xAxis;
            Context context = getContext();
            int i = R$color.lib_core_charts_grid_line_night;
            xAxis2.setGridColor(ContextCompat.getColor(context, i));
            XAxis xAxis3 = this.xAxis;
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_axis_label_night;
            xAxis3.setTextColor(ContextCompat.getColor(context2, i2));
            this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i));
            this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i2));
            return;
        }
        XAxis xAxis4 = this.xAxis;
        Context context3 = getContext();
        int i3 = R$color.lib_core_charts_grid_line;
        xAxis4.setGridColor(ContextCompat.getColor(context3, i3));
        XAxis xAxis5 = this.xAxis;
        Context context4 = getContext();
        int i4 = R$color.lib_core_charts_axis_label;
        xAxis5.setTextColor(ContextCompat.getColor(context4, i4));
        this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i3));
        this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i4));
    }

    @Override // com.github.mikephil.charting.formatter.IFillFormatter
    public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return getAxisRight().getAxisMinimum();
    }

    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public float getXMinuteOffset() {
        return this.xMinuteOffset;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new SnoreChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new HealthXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setBarWidth(float f) {
        this.barWidth = Math.min(Math.max(f, 0.0f), 1.0f);
        if (getBarData() != null) {
            getBarData().setBarWidth(f);
        }
    }

    public void setCandleWidth(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SnoreChartRenderer) {
            ((SnoreChartRenderer) dataRenderer).setBarWidth(f);
        }
    }

    public void setData(List<? extends TimeStampedData> list, List<? extends TimeStampedData> list2, List<? extends TimeStampedData> list3, @NonNull List<? extends TimeStampedData> list4) {
        if (bwa.a(list)) {
            clear();
            return;
        }
        float f = getAxisRight().mAxisMinimum;
        ArrayList arrayList = new ArrayList();
        for (TimeStampedData timeStampedData : list) {
            if (timeStampedData.getY() < f && timeStampedData.getY() != 0.0f) {
                timeStampedData.setY(f);
            }
            arrayList.add(new BarEntry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData.getY(), timeStampedData));
        }
        ArrayList arrayList2 = new ArrayList();
        if (!bwa.a(list2)) {
            for (TimeStampedData timeStampedData2 : list2) {
                if (timeStampedData2.getY() < f && timeStampedData2.getY() != 0.0f) {
                    timeStampedData2.setY(f);
                }
                arrayList2.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData2.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData2.getY(), timeStampedData2));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!bwa.a(list3)) {
            for (TimeStampedData timeStampedData3 : list3) {
                if (timeStampedData3.getY() < f && timeStampedData3.getY() != 0.0f) {
                    timeStampedData3.setY(f);
                }
                arrayList3.add(new Entry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData3.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData3.getY(), timeStampedData3));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (TimeStampedData timeStampedData4 : list4) {
            arrayList4.add(new CandleEntry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData4.getTimestamp()) - this.xStart) + this.xMinuteOffset), timeStampedData4.getY(), 0.0f, timeStampedData4.getY(), 0.0f, timeStampedData4));
        }
        setEntryList(arrayList, arrayList2, arrayList3, arrayList4);
        setDefaultBarWidthByTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDefaultBarWidthByTime() {
        if (getBarData() != null) {
            BarDataSet barDataSet = (BarDataSet) getBarData().getDataSetByIndex(0);
            if (Math.abs(((BarEntry) barDataSet.getEntryForIndex(barDataSet.getEntryCount() - 1)).getX() - ((BarEntry) barDataSet.getEntryForIndex(0)).getX()) <= 360.0f) {
                getBarData().setBarWidth(0.5f);
            } else {
                getBarData().setBarWidth(1.0f);
            }
        }
    }

    public void setEntryList(List<BarEntry> list, List<Entry> list2, List<Entry> list3, List<CandleEntry> list4) {
        LineDataSet lineDataSet;
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        BarDataSet barDataSet = new BarDataSet(list, "");
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.RIGHT;
        barDataSet.setAxisDependency(axisDependency);
        barDataSet.setColor(getContext().getColor(R$color.lib_core_charts_snore_bar_color));
        barDataSet.setDrawValues(false);
        LineDataSet lineDataSet2 = new LineDataSet(list2, "Health line chart data set");
        lineDataSet2.setAxisDependency(axisDependency);
        lineDataSet2.setDrawIcons(false);
        lineDataSet2.setDrawValues(false);
        lineDataSet2.setDrawHighlightIndicators(false);
        lineDataSet2.setDrawCircleHole(false);
        lineDataSet2.setDrawCircles(list2.size() == 1);
        float f = this.circleRadius;
        if (f > 0.0f) {
            lineDataSet2.setCircleRadius(f);
        }
        lineDataSet2.setCircleColor(this.lineColor);
        lineDataSet2.setLineWidth(this.lineWidth);
        LineDataSet.Mode mode = LineDataSet.Mode.HORIZONTAL_BEZIER;
        lineDataSet2.setMode(mode);
        lineDataSet2.setDrawFilled(true);
        lineDataSet2.setColor(this.lineColor);
        lineDataSet2.setFillColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_osa_bar_fill_color));
        lineDataSet2.setDrawFilled(true);
        CandleDataSet candleDataSet = null;
        if (bwa.a(list3)) {
            lineDataSet = null;
        } else {
            lineDataSet = new LineDataSet(list3, "");
            lineDataSet.setAxisDependency(axisDependency);
            lineDataSet.setDrawIcons(false);
            lineDataSet.setDrawValues(false);
            lineDataSet.setDrawHighlightIndicators(false);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setDrawCircles(list3.size() == 1);
            float f2 = this.circleRadius;
            if (f2 > 0.0f) {
                lineDataSet.setCircleRadius(f2);
            }
            lineDataSet.setCircleColor(this.lineColor);
            lineDataSet.setLineWidth(this.lineWidth);
            lineDataSet.setMode(mode);
            lineDataSet.setColor(this.lineColor);
            lineDataSet.setFillColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_value_marker_text_color));
            lineDataSet.setDrawFilled(true);
        }
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        if (list4 != null && list4.size() > 0) {
            candleDataSet = new CandleDataSet(list4, "");
            candleDataSet.setDrawValues(false);
            candleDataSet.setAxisDependency(axisDependency);
            candleDataSet.setDrawHighlightIndicators(false);
            candleDataSet.setHighlightEnabled(false);
            candleDataSet.setShowCandleBar(true);
            Context context = getContext();
            int i = R$color.lib_core_charts_snore_frg_bg;
            candleDataSet.setShadowColor(ContextCompat.getColor(context, i));
            candleDataSet.setShadowColorSameAsCandle(true);
            candleDataSet.setDecreasingColor(ContextCompat.getColor(getContext(), i));
            Paint.Style style = Paint.Style.FILL;
            candleDataSet.setDecreasingPaintStyle(style);
            candleDataSet.setIncreasingColor(ContextCompat.getColor(getContext(), i));
            candleDataSet.setIncreasingPaintStyle(style);
        }
        CombinedData combinedData = new CombinedData();
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(this.barWidth);
        combinedData.setData(barData);
        if (lineDataSet != null) {
            combinedData.setData(new LineData(lineDataSet2, lineDataSet));
        }
        if (candleDataSet != null) {
            combinedData.setData(new CandleData(candleDataSet));
        }
        setData(combinedData);
    }

    public void setForceGranularity(boolean z) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof HealthXAxisRenderer) {
            ((HealthXAxisRenderer) xAxisRenderer).setForceGranularity(z);
        }
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setGridLineEndPos(BaseYAxisRenderer.LinePosition linePosition, float f) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setLineEndPos(linePosition, f);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setLineEndPos(linePosition, f);
        }
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setGridLineStartPos(BaseYAxisRenderer.LinePosition linePosition, float f) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setLineStartPos(linePosition, f);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setLineStartPos(linePosition, f);
        }
    }

    public void setShowYAxisStartLine(boolean z) {
        this.showYAxisStartLine = z;
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer == null || !(yAxisRenderer instanceof LineCombinedChartYAxisRenderer)) {
            return;
        }
        ((LineCombinedChartYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(z);
    }

    public void setTimeXAxisMaximum(double d) {
        getXAxis().setAxisMaximum(((float) (d - this.xStart)) + this.xMinuteOffset);
        postInvalidate();
    }

    public void setTimeXAxisMinimum(double d) {
        this.xStart = d - AudioStats.AUDIO_AMPLITUDE_NONE;
        getXAxis().setAxisMinimum(this.xMinuteOffset);
        postInvalidate();
    }

    public void setXAxisTimeUnit(TimeUnit timeUnit) {
        this.xAxisTimeUnit = timeUnit;
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setXCutInterval(float f) {
        ((SnoreChartRenderer) getRenderer()).setXCutInterval(f);
    }

    public void setXMinuteOffset(float f) {
        this.xMinuteOffset = f;
    }

    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    public SnoreDbLineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.circleRadius = 1.5f;
        this.lineWidth = 0.7f;
        this.barWidth = 0.6f;
        this.xMinuteOffset = 0.0f;
        config();
    }

    public SnoreDbLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.circleRadius = 1.5f;
        this.lineWidth = 0.7f;
        this.barWidth = 0.6f;
        this.xMinuteOffset = 0.0f;
        config();
    }
}
