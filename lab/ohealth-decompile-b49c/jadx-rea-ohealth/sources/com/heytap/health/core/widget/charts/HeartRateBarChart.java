package com.heytap.health.core.widget.charts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.data.HealthCandleDataSet;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.HealthTimeXAxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarChartAutoScrollTouchListener;
import com.heytap.health.core.widget.charts.renderer.HealthCandleStickChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.lib_chart.R$dimen;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class HeartRateBarChart extends HealthCandleStickChart {
    private static final long DAY = 86400000;
    private static final long HOUR = 3600000;
    private static final long MINUTE = 60000;
    private final String TAG;
    protected int barColor;
    protected GradientColor barGradientColor;
    protected List<Integer> colorList;
    private boolean compelLocationToEnd;
    private float mBarVisibleCount;
    private MutableLiveData<Boolean> mObservableChartData;
    private Style mStyle;
    private float radius;
    protected boolean showYAxisStartLine;
    protected int xAxisLabelCount;
    protected TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    protected double xStart;
    protected int yAxisLabelCount;
    protected AxisValueFormatter yAxisValueFormatter;

    /* renamed from: com.heytap.health.core.widget.charts.HeartRateBarChart$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style;

        static {
            int[] iArr = new int[Style.values().length];
            $SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style = iArr;
            try {
                iArr[Style.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[Style.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[Style.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class CombineList {
        private List<HealthCandleEntry> entries1;
        private List<HealthCandleEntry> entries2;

        public CombineList() {
        }

        public List<HealthCandleEntry> getEntries1() {
            return this.entries1;
        }

        public List<HealthCandleEntry> getEntries2() {
            return this.entries2;
        }

        public void setEntries1(List<HealthCandleEntry> list) {
            this.entries1 = list;
        }

        public void setEntries2(List<HealthCandleEntry> list) {
            this.entries2 = list;
        }
    }

    public enum Style {
        WEEK,
        MONTH,
        YEAR
    }

    public HeartRateBarChart(Context context) {
        this(context, null);
    }

    private int getBarSpaceRes() {
        int i = AnonymousClass3.$SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[this.mStyle.ordinal()];
        if (i == 1) {
            return R$dimen.lib_core_charts_heart_rate_day_bar_space;
        }
        if (i == 2) {
            return R$dimen.lib_core_charts_heart_rate_month_bar_space;
        }
        if (i == 3) {
            return R$dimen.lib_core_charts_heart_rate_year_bar_space;
        }
        throw new IllegalArgumentException();
    }

    private int getBarVisibleCount() {
        int i = AnonymousClass3.$SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[this.mStyle.ordinal()];
        if (i == 1) {
            return 7;
        }
        if (i == 2) {
            return 31;
        }
        if (i == 3) {
            return 12;
        }
        throw new IllegalArgumentException();
    }

    private int getBarWidthRes() {
        int i = AnonymousClass3.$SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[this.mStyle.ordinal()];
        if (i == 1) {
            return R$dimen.lib_core_charts_heart_rate_day_bar_width;
        }
        if (i == 2) {
            return R$dimen.lib_core_charts_heart_rate_month_bar_width;
        }
        if (i == 3) {
            return R$dimen.lib_core_charts_heart_rate_year_bar_width;
        }
        throw new IllegalArgumentException();
    }

    private HealthTimeXAxisValueFormatter.Style getXAxisStyle() {
        int i = AnonymousClass3.$SwitchMap$com$heytap$health$core$widget$charts$HeartRateBarChart$Style[this.mStyle.ordinal()];
        if (i == 1) {
            return HealthTimeXAxisValueFormatter.Style.WEEK;
        }
        if (i == 2) {
            return HealthTimeXAxisValueFormatter.Style.MONTH;
        }
        if (i == 3) {
            return HealthTimeXAxisValueFormatter.Style.YEAR;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeartRateData$0(List list, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            HeartRateData heartRateData = (HeartRateData) list.get(i);
            arrayList.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(heartRateData.getTimestamp()) - this.xStart), Math.min(heartRateData.getMinimum(), heartRateData.getMaximum()), Math.max(heartRateData.getMinimum(), heartRateData.getMaximum()), heartRateData));
        }
        addVar.onNext(arrayList);
        addVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeartRateData$1(List list) throws Throwable {
        setEntryList(list);
        MutableLiveData<Boolean> mutableLiveData = this.mObservableChartData;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        } else {
            f2b.o("HeartRateBarChart", "setHeartRateData mObservableChartData is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeartRateData$3(List list, List list2, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            HeartRateData heartRateData = (HeartRateData) list.get(i);
            arrayList.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(heartRateData.getTimestamp()) - this.xStart), Math.min(heartRateData.getMinimum(), heartRateData.getMaximum()), Math.max(heartRateData.getMinimum(), heartRateData.getMaximum()), heartRateData));
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            HeartRateData heartRateData2 = (HeartRateData) list2.get(i2);
            arrayList2.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(heartRateData2.getTimestamp()) - this.xStart), Math.min(heartRateData2.getMinimum(), heartRateData2.getMaximum()), Math.max(heartRateData2.getMinimum(), heartRateData2.getMaximum()), heartRateData2));
        }
        CombineList combineList = new CombineList();
        combineList.setEntries1(arrayList);
        combineList.setEntries2(arrayList2);
        addVar.onNext(combineList);
        addVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHeartRateData$4(CombineList combineList) throws Throwable {
        setEntryList(combineList.entries1, combineList.entries2);
        MutableLiveData<Boolean> mutableLiveData = this.mObservableChartData;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        } else {
            f2b.o("HeartRateBarChart", "setHeartRateData mObservableChartData is null");
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthCandleStickChart
    public void config() {
        super.config();
        if (ml0.o(getContext())) {
            this.barGradientColor = new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_start_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_end_night));
        } else {
            this.barGradientColor = new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_end));
        }
        setExtraTopOffset(54.0f);
        setHighlightPerDragEnabled(true);
        getAxisLeft().setEnabled(false);
        XAxis xAxis = getXAxis();
        xAxis.setDrawLabels(true);
        xAxis.setDrawAxisLine(false);
        xAxis.setLabelCount(this.xAxisLabelCount);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextSize(10.0f);
        xAxis.setGridLineWidth(0.7f);
        xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HeartRateBarChart.1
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
                HeartRateBarChart heartRateBarChart = HeartRateBarChart.this;
                AxisValueFormatter axisValueFormatter = heartRateBarChart.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, f + heartRateBarChart.xStart) : super.getAxisLabel((float) (f + heartRateBarChart.xStart), axisBase);
            }
        });
        getAxisLeft().setEnabled(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(false);
        axisRight.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HeartRateBarChart.2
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
                HeartRateBarChart heartRateBarChart = HeartRateBarChart.this;
                boolean z = heartRateBarChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = heartRateBarChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        axisRight.setGridLineWidth(0.7f);
        axisRight.setTextSize(10.0f);
        if (ml0.o(getContext())) {
            Context context = getContext();
            int i = R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context, i));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i));
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context2, i2));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i2));
        } else {
            Context context3 = getContext();
            int i3 = R$color.lib_core_charts_axis_label;
            xAxis.setTextColor(ContextCompat.getColor(context3, i3));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i3));
            Context context4 = getContext();
            int i4 = R$color.lib_core_charts_grid_line;
            xAxis.setGridColor(ContextCompat.getColor(context4, i4));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i4));
        }
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 35.0f, 0.0f);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCandleChart
    public float getBarWidth() {
        return ((HealthCandleStickChart) this).barWidth;
    }

    public float getDataX(double d) {
        return (float) (d - this.xStart);
    }

    public long getHighestVisibleTime() {
        return (long) (((getHighestVisibleX() + this.xStart) - getBarWidth()) * this.xAxisTimeUnit.getUnit());
    }

    public double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public LocalDateTime getLowestVisibleDate() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(getLowestVisibleTime()), ZoneId.systemDefault());
    }

    public long getLowestVisibleTime() {
        return (long) ((getLowestVisibleX() + this.xStart + getBarWidth()) * this.xAxisTimeUnit.getUnit());
    }

    public double getLowestVisibleValueX() {
        return getLowestVisibleX() + this.xStart;
    }

    public MutableLiveData<Boolean> getObservableChartData() {
        if (this.mObservableChartData == null) {
            this.mObservableChartData = new MutableLiveData<>();
        }
        return this.mObservableChartData;
    }

    public float getRadius() {
        return this.radius;
    }

    public Style getStyle() {
        return this.mStyle;
    }

    public double getXAxisOffset() {
        return this.xStart;
    }

    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public AxisValueFormatter getXAxisValueFormatter() {
        return this.xAxisValueFormatter;
    }

    public AxisValueFormatter getYAxisValueFormatter() {
        return this.yAxisValueFormatter;
    }

    public double getxStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.HealthCandleStickChart, com.heytap.health.core.widget.charts.ControllableOffsetCandleChart, com.github.mikephil.charting.charts.CandleStickChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        ((HealthYAxisRenderer) this.mAxisRendererRight).setGridLineWidthByPercent(0.922f);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setGridLineWidthByPercent(0.922f);
        setOnTouchListener((ChartTouchListener) new HealthBarChartAutoScrollTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
    }

    public boolean isCompelLocationToEnd() {
        return this.compelLocationToEnd;
    }

    public void moveToDataX(double d) {
        super.moveViewToX(((float) (d - this.xStart)) + (getBarWidth() / 2.0f));
    }

    public void moveToDataXAnimated(double d, float f, YAxis.AxisDependency axisDependency, long j) {
        super.moveViewToAnimated((float) (d - this.xStart), f, axisDependency, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarColor(int i) {
        if (this.barColor == i) {
            return;
        }
        this.barColor = i;
        CandleData candleData = (CandleData) getData();
        if (candleData == null || candleData.getDataSetCount() < 1) {
            return;
        }
        for (T t : candleData.getDataSets()) {
            if (t instanceof HealthCandleDataSet) {
                HealthCandleDataSet healthCandleDataSet = (HealthCandleDataSet) t;
                healthCandleDataSet.setColor(i);
                healthCandleDataSet.setIncreasingColor(i);
            }
        }
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarColorList(List<Integer> list) {
        this.colorList = list;
        CandleData candleData = (CandleData) getData();
        if (candleData == null || candleData.getDataSetCount() < 1 || bwa.a(list)) {
            return;
        }
        if (list.size() < candleData.getDataSetCount()) {
            int dataSetCount = candleData.getDataSetCount() - list.size();
            Integer num = list.get(list.size() - 1);
            num.intValue();
            for (int i = 0; i < dataSetCount; i++) {
                list.add(num);
            }
        }
        for (int i2 = 0; i2 < candleData.getDataSetCount(); i2++) {
            CandleDataSet candleDataSet = (CandleDataSet) candleData.getDataSetByIndex(i2);
            if (candleDataSet instanceof HealthCandleDataSet) {
                HealthCandleDataSet healthCandleDataSet = (HealthCandleDataSet) candleDataSet;
                healthCandleDataSet.setColor(list.get(i2).intValue());
                healthCandleDataSet.setIncreasingColor(list.get(i2).intValue());
            }
        }
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarGradientColor(GradientColor gradientColor) {
        this.barGradientColor = gradientColor;
        CandleData candleData = (CandleData) getData();
        if (candleData == null || candleData.getDataSetCount() < 1) {
            return;
        }
        if (gradientColor != null) {
            for (T t : candleData.getDataSets()) {
                if (t instanceof HealthCandleDataSet) {
                    ((HealthCandleDataSet) t).setGradientColor(gradientColor.getStartColor(), gradientColor.getEndColor());
                }
            }
        } else {
            for (T t2 : candleData.getDataSets()) {
                if (t2 instanceof HealthCandleDataSet) {
                    ((HealthCandleDataSet) t2).setGradientColors(null);
                }
            }
        }
        postInvalidate();
    }

    public void setBarMinHeight(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthCandleStickChartRenderer) {
            ((HealthCandleStickChartRenderer) dataRenderer).setBarMinHeight(f);
        }
    }

    public void setColorEntryList(List<HealthCandleEntry> list, List<Integer> list2) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        HealthCandleDataSet healthCandleDataSet = new HealthCandleDataSet(new ArrayList(list), "Heart Rate");
        setDataSetCommonAttr(healthCandleDataSet);
        CandleData candleData = new CandleData(healthCandleDataSet);
        healthCandleDataSet.setIncreasingColor(ColorTemplate.COLOR_NONE);
        healthCandleDataSet.setColors(list2);
        setData(candleData);
        invalidate();
    }

    public void setCompelLocationToEnd(boolean z) {
        this.compelLocationToEnd = z;
    }

    public void setDataSetCommonAttr(CandleDataSet candleDataSet) {
        candleDataSet.setDrawIcons(false);
        candleDataSet.setDrawValues(false);
        candleDataSet.setDrawHighlightIndicators(false);
        candleDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        candleDataSet.setShowCandleBar(false);
        candleDataSet.setShadowColorSameAsCandle(true);
        candleDataSet.setBarSpace(1.0f - ((HealthCandleStickChart) this).barWidth);
        Paint.Style style = Paint.Style.FILL;
        candleDataSet.setIncreasingPaintStyle(style);
        candleDataSet.setDecreasingPaintStyle(style);
    }

    public void setEntryList(List<HealthCandleEntry> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        HealthCandleDataSet healthCandleDataSet = new HealthCandleDataSet(new ArrayList(list), "Heart Rate");
        setDataSetCommonAttr(healthCandleDataSet);
        CandleData candleData = new CandleData(healthCandleDataSet);
        healthCandleDataSet.setColor(this.barColor);
        GradientColor gradientColor = this.barGradientColor;
        if (gradientColor != null) {
            healthCandleDataSet.setGradientColor(gradientColor.getStartColor(), this.barGradientColor.getEndColor());
        }
        healthCandleDataSet.setIncreasingColor(this.barColor);
        setData(candleData);
        invalidate();
    }

    public void setForceCandleHeightBiggerThanWidth(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthCandleStickChartRenderer) {
            ((HealthCandleStickChartRenderer) dataRenderer).setForceCandleHeightBiggerThanWidth(z);
        }
    }

    @SuppressLint({"CheckResult"})
    public void setHeartRateData(final List<HeartRateData> list) {
        if (list == null || list.isEmpty()) {
            clear();
        } else {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.b29
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.lambda$setHeartRateData$0(list, addVar);
                }
            }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.c29
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.lambda$setHeartRateData$1((List) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.d29
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.o("setSleepData", "throwable : " + ((Throwable) obj).getMessage());
                }
            });
        }
    }

    public void setHeartRateData2(List<? extends HeartRateData> list, List<? extends HeartRateData> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new HealthCandleEntry(i, list.get(i).getMinimum(), list.get(i).getMaximum(), list.get(i)));
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            arrayList2.add(new HealthCandleEntry(i2, list2.get(i2).getMinimum(), list2.get(i2).getMaximum(), list2.get(i2)));
        }
        setEntryList(arrayList, arrayList2);
    }

    public void setHeartRateDataForActivityFrequency(List<HeartRateData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            HeartRateData heartRateData = list.get(i);
            arrayList.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(heartRateData.getTimestamp()) - this.xStart), Math.min(heartRateData.getMinimum(), heartRateData.getMaximum()), Math.max(heartRateData.getMinimum(), heartRateData.getMaximum()), heartRateData));
        }
        setEntryList(arrayList);
    }

    public void setRadius(float f) {
        this.radius = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShowYAxisEndLine(boolean z) {
        CandleData candleData = (CandleData) getData();
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawTopGridLine(z);
        if (candleData == null || candleData.getDataSetCount() < 1) {
            return;
        }
        postInvalidate();
    }

    public void setShowYAxisStartLine(boolean z) {
        if (this.showYAxisStartLine == z) {
            return;
        }
        this.showYAxisStartLine = z;
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(z);
        postInvalidate();
    }

    public void setStyle(Style style) {
        this.mStyle = style;
        config();
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float f, float f2) {
        super.setVisibleXRange(f + getBarWidth(), f2 + getBarWidth());
    }

    public void setXAxisLabelCount(int i) {
        if (this.xAxisLabelCount == i) {
            return;
        }
        this.xAxisLabelCount = i;
        getXAxis().setLabelCount(i);
        postInvalidate();
    }

    public void setXAxisMaximum(double d) {
        getXAxis().setAxisMaximum(((float) (d - this.xStart)) + (getBarWidth() / 2.0f));
        postInvalidate();
    }

    public void setXAxisMinimum(double d) {
        this.xStart = d - AudioStats.AUDIO_AMPLITUDE_NONE;
        getXAxis().setAxisMinimum(0.0f - (getBarWidth() / 2.0f));
        postInvalidate();
    }

    public void setXAxisTimeUnit(@NonNull TimeUnit timeUnit) {
        this.xAxisTimeUnit = timeUnit;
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
        postInvalidate();
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
        postInvalidate();
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    public HeartRateBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void moveToDataX(double d, float f, YAxis.AxisDependency axisDependency) {
        super.moveViewTo((float) (d - this.xStart), f, axisDependency);
    }

    public HeartRateBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "HeartRateBarChart";
        this.yAxisLabelCount = 2;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.compelLocationToEnd = false;
        this.xStart = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.colorList = new ArrayList();
        this.mStyle = Style.WEEK;
        this.mBarVisibleCount = 7.0f;
        this.radius = 5.0f;
    }

    @SuppressLint({"CheckResult"})
    public void setHeartRateData(final List<? extends HeartRateData> list, final List<? extends HeartRateData> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.e29
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.lambda$setHeartRateData$3(list, list2, addVar);
                }
            }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.f29
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.lambda$setHeartRateData$4((HeartRateBarChart.CombineList) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.g29
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.o("setSleepData", "throwable : " + ((Throwable) obj).getMessage());
                }
            });
        } else {
            clear();
        }
    }

    public void setEntryList(List<HealthCandleEntry> list, List<HealthCandleEntry> list2) {
        if (list != null && !list2.isEmpty()) {
            HealthCandleDataSet healthCandleDataSet = new HealthCandleDataSet(new ArrayList(list), "");
            HealthCandleDataSet healthCandleDataSet2 = new HealthCandleDataSet(new ArrayList(list2), "");
            setDataSetCommonAttr(healthCandleDataSet);
            setDataSetCommonAttr(healthCandleDataSet2);
            CandleData candleData = new CandleData(healthCandleDataSet);
            candleData.addDataSet(healthCandleDataSet2);
            setData(candleData);
            if (!bwa.a(this.colorList)) {
                setBarColorList(this.colorList);
            }
            invalidate();
            return;
        }
        clear();
    }
}
