package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.heytap.health.core.widget.charts.data.SleepDailyDataSet;
import com.heytap.health.core.widget.charts.data.SleepDailyEntry;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepDailyChartRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepDailyXAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class SleepDailyChart extends HealthBarChart {
    private List<SleepUnitData> data;
    private SleepDailyDataSet set;
    private Style style;
    private AxisValueFormatter xAxisValueFormatter;
    private float xMinuteOffset;
    private double xStart;
    private float yAxisMaximum;

    public enum Style {
        STANDARD,
        MINI
    }

    public SleepDailyChart(Context context) {
        this(context, null);
    }

    private float getLowY(SleepUnitData sleepUnitData) {
        int type;
        if (sleepUnitData == null || this.style == Style.STANDARD || (type = sleepUnitData.getType()) == 1) {
            return 0.0f;
        }
        if (type == 2) {
            return 1.0f;
        }
        if (type != 3) {
            return type != 4 ? 4.0f : 3.0f;
        }
        return 2.0f;
    }

    private float getYValue(SleepUnitData sleepUnitData) {
        if (sleepUnitData == null) {
            return 0.0f;
        }
        if (this.style == Style.STANDARD) {
            return 90.0f;
        }
        int type = sleepUnitData.getType();
        if (type == 1) {
            return 1.0f;
        }
        if (type == 2) {
            return 2.0f;
        }
        if (type != 3) {
            return type != 4 ? 5.0f : 4.0f;
        }
        return 3.0f;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        Style style = this.style;
        Style style2 = Style.STANDARD;
        if (style == style2) {
            setExtraTopOffset(55.67f);
        } else {
            setExtraTopOffset(0.0f);
            setMinOffset(0.0f);
        }
        getAxisLeft().setEnabled(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setDrawGridLines(false);
        axisRight.setDrawLabels(false);
        axisRight.setAxisMinimum(0.0f);
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(false);
        if (this.style == style2) {
            xAxis.setDrawGridLines(true);
            xAxis.setDrawLabels(true);
            xAxis.setTextSize(10.0f);
            xAxis.setAvoidFirstLastClipping(true);
        } else {
            xAxis.setDrawLabels(false);
            xAxis.setDrawGridLines(false);
        }
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SleepDailyChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                super.getAxisLabel(f, axisBase);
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
                if (SleepDailyChart.this.xAxisValueFormatter != null) {
                    return SleepDailyChart.this.xAxisValueFormatter.getAxisLabel(i, f + SleepDailyChart.this.getXStart());
                }
                double d = f;
                long unit = (long) (SleepDailyChart.this.xAxisTimeUnit.getUnit() * d);
                if (SleepDailyChart.this.getXStart() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    unit = (long) ((d + SleepDailyChart.this.getXStart()) * SleepDailyChart.this.xAxisTimeUnit.getUnit());
                }
                return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), new Date(unit)).toString();
            }
        });
        customOffsetsEnabled(true, false, true, false);
        setOffsets(14.0f, 0.0f, 14.0f, 0.0f);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getHighestVisibleX() {
        return super.getHighestVisibleX();
    }

    public float getXMinuteOffset() {
        return this.xMinuteOffset;
    }

    public double getXStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new SleepDailyChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new SleepDailyXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        this.style = Style.STANDARD;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void moveToIndex(int i) {
        List<SleepUnitData> list = this.data;
        if (list == null || list.isEmpty() || i < 0 || i >= this.data.size()) {
            return;
        }
        moveViewToX((float) ((this.data.get(i).getTimestamp() / this.xAxisTimeUnit.getUnit()) - this.xStart));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setSelected(int i) {
        SleepDailyDataSet sleepDailyDataSet;
        List<SleepUnitData> list = this.data;
        if (list == null || list.isEmpty() || i < 0 || i >= this.data.size() || (sleepDailyDataSet = this.set) == null) {
            return;
        }
        highlightValue(((BarEntry) sleepDailyDataSet.getEntryForIndex(i)).getX(), 0);
    }

    public void setSleepData(List<SleepUnitData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            this.data = null;
            return;
        }
        this.data = list;
        ArrayList arrayList = new ArrayList();
        getXAxis().setAxisMinimum(this.xMinuteOffset + 0.0f);
        setXStart(this.xAxisTimeUnit.timeStampToUnitDouble(list.get(0).getTimestamp()));
        for (int i = 0; i < list.size(); i++) {
            SleepUnitData sleepUnitData = list.get(i);
            arrayList.add(new SleepDailyEntry((float) ((this.xAxisTimeUnit.timeStampToUnitDouble(sleepUnitData.getTimestamp()) - this.xStart) + this.xMinuteOffset), (float) (sleepUnitData.getDuration() / this.xAxisTimeUnit.getUnit()), getLowY(sleepUnitData), getYValue(sleepUnitData), sleepUnitData));
        }
        SleepDailyDataSet sleepDailyDataSet = new SleepDailyDataSet(arrayList, "Sleep daily chart");
        this.set = sleepDailyDataSet;
        sleepDailyDataSet.setDrawValues(false);
        this.set.setHighlightEnabled(true);
        this.set.setHighLightAlpha(0);
        this.set.setAxisDependency(YAxis.AxisDependency.RIGHT);
        ArrayList arrayList2 = new ArrayList();
        if (ml0.o(getContext())) {
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_start_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_end_night)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_start_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_end_night)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_start_green_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_end_green_night)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_start_green_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_end_green_night)));
        } else {
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_end)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_end)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_end_green)));
            arrayList2.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_end_green)));
        }
        this.set.setGradientColors(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.set);
        BarData barData = new BarData(arrayList3);
        SleepUnitData sleepUnitData2 = list.get(list.size() - 1);
        if (sleepUnitData2.getDuration() > 0) {
            getXAxis().setAxisMaximum(((float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepUnitData2.getTimestamp() + sleepUnitData2.getDuration()) - getXStart())) + this.xMinuteOffset);
        } else {
            getXAxis().setAxisMaximum(((float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepUnitData2.getTimestamp()) - getXStart())) + this.xMinuteOffset);
        }
        YAxis axisRight = getAxisRight();
        float yMax = this.yAxisMaximum;
        if (yMax <= 0.0f) {
            yMax = this.set.getYMax();
        }
        axisRight.setAxisMaximum(yMax);
        setData(barData);
        invalidate();
    }

    public void setStyle(@NonNull Style style) {
        this.style = style;
        config();
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setXMinuteOffset(float f) {
        this.xMinuteOffset = f;
    }

    public void setXStart(double d) {
        this.xStart = d;
    }

    public void setyMaximum(float f) {
        this.yAxisMaximum = f;
    }

    public SleepDailyChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SleepDailyChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.yAxisMaximum = 90.0f;
        this.xMinuteOffset = 0.0f;
        this.style = Style.STANDARD;
    }
}
