package com.heytap.health.core.widget.charts;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepRoundChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class SleepBarChart extends HealthTimeXBarChart {
    private static final long DAY = 86400000;
    private static final long HOUR = 3600000;
    private static final float MAX_Y = 10.0f;
    private static final long MINUTE = 60000;
    private MutableLiveData<Boolean> mObservableChartData;
    private Style mStyle;
    private float radius;

    public enum Style {
        WEEK,
        MONTH,
        YEAR
    }

    public SleepBarChart(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$config$0(ValueAnimator valueAnimator) {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSleepData$1(List list, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            SleepBarData sleepBarData = (SleepBarData) list.get(i);
            arrayList.add(new BarEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepBarData.getTimestamp()) - this.xStart), new float[]{(float) ((sleepBarData.getDeepSleep() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getLightSleep() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getEyeMovement() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getAwake() * 1.0d) / 3600000.0d)}, sleepBarData));
        }
        addVar.onNext(arrayList);
        addVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSleepData$2(List list) throws Throwable {
        setSleepEntryData(list);
        MutableLiveData<Boolean> mutableLiveData = this.mObservableChartData;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        CustomChartAnimator customChartAnimator = new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.uui
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$config$0(valueAnimator);
            }
        });
        this.mAnimator = customChartAnimator;
        this.mRenderer = new SleepRoundChartRenderer(this, customChartAnimator, this.mViewPortHandler);
        setExtraTopOffset(55.0f);
        setHighlightFullBarEnabled(true);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setLabelCount(6);
        axisRight.setGranularity(2.0f);
        axisRight.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SleepBarChart.1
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
                SleepBarChart sleepBarChart = SleepBarChart.this;
                boolean z = sleepBarChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = sleepBarChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f * 3600000.0f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(true);
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroYLabel(false);
        axisRight.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
    }

    public MutableLiveData<Boolean> getObservableChartData() {
        if (this.mObservableChartData == null) {
            this.mObservableChartData = new MutableLiveData<>();
        }
        return this.mObservableChartData;
    }

    public Style getStyle() {
        return this.mStyle;
    }

    public double getXStart() {
        return this.xStart;
    }

    public void setChartData(List<SleepBarData> list) {
        setChartData(list, true);
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart
    public void setRadius(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            ((BaseBarChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(f));
        }
    }

    @SuppressLint({"CheckResult"})
    public void setSleepData(final List<SleepBarData> list) {
        if (list == null || list.isEmpty()) {
            clear();
        } else {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rui
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.lambda$setSleepData$1(list, addVar);
                }
            }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.sui
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.lambda$setSleepData$2((List) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.tui
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.o("setSleepData", "throwable : " + ((Throwable) obj).getMessage());
                }
            });
        }
    }

    public void setSleepEntryData(List<BarEntry> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(list), "Sleep Bar Chart");
        barDataSet.setDrawIcons(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_end)));
        arrayList.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_end)));
        arrayList.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_end_green)));
        arrayList.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_end_green)));
        barDataSet.setGradientColors(arrayList);
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightAlpha(0);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(barDataSet);
        BarData barData = new BarData(arrayList2);
        barData.setBarWidth(((HealthBarChart) this).barWidth);
        setData(barData);
        invalidate();
    }

    public void setStyle(@NonNull Style style) {
        this.mStyle = style;
        config();
    }

    public SleepBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setChartData(List<SleepBarData> list, boolean z) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            SleepBarData sleepBarData = list.get(i);
            arrayList.add(new BarEntry(z ? (float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepBarData.getTimestamp()) - this.xStart) : i, new float[]{(float) ((sleepBarData.getDeepSleep() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getLightSleep() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getEyeMovement() * 1.0d) / 3600000.0d), (float) ((sleepBarData.getAwake() * 1.0d) / 3600000.0d)}, sleepBarData));
        }
        setSleepEntryData(arrayList);
    }

    public SleepBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.radius = 33.3f;
        this.mStyle = Style.WEEK;
    }
}
