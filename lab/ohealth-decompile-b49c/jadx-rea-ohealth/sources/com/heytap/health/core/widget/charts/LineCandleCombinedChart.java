package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.BarLineChartTouchListener;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.LineCandleCombinedData;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.OnCandleHighestAllMiddleIndexListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCandleCombinedChartRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$drawable;
import com.oplus.aiunit.vision.ml0;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class LineCandleCombinedChart extends ControllableOffsetCombinedChart implements IFillFormatter {
    protected static String TAG = "LineCandleCombinedChart";
    protected int allBarColor;
    protected float barWidth;
    protected boolean candleMode;
    protected boolean candleTouchable;
    protected float circleRadius;
    private float extraXAxisSpace;
    protected Drawable fillDrawable;
    protected int invisibleAllBarColor;
    protected int invisibleLineColor;
    protected Drawable invisibleLineFillDrawable;
    protected int invisibleMiddleBarColor;
    protected int limitLineColor;
    protected float limitWidth;
    protected int lineCircleColor;
    protected int lineColor;
    protected Drawable lineFillDrawable;
    protected boolean lineMode;
    private LineDataSet.Mode lineStyle;
    protected boolean lineTouchable;
    protected float lineWidth;
    protected int middleBarColor;
    private YAxis rightAxis;
    protected boolean showYAxisStartLine;
    protected int transparentColor;
    private XAxis xAxis;
    protected int xAxisLabelCount;
    private TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    private double xStart;
    protected int yAxisLabelCount;
    protected AxisValueFormatter yAxisValueFormatter;

    public LineCandleCombinedChart(Context context) {
        super(context);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.lineWidth = 1.5f;
        this.limitWidth = 1.3f;
        this.lineMode = true;
        this.candleMode = false;
        this.lineTouchable = false;
        this.candleTouchable = true;
        this.showYAxisStartLine = false;
        this.barWidth = 0.0f;
        this.circleRadius = 1.5f;
        this.xAxisLabelCount = 5;
        this.yAxisLabelCount = 3;
        this.lineStyle = LineDataSet.Mode.HORIZONTAL_BEZIER;
        this.extraXAxisSpace = 0.0f;
        config();
    }

    private void config() {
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
        this.transparentColor = ContextCompat.getColor(getContext(), R$color.lib_base_color_nx_transparence);
        if (ml0.o(getContext())) {
            XAxis xAxis2 = this.xAxis;
            Context context = getContext();
            int i = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night;
            xAxis2.setGridColor(ContextCompat.getColor(context, i));
            XAxis xAxis3 = this.xAxis;
            Context context2 = getContext();
            int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night;
            xAxis3.setTextColor(ContextCompat.getColor(context2, i2));
            this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i));
            this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i2));
            this.lineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_night);
            this.allBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar_night);
            this.middleBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_middle_bar_night);
            this.invisibleLineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_invisible_night);
            this.invisibleAllBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar_invisible_night);
            this.invisibleMiddleBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_middle_bar_invisible_night);
            this.limitLineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_limit_line_night);
            this.lineFillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill_night);
            this.invisibleLineFillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill_invisible_night);
            this.lineCircleColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_circle_color);
            return;
        }
        XAxis xAxis4 = this.xAxis;
        Context context3 = getContext();
        int i3 = com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line;
        xAxis4.setGridColor(ContextCompat.getColor(context3, i3));
        XAxis xAxis5 = this.xAxis;
        Context context4 = getContext();
        int i4 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label;
        xAxis5.setTextColor(ContextCompat.getColor(context4, i4));
        this.rightAxis.setGridColor(ContextCompat.getColor(getContext(), i3));
        this.rightAxis.setTextColor(ContextCompat.getColor(getContext(), i4));
        this.lineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line);
        this.lineFillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill);
        this.invisibleLineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_invisible);
        this.invisibleLineFillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill_invisible);
        this.allBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar);
        this.middleBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_middle_bar);
        this.invisibleAllBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar_invisible);
        this.invisibleMiddleBarColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_middle_bar_invisible);
        this.limitLineColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_limit_line);
        this.lineCircleColor = ContextCompat.getColor(getContext(), com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_line_circle_color);
    }

    private List<CandleEntry> getCandleData(List<TimeStampedCandleEntry> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TimeStampedCandleEntry timeStampedCandleEntry = list.get(i);
            arrayList.add(new HeartRateCandleEntry(i, timeStampedCandleEntry.getHigh(), timeStampedCandleEntry.getLow(), timeStampedCandleEntry.getMiddleHigh(), timeStampedCandleEntry.getMiddleLow(), timeStampedCandleEntry.getMiddleHighV2(), timeStampedCandleEntry.getMiddleLowV2(), timeStampedCandleEntry));
        }
        return arrayList;
    }

    private List<Entry> getLineData(List<TimeStampedData> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new Entry(i, list.get(i).getY(), list.get(i)));
        }
        return arrayList;
    }

    private int getMonthRange(long j, long j2) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate();
        return (((localDate2.getYear() - localDate.getYear()) * 12) + localDate2.getMonthValue()) - localDate.getMonthValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    private float getYValueForXPixel(float f) {
        float[] fArr = {0.0f, 0.0f, 0.0f, f};
        getTransformer(((CombinedData) this.mData).getDataSetByIndex(0).getAxisDependency()).pixelsToValue(fArr);
        return fArr[3] - fArr[1];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    private float getYValueForXValue(float f) {
        float[] fArr = {0.0f, 0.0f, f, 0.0f};
        getTransformer(((CombinedData) this.mData).getDataSetByIndex(0).getAxisDependency()).pointValuesToPixel(fArr);
        return getYValueForXPixel(fArr[2] - fArr[0]);
    }

    private void initXAxisFormatter() {
        this.xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.LineCandleCombinedChart.1
            private final Map<String, String> labelCache = new HashMap();

            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                if (LineCandleCombinedChart.this.xAxisValueFormatter == null) {
                    return super.getAxisLabel(f, axisBase);
                }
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
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                double d = f;
                sb.append(LineCandleCombinedChart.this.xStart + d);
                String string = sb.toString();
                String str = this.labelCache.get(string);
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
                LineCandleCombinedChart lineCandleCombinedChart = LineCandleCombinedChart.this;
                String axisLabel = lineCandleCombinedChart.xAxisValueFormatter.getAxisLabel(i, lineCandleCombinedChart.xStart + d);
                this.labelCache.put(string, axisLabel);
                return axisLabel;
            }
        });
    }

    private void initYAxisFormatter() {
        this.rightAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.LineCandleCombinedChart.2
            private final Map<String, String> labelCache = new HashMap();

            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                if (LineCandleCombinedChart.this.yAxisValueFormatter == null) {
                    return super.getAxisLabel(f, axisBase);
                }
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
                boolean z = LineCandleCombinedChart.this.showYAxisStartLine;
                if (!z && i <= 0) {
                    return super.getAxisLabel(f, axisBase);
                }
                if (!z) {
                    i--;
                }
                String str = i + "_" + f;
                String str2 = this.labelCache.get(str);
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
                String axisLabel = LineCandleCombinedChart.this.yAxisValueFormatter.getAxisLabel(i, f);
                this.labelCache.put(str, axisLabel);
                return axisLabel;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    private boolean judgeDrawCircle(float f, float f2, float f3, float f4) {
        float[] fArr = {f, f4, f3, f2};
        getTransformer(((CombinedData) this.mData).getDataSetByIndex(0).getAxisDependency()).pointValuesToPixel(fArr);
        return Math.abs(fArr[3] - fArr[1]) < Math.abs(fArr[2] - fArr[0]);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, android.view.View
    public void computeScroll() {
        ChartTouchListener chartTouchListener = this.mChartTouchListener;
        if (chartTouchListener instanceof HealthBarLineChartTouchListener) {
            ((HealthBarLineChartTouchListener) chartTouchListener).computeScroll();
        } else if (chartTouchListener instanceof BarLineChartTouchListener) {
            ((BarLineChartTouchListener) chartTouchListener).computeScroll();
        } else if (chartTouchListener instanceof HealthBarChartTouchListener) {
            ((HealthBarChartTouchListener) chartTouchListener).computeScroll();
        }
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.Chart
    public void drawMarkers(Canvas canvas) {
        Entry entryForHighlight;
        if (this.mMarker == null || !isDrawMarkersEnabled() || !valuesToHighlight()) {
            return;
        }
        int i = 0;
        while (true) {
            Highlight[] highlightArr = this.mIndicesToHighlight;
            if (i >= highlightArr.length) {
                return;
            }
            Highlight highlight = highlightArr[i];
            IBarLineScatterCandleBubbleDataSet<? extends Entry> dataSetByHighlight = ((CombinedData) this.mData).getDataSetByHighlight(highlight);
            if (dataSetByHighlight != null && (entryForHighlight = ((CombinedData) this.mData).getEntryForHighlight(highlight)) != null && dataSetByHighlight.getEntryIndex(entryForHighlight) <= dataSetByHighlight.getEntryCount() * this.mAnimator.getPhaseX()) {
                float[] markerPosition = getMarkerPosition(highlight);
                if (this.mViewPortHandler.isInBounds(markerPosition[0], markerPosition[1])) {
                    this.mMarker.refreshContent(entryForHighlight, highlight);
                    if (entryForHighlight instanceof HeartRateCandleEntry) {
                        HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) entryForHighlight;
                        Transformer transformer = getTransformer(dataSetByHighlight.getAxisDependency());
                        MPPointD pixelForValues = transformer.getPixelForValues(heartRateCandleEntry.getX(), heartRateCandleEntry.getHigh());
                        if (this.candleMode && judgeDrawCircle(heartRateCandleEntry.getX() - (this.barWidth / 2.0f), heartRateCandleEntry.getHigh(), heartRateCandleEntry.getX() + (this.barWidth / 2.0f), heartRateCandleEntry.getLow())) {
                            pixelForValues = transformer.getPixelForValues(heartRateCandleEntry.getX(), ((heartRateCandleEntry.getHigh() + heartRateCandleEntry.getLow()) / 2.0f) - getYValueForXValue(this.barWidth / 2.0f));
                        }
                        if (this.mAnimator instanceof CustomChartAnimator) {
                            doAnimateMarker(canvas, (float) pixelForValues.x, (float) pixelForValues.y);
                        } else {
                            this.mMarker.draw(canvas, (float) pixelForValues.x, (float) pixelForValues.y);
                        }
                    } else if (this.mAnimator instanceof CustomChartAnimator) {
                        doAnimateMarker(canvas, markerPosition[0], markerPosition[1]);
                    } else {
                        this.mMarker.draw(canvas, markerPosition[0], markerPosition[1]);
                    }
                }
            }
            i++;
        }
    }

    public void enableFormatXLabelFromLowX() {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).enableFormatXLabelFromLowX();
        }
    }

    public void enableLastBarNotDraw() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).enableLastBarNotDraw();
        }
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public float getBarWidth() {
        return this.barWidth;
    }

    public float getBottomOffset() {
        float yOffset = r0.mLabelRotatedHeight + this.mXAxis.getYOffset();
        float minOffset = getMinOffset();
        return yOffset > minOffset ? yOffset : minOffset;
    }

    public float getCandleRadius() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getCandleRadius();
        }
        return 0.0f;
    }

    public boolean getCandleTouchable() {
        return this.candleTouchable;
    }

    public float getExtraXAxisSpace() {
        return this.extraXAxisSpace;
    }

    @Override // com.github.mikephil.charting.formatter.IFillFormatter
    public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return getAxisRight().getAxisMinimum();
    }

    public int getHighestVisibleIndexInAllBar() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getCandleChartRenderer().getHighestVisibleIndexInAllBar();
        }
        return -1;
    }

    public int getHighestVisibleIndexInMiddleBar() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getHighestVisibleIndexInMiddleBar();
        }
        return -1;
    }

    public int getHighestVisibleIndexInMiddleV2Bar() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getHighestVisibleIndexInMiddleV2Bar();
        }
        return -1;
    }

    public double getHighestVisibleValueX() {
        return getHighestVisibleX() + this.xStart;
    }

    public float getHighestYValueInCandle() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getHighestYValueInAllBar();
        }
        return 0.0f;
    }

    public boolean getLineTouchable() {
        return this.lineTouchable;
    }

    public MPPointF getLineVisibleHighestResult() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getLineVisibleHighestCounter().getResult();
        }
        return null;
    }

    public LocalDateTime getLowestVisiableDate() {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((((int) getLowestVisibleValueX()) + 1) * getXAxisTimeUnit().getUnit())), ZoneId.systemDefault());
    }

    public double getLowestVisibleValueX() {
        return getLowestVisibleX() + this.xStart;
    }

    public float getLowestYValueInCandle() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            return ((LineCandleCombinedChartRenderer) dataRenderer).getLowestYValueInAllBar();
        }
        return 0.0f;
    }

    public long getTimeStampFromXValue(float f) {
        TimeUnit timeUnit = this.xAxisTimeUnit;
        return timeUnit != null ? (long) ((f + this.xStart) * timeUnit.getUnit()) : (long) (f + this.xStart);
    }

    public int getWindowWidthInPx() {
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }

    public float getXAxisMaximum() {
        return getXAxis().getAxisMaximum() - (getBarWidth() / 2.0f);
    }

    public float getXAxisMinimum() {
        return getXAxis().getAxisMinimum() + (getBarWidth() / 2.0f);
    }

    public float getXAxisOffset() {
        return this.barWidth;
    }

    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public double getXStart() {
        return this.xStart;
    }

    public float getXValueFromTimeStamp(long j) {
        TimeUnit timeUnit = this.xAxisTimeUnit;
        return timeUnit != null ? (float) (timeUnit.timeStampToUnitDouble(j) - this.xStart) : j;
    }

    public double getxStart() {
        return this.xStart;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.CANDLE, CombinedChart.DrawOrder.LINE, CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.BUBBLE, CombinedChart.DrawOrder.SCATTER};
        this.mRenderer = new LineCandleCombinedChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new LineCombinedChartYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
    }

    public boolean isCandleMode() {
        return this.candleMode;
    }

    public void makeMarkerViewNotDraw() {
        this.mIndicesToHighlight = null;
        this.mChartTouchListener.setLastHighlighted(null);
        invalidate();
    }

    public void moveToDataX(double d) {
        super.moveViewToX((float) (d - this.xStart));
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setBarWidth(float f, float f2) {
        float fConvertDpToPixel = (Utils.convertDpToPixel(f) * f2) / (getWindowWidthInPx() - (Utils.convertDpToPixel(16) + Utils.convertDpToPixel(50)));
        this.barWidth = fConvertDpToPixel;
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).setCandleBarDp(fConvertDpToPixel);
        }
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setBarWidth(this.barWidth);
        }
        super.setBarWidth(this.barWidth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCandleHighlightEnabled(boolean z) {
        if (getCandleData() != null) {
            ((CandleDataSet) getCandleData().getDataSetByIndex(0)).setHighlightEnabled(z);
        }
    }

    public void setCandleRadius(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).setCandleRadius(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCandleSelected(int i) {
        CandleData candleData;
        if (getCandleTouchable() && this.candleMode && getCombinedData() != null && (candleData = getCombinedData().getCandleData()) != null && candleData.getDataSetCount() >= 1 && (candleData.getDataSetByIndex(0) instanceof CandleDataSet)) {
            CandleDataSet candleDataSet = (CandleDataSet) candleData.getDataSetByIndex(0);
            if (i < 0 || i >= candleDataSet.getEntryCount()) {
                makeMarkerViewNotDraw();
                return;
            }
            Highlight highlight = new Highlight(((CandleEntry) candleDataSet.getEntryForIndex(i)).getX(), ((CandleEntry) candleDataSet.getEntryForIndex(i)).getY(), 0);
            highlight.setDataIndex(1);
            highlightValue(highlight);
        }
    }

    public void setCandleTouchable(boolean z) {
        this.candleTouchable = z;
    }

    public void setCombinedData(LineCandleCombinedData lineCandleCombinedData) {
        LineDataSet lineDataSet = lineCandleCombinedData.getLineDataSet();
        if (lineDataSet != null) {
            lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
            lineDataSet.setDrawCircles(false);
            lineDataSet.setDrawValues(false);
            lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
            lineDataSet.setDrawHighlightIndicators(false);
            lineDataSet.setColor(this.lineColor);
            lineDataSet.setLineWidth(this.lineWidth);
            if (this.lineFillDrawable != null) {
                lineDataSet.setDrawFilled(true);
                lineDataSet.setFillFormatter(this);
                lineDataSet.setFillDrawable(this.lineFillDrawable);
            }
            lineDataSet.setHighlightEnabled(this.lineTouchable);
        }
        CandleDataSet candleDataSet = lineCandleCombinedData.getCandleDataSet();
        if (candleDataSet != null) {
            candleDataSet.setDrawValues(false);
            candleDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
            candleDataSet.setDrawHighlightIndicators(false);
            candleDataSet.setDecreasingColor(this.middleBarColor);
            Paint.Style style = Paint.Style.FILL;
            candleDataSet.setDecreasingPaintStyle(style);
            candleDataSet.setNeutralColor(this.middleBarColor);
            candleDataSet.setIncreasingColor(this.allBarColor);
            candleDataSet.setIncreasingPaintStyle(style);
            candleDataSet.setHighlightEnabled(this.candleTouchable);
        }
        setData((CombinedData) lineCandleCombinedData);
        if (this.lineStyle == LineDataSet.Mode.LINEAR) {
            setLineLinearStyle();
        }
    }

    public CombinedData setEntryData(List<TimeStampedData> list, List<TimeStampedCandleEntry> list2, boolean z) {
        TimeUnit xAxisTimeUnit = getXAxisTimeUnit() != null ? getXAxisTimeUnit() : TimeUnit.ORIGINAL;
        if (getXAxisTimeUnit() == TimeUnit.ORIGINAL) {
            return setEntryData(getLineData(list), getCandleData(list2));
        }
        LineCandleCombinedData lineCandleCombinedData = new LineCandleCombinedData();
        lineCandleCombinedData.setLineDataSet(xAxisTimeUnit, getXStart(), list, this.circleRadius);
        lineCandleCombinedData.setCandleDataSet(xAxisTimeUnit, getXStart(), list2);
        if (z) {
            setCombinedData(lineCandleCombinedData);
        }
        return lineCandleCombinedData;
    }

    public void setExtraXAxisSpace(float f) {
        this.extraXAxisSpace = f;
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setExtraSpace(f);
        }
    }

    public void setForceGranularity(boolean z) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setForceGranularity(z);
        }
    }

    public void setForceLabelMultipleOfGranularity(boolean z) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setForceLabelMultipleOfGranularity(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineHighLightEnabled(boolean z) {
        if (getLineData() != null) {
            ((LineDataSet) getLineData().getDataSetByIndex(0)).setHighlightEnabled(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineLinearStyle() {
        if (getCombinedData() == null || getCombinedData().getLineData() == null) {
            this.lineStyle = LineDataSet.Mode.LINEAR;
            return;
        }
        LineDataSet lineDataSet = (LineDataSet) getCombinedData().getLineData().getDataSetByIndex(0);
        lineDataSet.setDrawCircles(true);
        lineDataSet.setDrawCircleHole(true);
        lineDataSet.setCircleColor(this.lineColor);
        lineDataSet.setCircleHoleColor(this.lineCircleColor);
        lineDataSet.setCircleRadius(3.0f);
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
    }

    public void setLineTouchable(boolean z) {
        this.lineTouchable = z;
    }

    public void setNeedChangeMonthBar(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).getCandleChartRenderer().setNeedChangeMonthBar(z);
        }
    }

    public void setOnCandleHighestIndexListener(OnCandleHighestAllMiddleIndexListener onCandleHighestAllMiddleIndexListener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).setOnCandleHighestAllMiddleIndexListener(onCandleHighestAllMiddleIndexListener);
        }
    }

    public void setOnlyDrawLine(boolean z, boolean z2) {
        this.lineMode = z;
        this.candleMode = z2;
        setLineTouchable(z);
        setCandleTouchable(z2);
        setLineHighLightEnabled(z);
        setCandleHighlightEnabled(z2);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).getLineChartRenderer().setDrawLineMode(z);
            ((LineCandleCombinedChartRenderer) this.mRenderer).getCandleChartRenderer().setDrawCandleMode(z2);
        }
        invalidate();
    }

    public void setShowYAxisStartLine(boolean z) {
        this.showYAxisStartLine = z;
    }

    public void setTimeXAxisMaximum(long j) {
        TimeUnit timeUnit = this.xAxisTimeUnit;
        if (timeUnit != null) {
            this.xAxis.setAxisMaximum(((float) (timeUnit.timeStampToUnitDouble(j) - this.xStart)) + (getBarWidth() / 2.0f) + this.extraXAxisSpace);
        } else {
            this.xAxis.setAxisMaximum(j);
        }
    }

    public void setTimeXAxisMinimum(TimeUnit timeUnit, long j) {
        setXAxisTimeUnit(timeUnit);
        this.xStart = this.xAxisTimeUnit.timeStampToUnitDouble(j);
        this.xAxis.setAxisMinimum((0.0f - (this.barWidth / 2.0f)) - this.extraXAxisSpace);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float f, float f2) {
        float f3 = this.barWidth;
        float f4 = this.extraXAxisSpace;
        super.setVisibleXRange(f + f3 + (f4 * 2.0f), f2 + f3 + (f4 * 2.0f));
    }

    public void setXAxisLabelCount(int i) {
        getXAxis().setLabelCount(i);
        postInvalidate();
    }

    public void setXAxisOffset(float f, float f2) {
        setBarWidth(f, f2);
    }

    public void setXAxisTimeUnit(TimeUnit timeUnit) {
        this.xAxisTimeUnit = timeUnit;
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setYAxisRightValues(float[] fArr) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setYAxisValues(fArr, false);
        }
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    public CombinedData setYearEntryData(List<TimeStampedData> list, List<TimeStampedCandleEntry> list2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new Entry(getMonthRange(j, list.get(i).getTimestamp()), list.get(i).getY(), list.get(i)));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            TimeStampedCandleEntry timeStampedCandleEntry = list2.get(i2);
            arrayList2.add(new HeartRateCandleEntry(getMonthRange(j, timeStampedCandleEntry.getTimestamp()), timeStampedCandleEntry.getHigh(), timeStampedCandleEntry.getLow(), timeStampedCandleEntry.getMiddleHigh(), timeStampedCandleEntry.getMiddleLow(), timeStampedCandleEntry.getMiddleHighV2(), timeStampedCandleEntry.getMiddleLowV2(), timeStampedCandleEntry));
        }
        LineCandleCombinedData lineCandleCombinedData = new LineCandleCombinedData();
        lineCandleCombinedData.setLineDataSet(arrayList, this.circleRadius);
        lineCandleCombinedData.setCandleDataSet(arrayList2);
        setCombinedData(lineCandleCombinedData);
        return lineCandleCombinedData;
    }

    public void moveToDataX(float f) {
        super.moveViewToX(f);
    }

    @Override // com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.Chart
    public void setData(CombinedData combinedData) {
        super.setData(combinedData);
        invalidate();
    }

    public void setXAxisLabelCount(int i, boolean z) {
        getXAxis().setLabelCount(i, z);
        postInvalidate();
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setYAxisRightValues(float[] fArr, boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setYAxisValues(fArr, z);
        }
    }

    public void setTimeXAxisMinimum(long j) {
        TimeUnit timeUnit = this.xAxisTimeUnit;
        if (timeUnit != null) {
            this.xStart = timeUnit.timeStampToUnitDouble(j);
        }
        this.xAxis.setAxisMinimum((0.0f - (this.barWidth / 2.0f)) - this.extraXAxisSpace);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void setBarWidth(float f) {
        this.barWidth = f;
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof LineCandleCombinedChartRenderer) {
            ((LineCandleCombinedChartRenderer) dataRenderer).setCandleBarDp(f);
        }
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setBarWidth(f);
        }
        super.setBarWidth(f);
    }

    public LineCandleCombinedData setEntryData(List<Entry> list, List<CandleEntry> list2) {
        LineCandleCombinedData lineCandleCombinedData = new LineCandleCombinedData();
        lineCandleCombinedData.setLineDataSet(list, this.circleRadius);
        lineCandleCombinedData.setCandleDataSet(list2);
        setCombinedData(lineCandleCombinedData);
        return lineCandleCombinedData;
    }

    public LineCandleCombinedChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.lineWidth = 1.5f;
        this.limitWidth = 1.3f;
        this.lineMode = true;
        this.candleMode = false;
        this.lineTouchable = false;
        this.candleTouchable = true;
        this.showYAxisStartLine = false;
        this.barWidth = 0.0f;
        this.circleRadius = 1.5f;
        this.xAxisLabelCount = 5;
        this.yAxisLabelCount = 3;
        this.lineStyle = LineDataSet.Mode.HORIZONTAL_BEZIER;
        this.extraXAxisSpace = 0.0f;
        config();
    }

    public LineCandleCombinedChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.lineWidth = 1.5f;
        this.limitWidth = 1.3f;
        this.lineMode = true;
        this.candleMode = false;
        this.lineTouchable = false;
        this.candleTouchable = true;
        this.showYAxisStartLine = false;
        this.barWidth = 0.0f;
        this.circleRadius = 1.5f;
        this.xAxisLabelCount = 5;
        this.yAxisLabelCount = 3;
        this.lineStyle = LineDataSet.Mode.HORIZONTAL_BEZIER;
        this.extraXAxisSpace = 0.0f;
        config();
    }
}
