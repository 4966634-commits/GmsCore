package com.heytap.health.core.widget.charts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.SleepCombinedData;
import com.heytap.health.core.widget.charts.data.SleepDailyDataSet;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.BloodOxLineChartRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SleepCombinedChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes10.dex */
public class SleepCombinedChart extends ControllableOffsetCombinedChart implements IFillFormatter {
    public static final int LINE_DRAW_MODE_HEART_RATE = 1;
    public static final int LINE_DRAW_MODE_NULL = 0;
    public static final int LINE_DRAW_MODE_SPO2 = 2;
    public static final int SLEEP_ABNORMAL = 0;
    public static final int SLEEP_NORMAL = 1;
    private final String TAG;
    private int heartRateLineColor;
    private float heartRateLineWidth;
    private int lineDrawModel;
    private YAxis rightAxis;
    protected boolean showYAxisStartLine;
    private Map<Integer, Integer> sleepDrawModelMap;
    private List<GradientColor> sleepGradientColors;
    private float[] sleepYRangeArray;
    private int spo2LineColor;
    private float spo2LineWidth;
    private XAxis xAxis;
    protected int xAxisLabelCount;
    private TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    private double xStart;
    protected AxisValueFormatter yAxisValueFormatter;
    float[] yAxisValues;

    public SleepCombinedChart(Context context) {
        super(context);
        this.TAG = "SleepCombinedChart";
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        this.sleepYRangeArray = new float[8];
        this.xAxisLabelCount = 2;
        this.showYAxisStartLine = false;
        this.heartRateLineWidth = 1.5f;
        this.spo2LineWidth = 1.5f;
        this.lineDrawModel = 0;
        this.sleepDrawModelMap = new Hashtable();
        this.yAxisValues = new float[]{0.5f, 2.5f, 4.5f, 6.5f, 8.5f};
        config();
    }

    private void config() {
        setExtraTopOffset(54.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        XAxis xAxis = getXAxis();
        this.xAxis = xAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        this.xAxis.setDrawLabels(true);
        this.xAxis.setDrawAxisLine(false);
        this.xAxis.setDrawGridLines(true);
        this.xAxis.setLabelCount(this.xAxisLabelCount);
        this.xAxis.setTextSize(10.0f);
        this.xAxis.setGridLineWidth(0.7f);
        this.xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        YAxis axisRight = getAxisRight();
        this.rightAxis = axisRight;
        axisRight.setDrawAxisLine(false);
        this.rightAxis.setDrawZeroLine(false);
        this.rightAxis.setDrawGridLines(true);
        this.rightAxis.setDrawLabels(true);
        this.rightAxis.setLabelCount(5, true);
        this.rightAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        getAxisLeft().setEnabled(false);
        setScaleEnabled(false);
        setPinchZoom(false);
        setHighlightPerDragEnabled(false);
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        initXAxisFormatter();
        initYAxisFormatter();
        this.sleepDrawModelMap.put(1, 1);
        this.sleepDrawModelMap.put(2, 1);
        this.sleepDrawModelMap.put(3, 1);
        this.sleepDrawModelMap.put(4, 1);
        if (ml0.o(getContext())) {
            XAxis xAxis2 = this.xAxis;
            Context context = getContext();
            int i = R$color.lib_core_charts_axis_label_night;
            xAxis2.setTextColor(ContextCompat.getColor(context, i));
            XAxis xAxis3 = this.xAxis;
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_grid_line_night;
            xAxis3.setGridColor(ContextCompat.getColor(context2, i2));
            this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i2));
            this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i));
        } else {
            XAxis xAxis4 = this.xAxis;
            Context context3 = getContext();
            int i3 = R$color.lib_core_charts_axis_label;
            xAxis4.setTextColor(ContextCompat.getColor(context3, i3));
            XAxis xAxis5 = this.xAxis;
            Context context4 = getContext();
            int i4 = R$color.lib_core_charts_grid_line;
            xAxis5.setGridColor(ContextCompat.getColor(context4, i4));
            this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i4));
            this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i3));
        }
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SleepCombinedChartRenderer) {
            ((SleepCombinedChartRenderer) dataRenderer).getSleepDetailsChartRenderer().setSleepDrawModelMap(this.sleepDrawModelMap);
        }
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 34.0f, 0.0f);
    }

    private void initXAxisFormatter() {
        this.xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SleepCombinedChart.1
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
                SleepCombinedChart sleepCombinedChart = SleepCombinedChart.this;
                AxisValueFormatter axisValueFormatter = sleepCombinedChart.xAxisValueFormatter;
                if (axisValueFormatter != null) {
                    return axisValueFormatter.getAxisLabel(i, sleepCombinedChart.xStart + f);
                }
                double d = f;
                long unit = (long) (sleepCombinedChart.xAxisTimeUnit.getUnit() * d);
                if (SleepCombinedChart.this.getXStart() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    unit = (long) ((d + SleepCombinedChart.this.getXStart()) * SleepCombinedChart.this.xAxisTimeUnit.getUnit());
                }
                return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), new Date(unit)).toString();
            }
        });
    }

    private void initYAxisFormatter() {
        setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.lwi
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return d3d.e((int) d);
            }
        });
        this.rightAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SleepCombinedChart.2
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
                SleepCombinedChart sleepCombinedChart = SleepCombinedChart.this;
                boolean z = sleepCombinedChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = sleepCombinedChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(ValueAnimator valueAnimator) {
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(ValueAnimator valueAnimator) {
        postInvalidate();
    }

    private void setSleepCombinedDataParameter(SleepCombinedData sleepCombinedData) {
        SleepDailyDataSet sleepBarDataSet = sleepCombinedData.getSleepBarDataSet();
        sleepBarDataSet.setDrawValues(false);
        sleepBarDataSet.setHighlightEnabled(true);
        sleepBarDataSet.setHighLightAlpha(0);
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.RIGHT;
        sleepBarDataSet.setAxisDependency(axisDependency);
        sleepBarDataSet.setGradientColors(this.sleepGradientColors);
        if (ml0.o(getContext())) {
            Context context = getContext();
            int i = R$color.lib_core_charts_heart_rate_day_line_night;
            this.heartRateLineColor = ContextCompat.getColor(context, i);
            this.spo2LineColor = ContextCompat.getColor(getContext(), i);
        } else {
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_heart_rate_day_line;
            this.heartRateLineColor = ContextCompat.getColor(context2, i2);
            this.spo2LineColor = ContextCompat.getColor(getContext(), i2);
        }
        LineDataSet heartRateLineDataSet = sleepCombinedData.getHeartRateLineDataSet();
        heartRateLineDataSet.setDrawCircleHole(false);
        heartRateLineDataSet.setDrawCircles(false);
        heartRateLineDataSet.setDrawValues(false);
        heartRateLineDataSet.setDrawHighlightIndicators(false);
        heartRateLineDataSet.setColor(this.heartRateLineColor);
        heartRateLineDataSet.setLineWidth(this.heartRateLineWidth);
        heartRateLineDataSet.setDrawFilled(false);
        heartRateLineDataSet.setHighlightEnabled(false);
        heartRateLineDataSet.setAxisDependency(axisDependency);
        LineDataSet.Mode mode = LineDataSet.Mode.HORIZONTAL_BEZIER;
        heartRateLineDataSet.setMode(mode);
        LineDataSet spo2LineDataSet = sleepCombinedData.getSpo2LineDataSet();
        spo2LineDataSet.setMode(mode);
        spo2LineDataSet.setDrawCircleHole(false);
        spo2LineDataSet.setDrawCircles(false);
        spo2LineDataSet.setDrawValues(false);
        spo2LineDataSet.setDrawHighlightIndicators(false);
        spo2LineDataSet.setColor(this.spo2LineColor);
        spo2LineDataSet.setLineWidth(this.spo2LineWidth);
        spo2LineDataSet.setDrawFilled(false);
        spo2LineDataSet.setHighlightEnabled(false);
        spo2LineDataSet.setAxisDependency(axisDependency);
    }

    private void setXAxisMinAndMax(List<SleepUnitData> list) {
        SleepUnitData sleepUnitData = list.get(list.size() - 1);
        if (sleepUnitData.getDuration() > 0) {
            this.xAxis.setAxisMaximum((float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepUnitData.getTimestamp() + sleepUnitData.getDuration()) - getXStart()));
        } else {
            this.xAxis.setAxisMaximum((float) (this.xAxisTimeUnit.timeStampToUnitDouble(sleepUnitData.getTimestamp()) - getXStart()));
        }
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.WITH_X;
        setGridLineEndPos(linePosition, this.xAxis.mAxisMaximum);
        setGridLineStartPos(linePosition, this.xAxis.mAxisMinimum);
    }

    private void setYAxisMinAndMax(List<TimeStampedData> list, List<TimeStampedData> list2) {
        int i = this.lineDrawModel;
        if (i == 1) {
            if (bwa.a(list)) {
                this.yAxisValues = new float[]{40.0f, 120.0f};
            } else {
                float y = 0.0f;
                float y2 = 0.0f;
                for (TimeStampedData timeStampedData : list) {
                    if (timeStampedData.getY() > y2) {
                        y2 = timeStampedData.getY();
                    }
                    if (y == 0.0f || y > timeStampedData.getY()) {
                        y = timeStampedData.getY();
                    }
                }
                this.yAxisValues = new float[]{((int) (y / 20.0f)) * 20, (((int) (y2 / 20.0f)) * 20) + 20};
            }
            this.rightAxis.setDrawLabels(true);
        } else if (i == 2) {
            float y3 = 100.0f;
            if (!bwa.a(list2)) {
                for (TimeStampedData timeStampedData2 : list2) {
                    if (timeStampedData2.getY() < y3) {
                        y3 = timeStampedData2.getY();
                    }
                }
            }
            if (y3 >= 80.0f) {
                this.yAxisValues = new float[]{80.0f, 85.0f, 90.0f, 95.0f, 100.0f};
            } else {
                this.yAxisValues = new float[]{60.0f, 70.0f, 80.0f, 90.0f, 100.0f};
            }
            this.rightAxis.setDrawLabels(true);
        } else {
            this.rightAxis.setDrawLabels(false);
        }
        float[] fArr = this.yAxisValues;
        float f = fArr[0];
        float f2 = fArr[fArr.length - 1];
        f2b.c("SleepCombinedChart", "original minY:" + f + "/max:" + f2);
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3 / 2.0f;
        float f5 = f4 / 2.0f;
        float f6 = f4 / 4.0f;
        f2b.c("SleepCombinedChart", "halved:" + f3 + "/" + f4 + "/" + f5 + "/" + f6);
        for (int i2 = 0; i2 < 4; i2++) {
            float f7 = (i2 * f4) + f6 + f;
            float[] fArr2 = this.sleepYRangeArray;
            int i3 = i2 * 2;
            fArr2[i3] = f7;
            fArr2[i3 + 1] = f7 + f5;
        }
        for (int i4 = 0; i4 < this.sleepYRangeArray.length; i4++) {
            f2b.c("SleepCombinedChart", "sleepYRange:" + this.sleepYRangeArray[i4]);
        }
        this.rightAxis.setAxisMinimum(f);
        this.rightAxis.setAxisMaximum(f2);
    }

    public void animateSleep() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SleepCombinedChartRenderer) {
            ((SleepCombinedChartRenderer) dataRenderer).sleepAnimate();
        }
    }

    @Override // com.github.mikephil.charting.formatter.IFillFormatter
    public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return getAxisRight().getAxisMinimum();
    }

    public Map<Integer, Integer> getSleepDrawModelMap() {
        return this.sleepDrawModelMap;
    }

    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public double getXStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        this.mRenderer = new SleepCombinedChartRenderer(this, new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.mwi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$init$0(valueAnimator);
            }
        }), new CustomChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.nwi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.lambda$init$1(valueAnimator);
            }
        }), this.mViewPortHandler);
        this.mAxisRendererLeft = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        this.sleepGradientColors = new ArrayList();
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SleepCombinedChartRenderer) {
            BloodOxLineChartRenderer bloodOxLineChartRenderer = ((SleepCombinedChartRenderer) dataRenderer).getHeartRateSpo2LineChartRenderer().getBloodOxLineChartRenderer();
            if (ml0.o(getContext())) {
                bloodOxLineChartRenderer.setNormalGradientColor(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_start_color_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_end_color_night)));
                Context context = getContext();
                int i = R$color.lib_core_charts_blood_ox_candle_warn_start_color_night;
                bloodOxLineChartRenderer.setWarnGradientColor(new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(getContext(), i)));
                bloodOxLineChartRenderer.setUrgentGradientColor(new GradientColor(ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i)));
            } else {
                bloodOxLineChartRenderer.setNormalGradientColor(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_start_color_night), ContextCompat.getColor(getContext(), R$color.lib_core_charts_blood_ox_candle_normal_end_color_night)));
                Context context2 = getContext();
                int i2 = R$color.lib_core_charts_blood_ox_candle_warn_start_color_night;
                bloodOxLineChartRenderer.setWarnGradientColor(new GradientColor(ContextCompat.getColor(context2, i2), ContextCompat.getColor(getContext(), i2)));
                bloodOxLineChartRenderer.setUrgentGradientColor(new GradientColor(ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i2)));
            }
            this.sleepGradientColors.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_deep_sleep_end)));
            this.sleepGradientColors.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_light_sleep_end)));
            this.sleepGradientColors.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_rem_end_green)));
            this.sleepGradientColors.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_start), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_awake_end)));
            this.sleepGradientColors.add(new GradientColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_un_select_start_green), ContextCompat.getColor(getContext(), R$color.lib_core_charts_sleep_un_select_end_green)));
        }
    }

    public void setChartData(List<SleepUnitData> list, List<TimeStampedData> list2, List<TimeStampedData> list3) {
        if (bwa.a(list) || list2 == null || list3 == null) {
            clear();
            return;
        }
        f2b.c("SleepCombinedChart", "setChartData:" + list.size() + "/" + list2.size() + "/" + list3.size());
        this.xAxis.setAxisMinimum(0.0f);
        setXStart(this.xAxisTimeUnit.timeStampToUnitDouble(list.get(0).getTimestamp()));
        setXAxisMinAndMax(list);
        setYAxisMinAndMax(list2, list3);
        SleepCombinedData sleepCombinedData = new SleepCombinedData();
        sleepCombinedData.setSleepBarDataSet(list, this.xStart, this.xAxisTimeUnit, this.sleepYRangeArray);
        sleepCombinedData.setLineDataSet(list2, list3, this.xAxisTimeUnit, this.xStart);
        setSleepCombinedDataParameter(sleepCombinedData);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof SleepCombinedChartRenderer) {
            ((SleepCombinedChartRenderer) dataRenderer).setLineDrawModel(this.lineDrawModel);
        }
        setData((CombinedData) sleepCombinedData);
    }

    public void setLineDrawModel(int i) {
        this.lineDrawModel = i;
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setXStart(double d) {
        this.xStart = d;
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    @Override // com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.Chart
    public void setData(CombinedData combinedData) {
        super.setData(combinedData);
        invalidate();
    }

    public SleepCombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "SleepCombinedChart";
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        this.sleepYRangeArray = new float[8];
        this.xAxisLabelCount = 2;
        this.showYAxisStartLine = false;
        this.heartRateLineWidth = 1.5f;
        this.spo2LineWidth = 1.5f;
        this.lineDrawModel = 0;
        this.sleepDrawModelMap = new Hashtable();
        this.yAxisValues = new float[]{0.5f, 2.5f, 4.5f, 6.5f, 8.5f};
        config();
    }

    public SleepCombinedChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "SleepCombinedChart";
        this.xAxisTimeUnit = TimeUnit.MINUTE;
        this.sleepYRangeArray = new float[8];
        this.xAxisLabelCount = 2;
        this.showYAxisStartLine = false;
        this.heartRateLineWidth = 1.5f;
        this.spo2LineWidth = 1.5f;
        this.lineDrawModel = 0;
        this.sleepDrawModelMap = new Hashtable();
        this.yAxisValues = new float[]{0.5f, 2.5f, 4.5f, 6.5f, 8.5f};
        config();
    }
}
