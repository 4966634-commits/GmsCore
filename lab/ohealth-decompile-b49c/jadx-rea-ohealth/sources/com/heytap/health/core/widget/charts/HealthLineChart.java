package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.IMarker;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.BarLineChartTouchListener;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.heytap.health.core.widget.charts.components.markerview.ValueMarkerView;
import com.heytap.health.core.widget.charts.data.HealthLineDataSet;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.ValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.lib_chart.R$drawable;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthLineChart extends ControllableOffsetLineChart implements IFillFormatter, ScalingXAxisChart {
    private static final String TAG = "HealthLineChart";
    protected boolean borderCompatibility;
    protected int circleColor;
    protected float circleRadius;
    protected boolean drawLineCircle;
    protected Drawable fillDrawable;
    protected int lineColor;
    protected GradientColor lineGradientColor;
    protected LineDataSet.Mode lineMode;
    protected float lineWidth;
    protected boolean showYAxisStartLine;
    protected ValueFormatter<Entry> valueMarkerFormatter;
    private int[] valueMarkerIndexes;
    private final ArrayList<ValueMarkerView> valueMarkers;
    private float visibleXOffset;
    protected int xAxisLabelCount;
    protected TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    protected int yAxisLabelCount;
    protected AxisValueFormatter yAxisValueFormatter;

    public HealthLineChart(Context context) {
        this(context, null);
    }

    private void configYAxis(YAxis yAxis) {
        yAxis.setDrawAxisLine(false);
        yAxis.setDrawZeroLine(false);
        yAxis.setAxisMinimum(0.0f);
        yAxis.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        yAxis.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthLineChart.2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                if (HealthLineChart.this.yAxisValueFormatter == null) {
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
                HealthLineChart healthLineChart = HealthLineChart.this;
                boolean z = healthLineChart.showYAxisStartLine;
                if (!z && i <= 0) {
                    return super.getAxisLabel(f, axisBase);
                }
                if (!z) {
                    i--;
                }
                return healthLineChart.yAxisValueFormatter.getAxisLabel(i, f);
            }
        });
        Context context = getContext();
        int i = R$color.lib_core_charts_grid_line;
        yAxis.setGridColor(ContextCompat.getColor(context, i));
        yAxis.setGridLineWidth(0.7f);
        Context context2 = getContext();
        int i2 = R$color.lib_core_charts_axis_label;
        yAxis.setTextColor(ContextCompat.getColor(context2, i2));
        yAxis.setTextSize(10.0f);
        if (ml0.o(getContext())) {
            yAxis.setGridColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_grid_line_night));
            yAxis.setTextColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_axis_label_night));
        } else {
            yAxis.setGridColor(ContextCompat.getColor(getContext(), i));
            yAxis.setTextColor(ContextCompat.getColor(getContext(), i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$setMarkedValues$0(Entry entry) {
        ValueFormatter<Entry> valueFormatter = this.valueMarkerFormatter;
        return valueFormatter != null ? valueFormatter.getFormattedValue(entry) : d3d.g(entry.getY());
    }

    public void animateWaveY() {
        animateY(AnimatorUtil.getDetailAnimateDur());
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.BarLineChartBase, android.view.View
    public void computeScroll() {
        ChartTouchListener chartTouchListener = this.mChartTouchListener;
        if (chartTouchListener instanceof HealthBarLineChartTouchListener) {
            ((HealthBarLineChartTouchListener) chartTouchListener).computeScroll();
        } else if (chartTouchListener instanceof BarLineChartTouchListener) {
            ((BarLineChartTouchListener) chartTouchListener).computeScroll();
        }
    }

    public void config() {
        if (ml0.o(getContext())) {
            this.lineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_day_night);
            this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill_night);
        } else {
            this.lineColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_day);
            this.fillDrawable = ContextCompat.getDrawable(getContext(), R$drawable.lib_core_charts_heart_rate_line_chart_fill);
        }
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(this.showYAxisStartLine);
        setScaleEnabled(false);
        setHighlightPerTapEnabled(false);
        setHighlightPerDragEnabled(false);
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        XAxis xAxis = getXAxis();
        xAxis.setDrawLabels(true);
        xAxis.setDrawAxisLine(false);
        xAxis.setAvoidFirstLastClipping(true);
        xAxis.setLabelCount(this.xAxisLabelCount);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextSize(10.0f);
        xAxis.setGridLineWidth(0.7f);
        xAxis.setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f));
        xAxis.setValueFormatter(new com.github.mikephil.charting.formatter.ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthLineChart.1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getAxisLabel(float f, AxisBase axisBase) {
                if (HealthLineChart.this.xAxisValueFormatter == null) {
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
                return HealthLineChart.this.xAxisValueFormatter.getAxisLabel(i, f);
            }
        });
        if (ml0.o(getContext())) {
            xAxis.setGridColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_grid_line_night));
            xAxis.setTextColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_axis_label_night));
        } else {
            xAxis.setGridColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_grid_line));
            xAxis.setTextColor(ContextCompat.getColor(getContext(), R$color.lib_core_charts_axis_label));
        }
        configYAxis(getAxisRight());
        configYAxis(getAxisLeft());
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(false);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawZeroGridLine(false);
        getAxisLeft().setEnabled(false);
        setUnbindEnabled(true);
        customOffsetsEnabled(true, false, true, false);
        setOffsets(16.0f, 0.0f, 35.0f, 0.0f);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    public void drawValueMarkers(Canvas canvas) {
        T t;
        Entry entryForIndex;
        int[] iArr = this.valueMarkerIndexes;
        if (iArr == null || iArr.length < 1 || (t = this.mData) == 0 || ((LineData) t).getDataSetCount() < 1) {
            return;
        }
        int i = 0;
        ?? dataSetByIndex = ((LineData) this.mData).getDataSetByIndex(0);
        if (dataSetByIndex == 0 || dataSetByIndex.getEntryCount() < 1) {
            return;
        }
        Transformer transformer = getTransformer(YAxis.AxisDependency.RIGHT);
        while (true) {
            int[] iArr2 = this.valueMarkerIndexes;
            if (i >= iArr2.length) {
                return;
            }
            int i2 = iArr2[i];
            if (i2 >= 0 && i2 < dataSetByIndex.getEntryCount() && (entryForIndex = dataSetByIndex.getEntryForIndex(i2)) != null && i2 <= dataSetByIndex.getEntryCount() * this.mAnimator.getPhaseX()) {
                MPPointD pixelForValues = transformer.getPixelForValues(entryForIndex.getX(), entryForIndex.getY());
                if (this.mViewPortHandler.isInBounds((float) pixelForValues.x, (float) pixelForValues.y)) {
                    ValueMarkerView valueMarkerView = this.valueMarkers.get(i);
                    valueMarkerView.setBackgroundColor(this.lineColor);
                    valueMarkerView.setOffsetY(-UIUtil.dip(getContext(), this.lineWidth + 2.0f));
                    valueMarkerView.refreshContent(entryForIndex, null);
                    valueMarkerView.draw(canvas, (float) pixelForValues.x, (float) pixelForValues.y);
                    MPPointD.recycleInstance(pixelForValues);
                }
            }
            i++;
        }
    }

    public float getCircleRadius() {
        return this.circleRadius;
    }

    public Drawable getFillDrawable() {
        return this.fillDrawable;
    }

    @Override // com.github.mikephil.charting.formatter.IFillFormatter
    public float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        return getAxisRight().getAxisMinimum();
    }

    public GradientColor getLineGradientColor() {
        return this.lineGradientColor;
    }

    public float getLineWidth() {
        return this.lineWidth;
    }

    public float getVisibleXOffset() {
        return this.visibleXOffset;
    }

    @Override // com.heytap.health.core.widget.charts.ScalingXAxisChart
    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public AxisValueFormatter getXAxisValueFormatter() {
        return this.xAxisValueFormatter;
    }

    public HealthYAxisRenderer getYAxisRenderer() {
        return (HealthYAxisRenderer) this.mAxisRendererRight;
    }

    public AxisValueFormatter getYAxisValueFormatter() {
        return this.yAxisValueFormatter;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetLineChart, com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new HealthLineChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new HealthXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
    }

    public boolean isBorderCompatibility() {
        return this.borderCompatibility;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawValueMarkers(canvas);
    }

    public void setAvoidLastClipping() {
        getXAxis().setAvoidFirstLastClipping(true);
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof HealthXAxisRenderer) {
            ((HealthXAxisRenderer) xAxisRenderer).setAvoidLastClipping(true);
        }
    }

    public void setBorderCompatibility(boolean z) {
        this.borderCompatibility = z;
    }

    public void setCircleRadius(float f) {
        this.circleRadius = f;
    }

    public void setData(List<? extends TimeStampedData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        float f = getAxisRight().mAxisMinimum;
        for (TimeStampedData timeStampedData : list) {
            if (timeStampedData.getY() < f && timeStampedData.getY() != 0.0f) {
                timeStampedData.setY(f);
            }
            arrayList.add(new Entry((float) (timeStampedData.getTimestamp() / this.xAxisTimeUnit.getUnit()), timeStampedData.getY(), timeStampedData));
        }
        setEntryList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawCircle(boolean z, float f, int i) {
        this.drawLineCircle = z;
        this.circleRadius = f;
        if (!z || getData() == 0 || ((LineData) getData()).getDataSets().size() <= 0) {
            return;
        }
        LineDataSet lineDataSet = (LineDataSet) ((LineData) getData()).getDataSetByIndex(0);
        lineDataSet.setDrawCircles(true);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setCircleRadius(f);
        lineDataSet.setCircleColor(i);
    }

    public void setEntryList(List<Entry> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        HealthLineDataSet healthLineDataSet = new HealthLineDataSet(list, "Health line chart data set");
        healthLineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        healthLineDataSet.setDrawIcons(false);
        healthLineDataSet.setDrawValues(false);
        healthLineDataSet.setDrawHighlightIndicators(false);
        healthLineDataSet.setDrawCircleHole(false);
        healthLineDataSet.setDrawCircles(list.size() == 1);
        float f = this.circleRadius;
        if (f > 0.0f) {
            healthLineDataSet.setCircleRadius(f);
        }
        healthLineDataSet.setCircleColor(this.lineColor);
        healthLineDataSet.setLineWidth(this.lineWidth);
        healthLineDataSet.setMode(this.lineMode);
        healthLineDataSet.setColor(this.lineColor);
        if (this.fillDrawable != null) {
            healthLineDataSet.setDrawFilled(true);
            healthLineDataSet.setFillFormatter(this);
            healthLineDataSet.setFillDrawable(this.fillDrawable);
        } else {
            healthLineDataSet.setDrawFilled(false);
        }
        setData((HealthLineChart) new LineData(healthLineDataSet));
        postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFillDrawable(Drawable drawable) {
        this.fillDrawable = drawable;
        if (getData() != 0) {
            ((LineDataSet) ((LineData) getData()).getDataSetByIndex(0)).setFillDrawable(drawable);
        }
    }

    public void setForceGranularity(boolean z) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof HealthXAxisRenderer) {
            ((HealthXAxisRenderer) xAxisRenderer).setForceGranularity(z);
        }
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineColor(int i) {
        if (this.lineColor != i) {
            this.lineColor = i;
            if (getData() == 0 || ((LineData) getData()).getDataSetCount() <= 0) {
                return;
            }
            for (T t : ((LineData) getData()).getDataSets()) {
                if (t instanceof LineDataSet) {
                    ((LineDataSet) t).setColor(i);
                }
            }
            postInvalidate();
        }
    }

    public void setLineGradientColor(GradientColor gradientColor) {
        this.lineGradientColor = gradientColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineMode(LineDataSet.Mode mode) {
        this.lineMode = mode;
        if (getData() == 0 || ((LineData) getData()).getDataSets().size() <= 0) {
            return;
        }
        ((LineDataSet) ((LineData) getData()).getDataSetByIndex(0)).setMode(mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineWidth(float f) {
        if (this.lineWidth == f) {
            return;
        }
        this.lineWidth = f;
        if (getData() == 0 || ((LineData) getData()).getDataSetCount() <= 0) {
            return;
        }
        for (T t : ((LineData) getData()).getDataSets()) {
            if (t instanceof LineDataSet) {
                ((LineDataSet) t).setLineWidth(f);
            }
        }
        invalidate();
    }

    public void setMarkedValues(int[] iArr) {
        this.valueMarkerIndexes = iArr;
        if (iArr == null) {
            this.valueMarkers.clear();
        } else {
            int size = this.valueMarkers.size();
            int[] iArr2 = this.valueMarkerIndexes;
            if (size < iArr2.length) {
                int length = iArr2.length - this.valueMarkers.size();
                for (int i = 0; i < length; i++) {
                    this.valueMarkers.add(new ValueMarkerView(getContext(), new ValueFormatter() { // from class: com.oplus.aiunit.vision.by8
                        @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
                        public final String getFormattedValue(Object obj) {
                            return this.a.lambda$setMarkedValues$0((Entry) obj);
                        }
                    }));
                }
            }
        }
        postInvalidate();
    }

    @Override // com.github.mikephil.charting.charts.Chart
    public void setMarker(IMarker iMarker) {
        if (iMarker instanceof MarkerView) {
            ((MarkerView) iMarker).setChartView(this);
        }
        super.setMarker(iMarker);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.github.mikephil.charting.data.Entry] */
    public void setSelected(int i) {
        LineData lineData = (LineData) getData();
        if (lineData == null || lineData.getDataSetCount() < 1 || !(lineData.getDataSetByIndex(0) instanceof LineDataSet)) {
            return;
        }
        LineDataSet lineDataSet = (LineDataSet) lineData.getDataSetByIndex(0);
        if (i < 0 || i >= lineDataSet.getEntryCount()) {
            return;
        }
        highlightValue(lineDataSet.getEntryForIndex(i).getX(), 0);
    }

    public void setShowYAxisStartLine(boolean z) {
        if (this.showYAxisStartLine == z) {
            return;
        }
        this.showYAxisStartLine = z;
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(z);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawZeroGridLine(z);
        invalidate();
    }

    public void setValueMarkerFormatter(ValueFormatter<Entry> valueFormatter) {
        this.valueMarkerFormatter = valueFormatter;
    }

    public void setVisibleXOffset(float f) {
        this.visibleXOffset = f;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float f, float f2) {
        float f3 = this.visibleXOffset;
        super.setVisibleXRange(f + f3, f2 + f3);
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
        getXAxis().setAxisMaximum(f);
        postInvalidate();
    }

    public void setXAxisMinimum(float f) {
        getXAxis().setAxisMinimum(f);
        postInvalidate();
    }

    @Override // com.heytap.health.core.widget.charts.ScalingXAxisChart
    public void setXAxisTimeUnit(@NonNull TimeUnit timeUnit) {
        this.xAxisTimeUnit = timeUnit;
    }

    public void setXAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.xAxisValueFormatter = axisValueFormatter;
    }

    public void setXCutInterval(float f) {
        ((HealthLineChartRenderer) getRenderer()).setXCutInterval(f);
    }

    public void setYAxisLabelCount(int i) {
        if (this.yAxisLabelCount == i) {
            return;
        }
        this.yAxisLabelCount = i;
        if (this.showYAxisStartLine) {
            getAxisRight().setLabelCount(i, true);
            getAxisLeft().setLabelCount(i, true);
        } else {
            int i2 = i + 1;
            getAxisRight().setLabelCount(i2, true);
            getAxisLeft().setLabelCount(i2, true);
        }
        invalidate();
    }

    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
        getAxisLeft().setAxisMaximum(f);
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
        getAxisLeft().setAxisMinimum(f);
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetLineChart
    public void setYAxisValues(float[] fArr) {
        if (getRendererRightYAxis() instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) getRendererRightYAxis()).setYAxisValues(fArr);
        }
    }

    public HealthLineChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HealthLineChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lineWidth = 1.5f;
        this.yAxisLabelCount = 3;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.circleRadius = 0.0f;
        this.lineMode = LineDataSet.Mode.HORIZONTAL_BEZIER;
        this.drawLineCircle = false;
        this.borderCompatibility = true;
        this.valueMarkerIndexes = null;
        this.valueMarkers = new ArrayList<>();
        this.visibleXOffset = 0.0f;
        config();
    }

    public void setShowYAxisStartLine(boolean z, boolean z2) {
        if (this.showYAxisStartLine == z) {
            return;
        }
        this.showYAxisStartLine = z;
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(z);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawZeroGridLine(z);
        if (z2) {
            invalidate();
        }
    }
}
