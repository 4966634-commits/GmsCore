package com.heytap.health.core.widget.charts;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.util.AttributeSet;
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
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.SleepDailyDataSet;
import com.heytap.health.core.widget.charts.data.SleepDailyEntry;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepDailyXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepDetailsChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class SleepDetailsChart extends HealthBarChart {
    private CustomChartAnimator animator;
    private List<SleepUnitData> data;
    private ObjectAnimator objectAnimator;
    private SleepDailyDataSet set;
    private AxisValueFormatter xAxisValueFormatter;
    private float xMinuteOffset;
    private double xStart;

    public SleepDetailsChart(Context context) {
        this(context, null);
    }

    private float getLowY(SleepUnitData sleepUnitData) {
        if (sleepUnitData == null) {
            return 0.0f;
        }
        int type = sleepUnitData.getType();
        if (type == 1) {
            return 1.0f;
        }
        if (type == 2) {
            return 3.0f;
        }
        if (type != 3) {
            return type != 4 ? 0.0f : 7.0f;
        }
        return 5.0f;
    }

    private float getYValue(SleepUnitData sleepUnitData) {
        if (sleepUnitData == null) {
            return 1.0f;
        }
        int type = sleepUnitData.getType();
        if (type == 1) {
            return 2.0f;
        }
        if (type == 2) {
            return 4.0f;
        }
        if (type != 3) {
            return type != 4 ? 1.0f : 8.0f;
        }
        return 6.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(ValueAnimator valueAnimator) {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1() {
        if (hasData() && !isAnimating() && getVisibility() == 0) {
            this.objectAnimator = this.animator.animateY2(500);
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        setExtraTopOffset(55.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        getAxisLeft().setEnabled(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setDrawGridLines(true);
        axisRight.setDrawLabels(false);
        axisRight.setAxisMinimum(0.5f);
        axisRight.setAxisMaximum(8.5f);
        axisRight.setLabelCount(5, true);
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(true);
        axisRight.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(true);
        xAxis.setDrawLabels(true);
        xAxis.setTextSize(10.0f);
        xAxis.setAvoidFirstLastClipping(true);
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SleepDetailsChart.1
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
                if (SleepDetailsChart.this.xAxisValueFormatter != null) {
                    return SleepDetailsChart.this.xAxisValueFormatter.getAxisLabel(i, f + SleepDetailsChart.this.getXStart());
                }
                double d = f;
                long unit = (long) (SleepDetailsChart.this.xAxisTimeUnit.getUnit() * d);
                if (SleepDetailsChart.this.getXStart() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    unit = (long) ((d + SleepDetailsChart.this.getXStart()) * SleepDetailsChart.this.xAxisTimeUnit.getUnit());
                }
                return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), new Date(unit)).toString();
            }
        });
        setBarWidth(0.0f);
        customOffsetsEnabled(true, false, true, true);
        setOffsets(0.0f, 0.0f, 0.0f, 0.0f);
        setHighlightPerTapEnabled(true);
        setHighlightPerDragEnabled(false);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getHighestVisibleX() {
        return super.getHighestVisibleX();
    }

    public float getPhaseY() {
        return this.animator.getPhaseY();
    }

    public float getXMinuteOffset() {
        return this.xMinuteOffset;
    }

    public double getXStart() {
        return this.xStart;
    }

    public boolean hasData() {
        List<SleepUnitData> list = this.data;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        CustomChartAnimator customChartAnimator = new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.c3j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$init$0(valueAnimator);
            }
        });
        this.animator = customChartAnimator;
        this.mRenderer = new SleepDetailsChartRenderer(this, customChartAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new SleepDailyXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        ((SleepDetailsChartRenderer) this.mRenderer).setLineColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_day_middle_bar_night));
    }

    public boolean isAnimating() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void moveToIndex(int i) {
        List<SleepUnitData> list = this.data;
        if (list == null || list.isEmpty() || i < 0 || i >= this.data.size()) {
            return;
        }
        moveViewToX((float) ((this.data.get(i).getTimestamp() / this.xAxisTimeUnit.getUnit()) - this.xStart));
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart
    public void reset() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.animator.setPhaseY(0.0f);
        invalidate();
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
        getXAxis().setAxisMinimum(this.xMinuteOffset + 0.0f);
        setXStart(this.xAxisTimeUnit.timeStampToUnitDouble(list.get(0).getTimestamp()));
        this.data = list;
        ArrayList arrayList = new ArrayList();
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
        this.animator.setPhaseY(0.0f);
        setData(barData);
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

    public void show() {
        if (hasData() && !isAnimating()) {
            if (getVisibility() != 0 || getParent() == null) {
                post(new Runnable() { // from class: com.oplus.aiunit.vision.b3j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.lambda$show$1();
                    }
                });
            } else {
                this.objectAnimator = this.animator.animateY2(500);
            }
        }
    }

    public SleepDetailsChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SleepDetailsChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.xMinuteOffset = 0.0f;
    }
}
