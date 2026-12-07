package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SnoreRoundChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class SnoreRoundChart extends HealthLineChart {
    private static final String TAG = "SnoreRoundChart";
    private List<SnoreLevelData> data;
    private List<GradientColor> gradientColors;
    protected int xAxisLabelCount;
    protected TimeUnit xAxisTimeUnit;
    private double xStart;
    protected int yAxisLabelCount;
    private float[] yAxisRange;

    public SnoreRoundChart(Context context) {
        this(context, null);
    }

    private float getChartY(int i) {
        float[] fArr = this.yAxisRange;
        if (i >= fArr.length || i < 0) {
            return -10.0f;
        }
        return fArr[i];
    }

    private int getColor(int i) {
        return i != 1 ? i != 2 ? i != 3 ? ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_normal) : ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_high) : ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_middle) : ContextCompat.getColor(getContext(), R$color.lib_core_charts_snore_low);
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void config() {
        float[] fArr = {0.5f, 1.5f, 2.5f, 3.5f};
        this.yAxisRange = fArr;
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SnoreRoundChartRenderer) {
            ((SnoreRoundChartRenderer) dataRenderer).setYAxisRange(fArr);
        }
        this.circleRadius = 13.0f;
        setExtraTopOffset(55.0f);
        setScaleEnabled(false);
        setPinchZoom(false);
        setDoubleTapToZoomEnabled(false);
        setHighlightPerDragEnabled(false);
        getLegend().setEnabled(false);
        getDescription().setEnabled(false);
        setUnbindEnabled(true);
        XAxis xAxis = getXAxis();
        xAxis.setDrawLabels(true);
        xAxis.setDrawAxisLine(false);
        xAxis.setLabelCount(this.xAxisLabelCount, true);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextSize(10.0f);
        xAxis.setGridLineWidth(0.7f);
        xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SnoreRoundChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                super.getAxisLabel(f, axisBase);
                int i = 0;
                while (true) {
                    float[] fArr2 = axisBase.mEntries;
                    if (i >= fArr2.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr2[i]) {
                        break;
                    }
                    i++;
                }
                SnoreRoundChart snoreRoundChart = SnoreRoundChart.this;
                AxisValueFormatter axisValueFormatter = snoreRoundChart.xAxisValueFormatter;
                if (axisValueFormatter != null) {
                    return axisValueFormatter.getAxisLabel(i, f + snoreRoundChart.getXStart());
                }
                double d = f;
                long unit = (long) (snoreRoundChart.xAxisTimeUnit.getUnit() * d);
                if (SnoreRoundChart.this.getXStart() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    unit = (long) ((d + SnoreRoundChart.this.getXStart()) * SnoreRoundChart.this.xAxisTimeUnit.getUnit());
                }
                return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), new Date(unit)).toString();
            }
        });
        getAxisLeft().setEnabled(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setGridLineWidth(0.7f);
        axisRight.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(true);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        axisRight.setDrawLabels(true);
        axisRight.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SnoreRoundChart.2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                AxisValueFormatter axisValueFormatter;
                int i = 0;
                while (true) {
                    float[] fArr2 = axisBase.mEntries;
                    if (i >= fArr2.length) {
                        i = -1;
                        break;
                    }
                    if (f == fArr2[i]) {
                        break;
                    }
                    i++;
                }
                SnoreRoundChart snoreRoundChart = SnoreRoundChart.this;
                boolean z = snoreRoundChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = snoreRoundChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        axisRight.setAxisMinimum(0.0f);
        axisRight.setAxisMaximum(4.0f);
        axisRight.setTextSize(10.0f);
        ArrayList arrayList = new ArrayList(4);
        this.gradientColors = arrayList;
        Context context = getContext();
        int i = R$color.lib_core_charts_snore_dim_normal;
        arrayList.add(new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(getContext(), i)));
        List<GradientColor> list = this.gradientColors;
        Context context2 = getContext();
        int i2 = R$color.lib_core_charts_snore_dim_low;
        list.add(new GradientColor(ContextCompat.getColor(context2, i2), ContextCompat.getColor(getContext(), i2)));
        List<GradientColor> list2 = this.gradientColors;
        Context context3 = getContext();
        int i3 = R$color.lib_core_charts_snore_dim_middle;
        list2.add(new GradientColor(ContextCompat.getColor(context3, i3), ContextCompat.getColor(getContext(), i3)));
        List<GradientColor> list3 = this.gradientColors;
        Context context4 = getContext();
        int i4 = R$color.lib_core_charts_snore_dim_high;
        list3.add(new GradientColor(ContextCompat.getColor(context4, i4), ContextCompat.getColor(getContext(), i4)));
        if (ml0.o(getContext())) {
            Context context5 = getContext();
            int i5 = R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context5, i5));
            Context context6 = getContext();
            int i6 = R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context6, i6));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i5));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i6));
        } else {
            Context context7 = getContext();
            int i7 = R$color.lib_core_charts_grid_line;
            xAxis.setGridColor(ContextCompat.getColor(context7, i7));
            Context context8 = getContext();
            int i8 = R$color.lib_core_charts_axis_label;
            xAxis.setTextColor(ContextCompat.getColor(context8, i8));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i7));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i8));
        }
        customOffsetsEnabled(true, false, true, false);
        setOffsets(16.0f, 0.0f, 16.0f, 0.0f);
    }

    public double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public double getLowestVisibleValueX() {
        return getLowestVisibleX() + this.xStart;
    }

    public double getXStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart, com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new SnoreRoundChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
    }

    public void moveToDataX(long j) {
        moveViewToX(((float) ((j / this.xAxisTimeUnit.getUnit()) - this.xStart)) - (getVisibleXOffset() / 2.0f));
    }

    public void moveToIndex(int i) {
        List<SnoreLevelData> list = this.data;
        if (list == null || list.isEmpty() || i < 0 || i >= this.data.size()) {
            return;
        }
        moveViewToX((float) ((this.data.get(i).getTimestamp() / this.xAxisTimeUnit.getUnit()) - this.xStart));
    }

    public void setDataSet(List<HealthSingleBarEntry> list) {
        LineDataSet lineDataSet = new LineDataSet(new ArrayList(list), "health bar data set");
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        List<GradientColor> list2 = this.gradientColors;
        if (list2 != null) {
            lineDataSet.setGradientColors(list2);
        }
        lineDataSet.setDrawHighlightIndicators(false);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawIcons(false);
        float f = this.circleRadius;
        if (f > 0.0f) {
            lineDataSet.setCircleRadius(f);
        }
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setDrawFilled(false);
        setData((SnoreRoundChart) new LineData(lineDataSet));
        invalidate();
    }

    public void setGridLinePos(float[] fArr) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setGridLinePos(fArr);
        }
    }

    public void setSnoreData(List<SnoreLevelData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            this.data = null;
            return;
        }
        this.data = list;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            SnoreLevelData snoreLevelData = list.get(i);
            arrayList.add(new HealthSingleBarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(snoreLevelData.getTimestamp()) - this.xStart), getChartY(snoreLevelData.getType()), snoreLevelData, getColor(snoreLevelData.getType()), null));
        }
        setDataSet(arrayList);
    }

    public void setUseDefaultLabelPosition(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer).setUseDefaultLabelPosition(z);
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthLineChart
    public void setVisibleXOffset(float f) {
        super.setVisibleXOffset(f);
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setBarWidth(f);
        }
    }

    public void setXAxisMaximum(double d) {
        getXAxis().setAxisMaximum((float) ((d + (getVisibleXOffset() / 2.0f)) - this.xStart));
        postInvalidate();
    }

    public void setXAxisMinimum(double d) {
        setXStart(d);
        getXAxis().setAxisMinimum(0.0f - (getVisibleXOffset() / 2.0f));
        postInvalidate();
    }

    public void setXStart(double d) {
        this.xStart = d;
    }

    public SnoreRoundChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SnoreRoundChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.yAxisLabelCount = 4;
        this.xAxisLabelCount = 7;
        this.xAxisTimeUnit = TimeUnit.DAY;
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        config();
    }
}
