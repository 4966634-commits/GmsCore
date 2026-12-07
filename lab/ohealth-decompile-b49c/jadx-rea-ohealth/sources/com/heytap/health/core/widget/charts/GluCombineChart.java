package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HealthLineCandleCombinedData;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 \u008b\u00012\u00020\u0001:\u0002\u008b\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010?\u001a\u00020@H\u0014J\b\u0010A\u001a\u00020@H\u0002J\b\u0010B\u001a\u00020@H\u0002J\b\u0010C\u001a\u00020@H\u0002J\u000e\u0010D\u001a\u00020@2\u0006\u0010E\u001a\u00020FJ\u000e\u0010G\u001a\u00020@2\u0006\u0010E\u001a\u00020FJ\u000e\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\rJ\u000e\u0010J\u001a\u00020@2\u0006\u0010K\u001a\u00020\rJ\u0018\u0010L\u001a\u00020@2\u0006\u0010M\u001a\u0002002\u0006\u0010N\u001a\u000200H\u0016J\u001e\u0010O\u001a\u00020@2\u0006\u0010P\u001a\u0002002\u0006\u0010Q\u001a\u00020\n2\u0006\u0010R\u001a\u000200J\u000e\u0010S\u001a\u00020@2\u0006\u0010T\u001a\u000200J\u000e\u0010U\u001a\u00020@2\u0006\u0010/\u001a\u000200J\u0016\u0010V\u001a\u00020@2\u0006\u00108\u001a\u00020!2\u0006\u0010;\u001a\u00020!J\u0010\u0010W\u001a\u00020@2\u0006\u0010X\u001a\u00020!H\u0002J\u0010\u0010Y\u001a\u00020@2\u0006\u0010X\u001a\u00020!H\u0002J\"\u0010Z\u001a\u00020@2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\\J*\u0010Z\u001a\u00020@2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\\2\u0006\u0010`\u001a\u00020!J0\u0010Z\u001a\u00020@2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\\J8\u0010Z\u001a\u00020@2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\\2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\\2\u0006\u0010`\u001a\u00020!J\u001e\u0010b\u001a\u00020c2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010`\u001a\u00020!H\u0002J\u001e\u0010d\u001a\u00020e2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\\2\u0006\u0010`\u001a\u00020!H\u0002J\u000e\u0010f\u001a\u00020@2\u0006\u0010g\u001a\u00020!J\u000e\u0010h\u001a\u00020@2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010i\u001a\u00020@2\u0006\u0010\u001f\u001a\u00020\u001eJ\u000e\u0010j\u001a\u00020@2\u0006\u0010k\u001a\u00020\rJ\u000e\u0010l\u001a\u00020@2\u0006\u0010m\u001a\u00020nJ\u000e\u0010o\u001a\u00020@2\u0006\u0010p\u001a\u00020!J\u0006\u0010q\u001a\u00020\rJ\u0006\u0010r\u001a\u00020\rJ\u0006\u0010s\u001a\u00020\rJ\u000e\u0010t\u001a\u00020@2\u0006\u0010u\u001a\u00020!J\u0006\u0010v\u001a\u00020@J\u000e\u0010w\u001a\u00020@2\u0006\u0010x\u001a\u00020!J\u0010\u0010y\u001a\u00020@2\b\u0010z\u001a\u0004\u0018\u00010{J\u0006\u0010|\u001a\u00020FJ\u0006\u0010}\u001a\u00020~J\u0018\u0010\u007f\u001a\u00020@2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0081\u0001\u001a\u000200J\u0007\u0010\u0082\u0001\u001a\u00020@J\u0007\u0010\u0083\u0001\u001a\u00020@J\u0007\u0010\u0084\u0001\u001a\u000200J\u0010\u0010\u0085\u0001\u001a\u00020@2\u0007\u0010\u0086\u0001\u001a\u000200J\u0010\u0010\u0087\u0001\u001a\u00020@2\u0007\u0010\u0088\u0001\u001a\u00020!J\u0010\u0010\u0089\u0001\u001a\u00020@2\u0007\u0010\u008a\u0001\u001a\u000200R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010)\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001a\u0010,\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001a\u00108\u001a\u00020!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u000e\u0010;\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001c¨\u0006\u008c\u0001"}, d2 = {"Lcom/heytap/health/core/widget/charts/GluCombineChart;", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xStart", "", "getXStart", "()D", "setXStart", "(D)V", "xAxisTimeUnit", "Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "getXAxisTimeUnit", "()Lcom/heytap/health/core/widget/charts/data/TimeUnit;", "setXAxisTimeUnit", "(Lcom/heytap/health/core/widget/charts/data/TimeUnit;)V", "xAxisLabelCount", "getXAxisLabelCount", "()I", "setXAxisLabelCount", "(I)V", "xAxisValueFormatter", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "yAxisValueFormatter", "showYAxisStartLine", "", "getShowYAxisStartLine", "()Z", "setShowYAxisStartLine", "(Z)V", "lineColor", "getLineColor", "setLineColor", "lineColor2", "getLineColor2", "setLineColor2", "barColor", "getBarColor", "setBarColor", "extraXAxisSpace", "", "getExtraXAxisSpace", "()F", "setExtraXAxisSpace", "(F)V", "lineStrokeWidth", "getLineStrokeWidth", "setLineStrokeWidth", "lineMode", "getLineMode", "setLineMode", "candleMode", "selectedIndex", "getSelectedIndex", "setSelectedIndex", "init", "", DBTableConstants.BreathRateTable.CONFIG, "initXAxisFormatter", "initYAxisFormatter", "setTimeXAxisMinimum", "timestamp", "", "setTimeXAxisMaximum", "setXAxisMinimum", "xMinimum", "setXAxisMaximum", "xMaximum", "setVisibleXRange", "minXRange", "maxXRange", "setBarSpace", "visibleRange", "barNum", "barSpace", "setBarWidth2", "barWidth2", "setExtraXAxis", "setDrawMode", "setLineHighLightEnabled", "enabled", "setCandleHighlightEnabled", "setEntryData", "lineData", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "candleData", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "xValueIsTime", "lineData2", "buildLineDataSet", "Lcom/github/mikephil/charting/data/LineDataSet;", "buildCandleDataSet", "Lcom/github/mikephil/charting/data/CandleDataSet;", "setDrawZeroGridLine", "drawZeroGridLine", "setXAxisValueFormatter", "setYAxisValueFormatter", "moveToDataX", "xValue", "setGridLinePos", CityBean.POS, "", "setForceStartEndValue", "forceStartEndValue", "getLowestVisibleValueX", "getHighestVisibleValueX", "getXAxisOffset", "setSectionDraw", "sectionDraw", "resetMaskColor", "setNeedChangeMonthBar", "needChangeMonthBar", "setBarChartCompleteGradientColor", "completeGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "getLowestVisibleTime", "getLowestVisibleDate", "Ljava/time/LocalDateTime;", "setThreshold", "heightNumber", "lowNumber", "animateShow", "animateReset", "getPhaseY", "setXCutInterval", "xCutInterval", "setUseDefaultLabelPosition", "useDefaultLabelPosition", "setExtraSpace", "extraSpace", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class GluCombineChart extends ControllableOffsetCombinedChart {
    public static final float HEIGHT_THRESHOLD_DEFAULT = 7.8f;
    public static final float LOW_THRESHOLD_DEFAULT = 3.9f;

    @NotNull
    public static final String TAG = "GluCombineChart";
    public static final float YAXIS_MAXIMUM_DEFAULT = 10.0f;
    public static final float YAXIS_MINIMUM_DEFAULT = 2.0f;
    private int barColor;
    private boolean candleMode;
    private float extraXAxisSpace;
    private int lineColor;
    private int lineColor2;
    private boolean lineMode;
    private float lineStrokeWidth;
    private int selectedIndex;
    private boolean showYAxisStartLine;
    private int xAxisLabelCount;

    @NotNull
    private TimeUnit xAxisTimeUnit;

    @Nullable
    private AxisValueFormatter xAxisValueFormatter;
    private double xStart;

    @Nullable
    private AxisValueFormatter yAxisValueFormatter;

    public GluCombineChart(@Nullable Context context) {
        super(context);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.lineStrokeWidth = 2.0f;
        this.lineMode = true;
        this.selectedIndex = -1;
        config();
    }

    private final CandleDataSet buildCandleDataSet(List<TimeStampedCandleData> candleData, boolean xValueIsTime) {
        ArrayList arrayList = new ArrayList();
        int size = candleData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedCandleData timeStampedCandleData = candleData.get(i);
            arrayList.add(new HealthCandleEntry(xValueIsTime ? (float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedCandleData.getTimestamp()) - this.xStart) : i, timeStampedCandleData.getHigh(), timeStampedCandleData.getLow(), timeStampedCandleData));
        }
        CandleDataSet candleDataSet = new CandleDataSet(arrayList, "");
        candleDataSet.setColor(this.barColor);
        candleDataSet.setDrawValues(false);
        candleDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        candleDataSet.setDrawHighlightIndicators(false);
        candleDataSet.setHighlightEnabled(this.candleMode);
        return candleDataSet;
    }

    private final LineDataSet buildLineDataSet(List<? extends TimeStampedData> lineData, boolean xValueIsTime) {
        ArrayList arrayList = new ArrayList();
        int size = lineData.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = lineData.get(i);
            arrayList.add(new Entry(xValueIsTime ? (float) (this.xAxisTimeUnit.timeStampToUnitDouble(timeStampedData.getTimestamp()) - this.xStart) : i, timeStampedData.getY(), timeStampedData));
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList, "");
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setDrawValues(false);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setDrawHighlightIndicators(false);
        lineDataSet.setColor(this.lineColor);
        lineDataSet.setLineWidth(this.lineStrokeWidth);
        lineDataSet.setDrawFilled(false);
        lineDataSet.setHighlightEnabled(this.lineMode);
        return lineDataSet;
    }

    private final void config() {
        setExtraTopOffset(55.0f);
        setExtraLeftOffset(0.0f);
        setExtraRightOffset(0.0f);
        setExtraBottomOffset(0.0f);
        this.lineStrokeWidth = 1.5f;
        getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        getXAxis().setDrawLabels(true);
        getXAxis().setDrawAxisLine(false);
        getXAxis().setLabelCount(this.xAxisLabelCount, true);
        getXAxis().setTextSize(10.0f);
        getXAxis().setGridLineWidth(0.7f);
        getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        getAxisRight().setDrawAxisLine(false);
        getAxisRight().setDrawZeroLine(false);
        getAxisRight().setDrawLabels(true);
        getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        getAxisLeft().setEnabled(false);
        setScaleEnabled(false);
        setPinchZoom(false);
        setHighlightPerDragEnabled(false);
        setYAxisRightValues(new float[]{2.0f, 3.9f, 7.8f, 10.0f});
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        initXAxisFormatter();
        initYAxisFormatter();
        if (ml0.o(getContext())) {
            XAxis xAxis = getXAxis();
            Context context = getContext();
            int i = R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context, i));
            XAxis xAxis2 = getXAxis();
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_axis_label_night;
            xAxis2.setTextColor(ContextCompat.getColor(context2, i2));
            getAxisRight().setGridColor(ContextCompat.getColor(getContext(), i));
            getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i2));
            DataRenderer dataRenderer = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            Context context3 = getContext();
            int i3 = R$color.lib_chart_glu_normal_night;
            GradientColor gradientColor = new GradientColor(ContextCompat.getColor(context3, i3), ContextCompat.getColor(getContext(), i3));
            Context context4 = getContext();
            int i4 = R$color.lib_chart_glu_height_night;
            GradientColor gradientColor2 = new GradientColor(ContextCompat.getColor(context4, i4), ContextCompat.getColor(getContext(), i4));
            GradientColor gradientColor3 = new GradientColor(ContextCompat.getColor(getContext(), i3), ContextCompat.getColor(getContext(), i3));
            Context context5 = getContext();
            int i5 = R$color.lib_chart_glu_low_night;
            ((GluCombinedChartRenderer) dataRenderer).setGradientColor(gradientColor, gradientColor2, gradientColor3, new GradientColor(ContextCompat.getColor(context5, i5), ContextCompat.getColor(getContext(), i5)));
            DataRenderer dataRenderer2 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer2).setMaskColor(ContextCompat.getColor(getContext(), R$color.lib_chart_glu_mask_color_night));
            Context context6 = getContext();
            int i6 = R$color.lib_core_charts_heart_rate_day_night;
            this.lineColor = ContextCompat.getColor(context6, i6);
            this.lineColor2 = ContextCompat.getColor(getContext(), R$color.lib_chart_B3B3B3);
            this.barColor = ContextCompat.getColor(getContext(), i6);
        } else {
            XAxis xAxis3 = getXAxis();
            Context context7 = getContext();
            int i7 = R$color.lib_core_charts_grid_line;
            xAxis3.setGridColor(ContextCompat.getColor(context7, i7));
            XAxis xAxis4 = getXAxis();
            Context context8 = getContext();
            int i8 = R$color.lib_core_charts_axis_label;
            xAxis4.setTextColor(ContextCompat.getColor(context8, i8));
            getAxisRight().setGridColor(ContextCompat.getColor(getContext(), i7));
            getAxisRight().setTextColor(ContextCompat.getColor(getContext(), i8));
            DataRenderer dataRenderer3 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            Context context9 = getContext();
            int i9 = R$color.lib_chart_glu_normal;
            GradientColor gradientColor4 = new GradientColor(ContextCompat.getColor(context9, i9), ContextCompat.getColor(getContext(), i9));
            Context context10 = getContext();
            int i10 = R$color.lib_chart_glu_height;
            GradientColor gradientColor5 = new GradientColor(ContextCompat.getColor(context10, i10), ContextCompat.getColor(getContext(), i10));
            GradientColor gradientColor6 = new GradientColor(ContextCompat.getColor(getContext(), i9), ContextCompat.getColor(getContext(), i9));
            Context context11 = getContext();
            int i11 = R$color.lib_chart_glu_low;
            ((GluCombinedChartRenderer) dataRenderer3).setGradientColor(gradientColor4, gradientColor5, gradientColor6, new GradientColor(ContextCompat.getColor(context11, i11), ContextCompat.getColor(getContext(), i11)));
            DataRenderer dataRenderer4 = this.mRenderer;
            Intrinsics.checkNotNull(dataRenderer4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer4).setMaskColor(ContextCompat.getColor(getContext(), R$color.lib_chart_glu_mask_color));
            Context context12 = getContext();
            int i12 = R$color.lib_core_charts_heart_rate_day_night;
            this.lineColor = ContextCompat.getColor(context12, i12);
            this.lineColor2 = ContextCompat.getColor(getContext(), R$color.lib_chart_B3B3B3);
            this.barColor = ContextCompat.getColor(getContext(), i12);
        }
        DataRenderer dataRenderer5 = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer5, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
        ((GluCombinedChartRenderer) dataRenderer5).setSectionDraw(true);
    }

    private final void initXAxisFormatter() {
        getXAxis().setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.GluCombineChart.initXAxisFormatter.1
            private final Map<String, String> labelCache = new HashMap();

            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float value, AxisBase axis) {
                Intrinsics.checkNotNullParameter(axis, "axis");
                if (GluCombineChart.this.xAxisValueFormatter == null) {
                    String axisLabel = super.getAxisLabel(value, axis);
                    Intrinsics.checkNotNull(axisLabel);
                    return axisLabel;
                }
                int length = axis.mEntries.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    if (value == axis.mEntries[i]) {
                        break;
                    }
                    i++;
                }
                double d = value;
                String str = i + "_" + (GluCombineChart.this.getXStart() + d);
                String axisLabel2 = this.labelCache.get(str);
                if (TextUtils.isEmpty(axisLabel2)) {
                    AxisValueFormatter axisValueFormatter = GluCombineChart.this.xAxisValueFormatter;
                    Intrinsics.checkNotNull(axisValueFormatter);
                    axisLabel2 = axisValueFormatter.getAxisLabel(i, GluCombineChart.this.getXStart() + d);
                    this.labelCache.put(str, axisLabel2);
                }
                Intrinsics.checkNotNull(axisLabel2);
                return axisLabel2;
            }
        });
    }

    private final void initYAxisFormatter() {
        getAxisRight().setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.GluCombineChart.initYAxisFormatter.1
            private final Map<String, String> labelCache = new HashMap();

            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float value, AxisBase axis) {
                Intrinsics.checkNotNullParameter(axis, "axis");
                if (GluCombineChart.this.yAxisValueFormatter == null) {
                    String axisLabel = super.getAxisLabel(value, axis);
                    Intrinsics.checkNotNull(axisLabel);
                    return axisLabel;
                }
                int length = axis.mEntries.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    if (value == axis.mEntries[i]) {
                        break;
                    }
                    i++;
                }
                if (!GluCombineChart.this.getShowYAxisStartLine() && i <= 0) {
                    String axisLabel2 = super.getAxisLabel(value, axis);
                    Intrinsics.checkNotNullExpressionValue(axisLabel2, "getAxisLabel(...)");
                    return axisLabel2;
                }
                if (!GluCombineChart.this.getShowYAxisStartLine()) {
                    i--;
                }
                String str = i + "_" + value;
                String axisLabel3 = this.labelCache.get(str);
                if (TextUtils.isEmpty(axisLabel3)) {
                    AxisValueFormatter axisValueFormatter = GluCombineChart.this.yAxisValueFormatter;
                    Intrinsics.checkNotNull(axisValueFormatter);
                    axisLabel3 = axisValueFormatter.getAxisLabel(i, value);
                    this.labelCache.put(str, axisLabel3);
                }
                Intrinsics.checkNotNull(axisLabel3);
                return axisLabel3;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCandleHighlightEnabled(boolean enabled) {
        if (getCandleData() != null) {
            T dataSetByIndex = getCandleData().getDataSetByIndex(0);
            Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.CandleDataSet");
            ((CandleDataSet) dataSetByIndex).setHighlightEnabled(enabled);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setLineHighLightEnabled(boolean enabled) {
        if (getLineData() != null) {
            T dataSetByIndex = getLineData().getDataSetByIndex(0);
            Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
            ((LineDataSet) dataSetByIndex).setHighlightEnabled(enabled);
        }
    }

    public final void animateReset() {
        ChartAnimator chartAnimator = this.mAnimator;
        Intrinsics.checkNotNull(chartAnimator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
        ((CustomChartAnimator) chartAnimator).resetChartYAxisToZeroState();
    }

    public final void animateShow() {
        if (!(getAnimator() instanceof CustomChartAnimator) || this.lineMode) {
            animateY(AnimatorUtil.INSTANCE.getDetailAnimateDur());
            return;
        }
        AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
        int visibleEntryCount = companion.getVisibleEntryCount(this, Float.valueOf(getLowestVisibleX()), Float.valueOf(getHighestVisibleX()), Boolean.TRUE);
        ChartAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
        ((CustomChartAnimator) animator).animateWaveY(companion.getDetailAnimateDur(), visibleEntryCount);
    }

    public final int getBarColor() {
        return this.barColor;
    }

    public final float getExtraXAxisSpace() {
        return this.extraXAxisSpace;
    }

    public final double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public final int getLineColor() {
        return this.lineColor;
    }

    public final int getLineColor2() {
        return this.lineColor2;
    }

    public final boolean getLineMode() {
        return this.lineMode;
    }

    public final float getLineStrokeWidth() {
        return this.lineStrokeWidth;
    }

    @NotNull
    public final LocalDateTime getLowestVisibleDate() {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(getLowestVisibleTime()), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    public final long getLowestVisibleTime() {
        return (long) ((getLowestVisibleValueX() + getBarWidth() + this.extraXAxisSpace) * this.xAxisTimeUnit.getUnit());
    }

    public final double getLowestVisibleValueX() {
        return getLowestVisibleX() + this.xStart;
    }

    public final float getPhaseY() {
        return getAnimator().getPhaseY();
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final boolean getShowYAxisStartLine() {
        return this.showYAxisStartLine;
    }

    public final int getXAxisLabelCount() {
        return this.xAxisLabelCount;
    }

    /* renamed from: getXAxisOffset, reason: from getter */
    public final double getXStart() {
        return this.xStart;
    }

    @NotNull
    public final TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public final double getXStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new GluCombinedChartRenderer(this, mAnimator, mViewPortHandler);
        this.mAxisRendererLeft = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    public final void moveToDataX(double xValue) {
        super.moveViewToX((float) (xValue - this.xStart));
    }

    public final void resetMaskColor() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setMaskColor(0);
        }
    }

    public final void setBarChartCompleteGradientColor(@Nullable GradientColor completeGradientColor) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setBarChartCompleteGradientColor(completeGradientColor);
        }
    }

    public final void setBarColor(int i) {
        this.barColor = i;
    }

    public final void setBarSpace(float visibleRange, int barNum, float barSpace) {
        setBarWidth((visibleRange / barNum) * barSpace);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setBarWidth(getBarWidth());
        }
    }

    public final void setBarWidth2(float barWidth2) {
        setBarWidth(barWidth2);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setBarWidth(getBarWidth());
        }
    }

    public final void setDrawMode(boolean lineMode, boolean candleMode) {
        this.lineMode = lineMode;
        this.candleMode = candleMode;
        setLineHighLightEnabled(lineMode);
        setCandleHighlightEnabled(candleMode);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setDrawMode(lineMode, candleMode);
        }
        postInvalidate();
    }

    public final void setDrawZeroGridLine(boolean drawZeroGridLine) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof LineCombinedChartYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer");
            ((LineCombinedChartYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(drawZeroGridLine);
        }
    }

    public final void setEntryData(@NotNull List<? extends TimeStampedData> lineData, @NotNull List<TimeStampedCandleData> candleData) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(candleData, "candleData");
        setEntryData(lineData, candleData, true);
    }

    public final void setExtraSpace(float extraSpace) {
        this.extraXAxisSpace = extraSpace;
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setExtraSpace(this.extraXAxisSpace);
        }
    }

    public final void setExtraXAxis(float extraXAxisSpace) {
        this.extraXAxisSpace = extraXAxisSpace;
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setExtraSpace(extraXAxisSpace);
        }
    }

    public final void setExtraXAxisSpace(float f) {
        this.extraXAxisSpace = f;
    }

    public final void setForceStartEndValue(boolean forceStartEndValue) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setForceStartEndValue(forceStartEndValue);
        }
    }

    public final void setGridLinePos(@NotNull float[] pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            Intrinsics.checkNotNull(xAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) xAxisRenderer).setGridLinePos(pos);
        }
    }

    public final void setLineColor(int i) {
        this.lineColor = i;
    }

    public final void setLineColor2(int i) {
        this.lineColor2 = i;
    }

    public final void setLineMode(boolean z) {
        this.lineMode = z;
    }

    public final void setLineStrokeWidth(float f) {
        this.lineStrokeWidth = f;
    }

    public final void setNeedChangeMonthBar(boolean needChangeMonthBar) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setNeedChangeMonthBar(needChangeMonthBar);
        }
    }

    public final void setSectionDraw(boolean sectionDraw) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setSectionDraw(sectionDraw);
        }
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void setShowYAxisStartLine(boolean z) {
        this.showYAxisStartLine = z;
    }

    public final void setThreshold(float heightNumber, float lowNumber) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setThreshold(heightNumber, lowNumber);
        }
    }

    public final void setTimeXAxisMaximum(long timestamp) {
        float f = 2;
        getXAxis().setAxisMaximum(((float) (this.xAxisTimeUnit.timeStampToUnitDouble(timestamp) - this.xStart)) + (getBarWidth() / f) + this.extraXAxisSpace);
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd HH:mm:ss", timestamp);
        f2b.o(TAG, "setTimeXAxisMaximum" + ((Object) charSequence) + "/xStart:" + this.xStart + "/barWidth:" + (getBarWidth() / f) + "/axisMaximum:" + getXAxis().getAxisMaximum());
    }

    public final void setTimeXAxisMinimum(long timestamp) {
        this.xStart = this.xAxisTimeUnit.timeStampToUnitDouble(timestamp);
        float f = 2;
        getXAxis().setAxisMinimum((0 - (getBarWidth() / f)) - this.extraXAxisSpace);
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd HH:mm:ss", timestamp);
        f2b.o(TAG, "setTimeXAxisMinimum" + ((Object) charSequence) + "/xStart:" + this.xStart + "/barWidth:" + (getBarWidth() / f) + "/axisMinimum:" + getXAxis().getAxisMinimum());
    }

    public final void setUseDefaultLabelPosition(boolean useDefaultLabelPosition) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) yAxisRenderer).setUseDefaultLabelPosition(useDefaultLabelPosition);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) yAxisRenderer2).setUseDefaultLabelPosition(useDefaultLabelPosition);
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float minXRange, float maxXRange) {
        float f = 2;
        super.setVisibleXRange(minXRange + getBarWidth() + (this.extraXAxisSpace * f), maxXRange + getBarWidth() + (this.extraXAxisSpace * f));
    }

    public final void setXAxisLabelCount(int i) {
        this.xAxisLabelCount = i;
    }

    public final void setXAxisMaximum(double xMaximum) {
        getXAxis().setAxisMaximum(((float) (xMaximum - this.xStart)) + (getBarWidth() / 2) + this.extraXAxisSpace);
    }

    public final void setXAxisMinimum(double xMinimum) {
        this.xStart = xMinimum;
        getXAxis().setAxisMinimum((0 - (getBarWidth() / 2)) - this.extraXAxisSpace);
    }

    public final void setXAxisTimeUnit(@NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "<set-?>");
        this.xAxisTimeUnit = timeUnit;
    }

    public final void setXAxisValueFormatter(@NotNull AxisValueFormatter xAxisValueFormatter) {
        Intrinsics.checkNotNullParameter(xAxisValueFormatter, "xAxisValueFormatter");
        this.xAxisValueFormatter = xAxisValueFormatter;
    }

    public final void setXCutInterval(float xCutInterval) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof GluCombinedChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.GluCombinedChartRenderer");
            ((GluCombinedChartRenderer) dataRenderer).setXCutInterval(xCutInterval);
        }
    }

    public final void setXStart(double d) {
        this.xStart = d;
    }

    public final void setYAxisValueFormatter(@NotNull AxisValueFormatter yAxisValueFormatter) {
        Intrinsics.checkNotNullParameter(yAxisValueFormatter, "yAxisValueFormatter");
        this.yAxisValueFormatter = yAxisValueFormatter;
    }

    public final void setEntryData(@NotNull List<? extends TimeStampedData> lineData, @NotNull List<TimeStampedCandleData> candleData, boolean xValueIsTime) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(candleData, "candleData");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(lineData);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(candleData);
        LineDataSet lineDataSetBuildLineDataSet = buildLineDataSet(arrayList, xValueIsTime);
        CandleDataSet candleDataSetBuildCandleDataSet = buildCandleDataSet(arrayList2, xValueIsTime);
        HealthLineCandleCombinedData healthLineCandleCombinedData = new HealthLineCandleCombinedData(lineDataSetBuildLineDataSet, null, 2, null);
        healthLineCandleCombinedData.setData(new LineData(lineDataSetBuildLineDataSet));
        healthLineCandleCombinedData.setData(new CandleData(candleDataSetBuildCandleDataSet));
        setData((CombinedData) healthLineCandleCombinedData);
    }

    public GluCombineChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.lineStrokeWidth = 2.0f;
        this.lineMode = true;
        this.selectedIndex = -1;
        config();
    }

    public final void setEntryData(@NotNull List<? extends TimeStampedData> lineData, @NotNull List<? extends TimeStampedData> lineData2, @NotNull List<TimeStampedCandleData> candleData) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(lineData2, "lineData2");
        Intrinsics.checkNotNullParameter(candleData, "candleData");
        setEntryData(lineData, lineData2, candleData, true);
    }

    public final void setEntryData(@NotNull List<? extends TimeStampedData> lineData, @NotNull List<? extends TimeStampedData> lineData2, @NotNull List<TimeStampedCandleData> candleData, boolean xValueIsTime) {
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(lineData2, "lineData2");
        Intrinsics.checkNotNullParameter(candleData, "candleData");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(lineData);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(lineData2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(candleData);
        LineDataSet lineDataSetBuildLineDataSet = buildLineDataSet(arrayList, xValueIsTime);
        lineDataSetBuildLineDataSet.setColor(this.lineColor);
        LineDataSet lineDataSetBuildLineDataSet2 = buildLineDataSet(arrayList2, xValueIsTime);
        lineDataSetBuildLineDataSet2.setColor(this.lineColor2);
        CandleDataSet candleDataSetBuildCandleDataSet = buildCandleDataSet(arrayList3, xValueIsTime);
        HealthLineCandleCombinedData healthLineCandleCombinedData = new HealthLineCandleCombinedData(lineDataSetBuildLineDataSet, null, 2, null);
        healthLineCandleCombinedData.setData(new LineData(lineDataSetBuildLineDataSet, lineDataSetBuildLineDataSet2));
        healthLineCandleCombinedData.setData(new CandleData(candleDataSetBuildCandleDataSet));
        setData((CombinedData) healthLineCandleCombinedData);
    }

    public GluCombineChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.xAxisLabelCount = 5;
        this.lineStrokeWidth = 2.0f;
        this.lineMode = true;
        this.selectedIndex = -1;
        config();
    }
}
