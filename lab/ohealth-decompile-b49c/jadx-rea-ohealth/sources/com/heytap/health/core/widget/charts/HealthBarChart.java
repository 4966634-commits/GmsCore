package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.IMarker;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.listener.BarLineChartTouchListener;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.SingleBarColorChangeBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarChartAutoScrollTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexValueChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthBarChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthBarChart extends ControllableOffsetBarChart implements ScalingXAxisChart {
    private static final String TAG = "HealthBarChart";
    protected int barColor;
    protected GradientColor barGradientColor;
    protected float barWidth;
    protected float extraXAxisSpace;
    protected boolean lastBarNotEnabled;
    protected float radius;
    protected boolean showYAxisStartLine;
    protected int xAxisLabelCount;
    protected TimeUnit xAxisTimeUnit;
    protected AxisValueFormatter xAxisValueFormatter;
    protected int yAxisLabelCount;
    protected AxisValueFormatter yAxisValueFormatter;

    public HealthBarChart(Context context) {
        this(context, null, 0);
    }

    private boolean handleErrorEntry(List<HealthSingleBarEntry> list) {
        if (list == null) {
            return false;
        }
        Iterator<HealthSingleBarEntry> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                it.remove();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBarWidth$0(float f, NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.UNFOLD) {
            f /= 2.0f;
        }
        setBarWidth(f);
    }

    public void animateMarker(boolean z) {
        f2b.o(CustomChartAnimator.TAG, "animateMarker");
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            ((CustomChartAnimator) chartAnimator).animateMarker(z);
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, android.view.View
    public void computeScroll() {
        ChartTouchListener chartTouchListener = this.mChartTouchListener;
        if (chartTouchListener instanceof HealthBarLineChartTouchListener) {
            ((HealthBarLineChartTouchListener) chartTouchListener).computeScroll();
            return;
        }
        if (chartTouchListener instanceof BarLineChartTouchListener) {
            ((BarLineChartTouchListener) chartTouchListener).computeScroll();
        } else if (chartTouchListener instanceof HealthBarChartAutoScrollTouchListener) {
            ((HealthBarChartAutoScrollTouchListener) chartTouchListener).computeScroll();
        } else if (chartTouchListener instanceof HealthBarChartTouchListener) {
            ((HealthBarChartTouchListener) chartTouchListener).computeScroll();
        }
    }

    public void config() {
        this.barColor = ContextCompat.getColor(getContext(), R$color.lib_core_charts_heart_rate_line_start);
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
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthBarChart.1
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
                AxisValueFormatter axisValueFormatter = HealthBarChart.this.xAxisValueFormatter;
                return axisValueFormatter != null ? axisValueFormatter.getAxisLabel(i, f) : super.getAxisLabel(f, axisBase);
            }
        });
        YAxis axisLeft = getAxisLeft();
        axisLeft.setEnabled(false);
        axisLeft.setDrawAxisLine(false);
        axisLeft.setDrawZeroLine(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawZeroLine(false);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setLabelCount(this.showYAxisStartLine ? this.yAxisLabelCount : this.yAxisLabelCount + 1, true);
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(false);
        axisRight.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthBarChart.2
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
                HealthBarChart healthBarChart = HealthBarChart.this;
                boolean z = healthBarChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = healthBarChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        axisLeft.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.HealthBarChart.3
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
                HealthBarChart healthBarChart = HealthBarChart.this;
                boolean z = healthBarChart.showYAxisStartLine;
                if ((z || i > 0) && (axisValueFormatter = healthBarChart.yAxisValueFormatter) != null) {
                    if (!z) {
                        i--;
                    }
                    return axisValueFormatter.getAxisLabel(i, f);
                }
                return super.getAxisLabel(f, axisBase);
            }
        });
        axisLeft.setGridLineWidth(0.7f);
        axisLeft.setTextSize(10.0f);
        axisRight.setGridLineWidth(0.7f);
        axisRight.setTextSize(10.0f);
        if (ml0.o(getContext())) {
            Context context = getContext();
            int i = R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context, i));
            Context context2 = getContext();
            int i2 = R$color.lib_core_charts_grid_line_night;
            xAxis.setGridColor(ContextCompat.getColor(context2, i2));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i2));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i));
            axisLeft.setGridColor(ContextCompat.getColor(getContext(), i2));
            axisLeft.setTextColor(ContextCompat.getColor(getContext(), i));
        } else {
            Context context3 = getContext();
            int i3 = R$color.lib_core_charts_axis_label;
            xAxis.setTextColor(ContextCompat.getColor(context3, i3));
            Context context4 = getContext();
            int i4 = R$color.lib_core_charts_grid_line;
            xAxis.setGridColor(ContextCompat.getColor(context4, i4));
            axisRight.setGridColor(ContextCompat.getColor(getContext(), i4));
            axisRight.setTextColor(ContextCompat.getColor(getContext(), i3));
            axisLeft.setGridColor(ContextCompat.getColor(getContext(), i4));
            axisLeft.setTextColor(ContextCompat.getColor(getContext(), i3));
        }
        customOffsetsEnabled(true, false, true, false);
        setOffsets(24.0f, 0.0f, 35.0f, 0.0f);
    }

    public void enableForceXAxisStartEndVal() {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setForceStartEndValue(true);
        }
    }

    public void enableFormatXLabelFromLowX() {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof HealthXAxisRenderer) {
            ((HealthXAxisRenderer) xAxisRenderer).enableFormatXLabelFromLowX();
        }
    }

    public void enableLastBarNotDraw() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).enableLastBarNotDraw();
        }
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart
    public float getBarWidth() {
        return this.barWidth;
    }

    public float getExtraXAxisSpace() {
        return this.extraXAxisSpace;
    }

    public float getRadius() {
        return this.radius;
    }

    public float getVisibleRangeMaxValue() {
        return getVisibleRangeMaxValue(true);
    }

    public float getXAxisMaximum() {
        return getXAxis().getAxisMaximum() - (getBarWidth() / 2.0f);
    }

    public float getXAxisMinimum() {
        return getXAxis().getAxisMinimum() + (getBarWidth() / 2.0f);
    }

    @Override // com.heytap.health.core.widget.charts.ScalingXAxisChart
    public TimeUnit getXAxisTimeUnit() {
        return this.xAxisTimeUnit;
    }

    public AxisValueFormatter getXAxisValueFormatter() {
        return this.xAxisValueFormatter;
    }

    public AxisValueFormatter getYAxisValueFormatter() {
        return this.yAxisValueFormatter;
    }

    public void highlightMaxData() {
        highlightMaxData(true);
    }

    public int indexedBinarySearch(@NonNull IDataSet iDataSet, float f) {
        int entryCount = iDataSet.getEntryCount() - 1;
        int i = 0;
        while (i <= entryCount) {
            int i2 = ((entryCount - i) >> 1) + i;
            float x = iDataSet.getEntryForIndex(i2).getX();
            if (x < f) {
                i = i2 + 1;
            } else {
                if (x <= f) {
                    return i2;
                }
                entryCount = i2 - 1;
            }
        }
        return -(i + 1);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new HealthBarChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        this.mAxisRendererLeft = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        this.mAxisRendererRight = new HealthYAxisRenderer(this, this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mXAxisRenderer = new LineCombinedXAxisRenderer(this.mViewPortHandler, this.mXAxis, this.mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.CUSTOM_PERCENT, 0.922f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.WITH_X, 0.0f);
        setForceRadiusHalfBarWidth(true);
    }

    public boolean isLastBarNotEnabled() {
        return this.lastBarNotEnabled;
    }

    public boolean isNeedChangeMonthBar() {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            return ((HealthBarChartRenderer) dataRenderer).isNeedChangeMonthBar();
        }
        return false;
    }

    public void moveToIndex(int i) {
        moveToIndex(i, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarColor(int i) {
        if (this.barColor == i) {
            return;
        }
        this.barColor = i;
        BarData barData = (BarData) getData();
        if (barData == null || barData.getDataSetCount() < 1) {
            return;
        }
        for (T t : barData.getDataSets()) {
            if (t instanceof BarDataSet) {
                ((BarDataSet) t).setColor(i);
            }
        }
        postInvalidate();
    }

    public void setBarData(List<TimeStampedData> list) {
        if (list == null || list.isEmpty()) {
            clear();
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            TimeStampedData timeStampedData = list.get(i);
            arrayList.add(new HealthSingleBarEntry((float) (timeStampedData.getTimestamp() / this.xAxisTimeUnit.getUnit()), timeStampedData.getY(), timeStampedData, timeStampedData.getColor(), timeStampedData.getGradientColor()));
        }
        setEntryList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarGradientColor(GradientColor gradientColor) {
        this.barGradientColor = gradientColor;
        BarData barData = (BarData) getData();
        if (barData == null || barData.getDataSetCount() < 1) {
            return;
        }
        if (gradientColor != null) {
            for (T t : barData.getDataSets()) {
                if (t instanceof BarDataSet) {
                    ((BarDataSet) t).setGradientColors(Collections.singletonList(gradientColor));
                }
            }
        } else {
            for (T t2 : barData.getDataSets()) {
                if (t2 instanceof BarDataSet) {
                    ((BarDataSet) t2).setGradientColors(null);
                }
            }
        }
        postInvalidate();
    }

    public void setBarStyle(BaseBarChartRenderer.BarStyle barStyle) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setBarStyle(barStyle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.ControllableOffsetBarChart
    public void setBarWidth(float f) {
        if (this.barWidth != f) {
            this.barWidth = f;
            if (getData() != 0) {
                ((BarData) getData()).setBarWidth(f);
            }
            XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
            if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
                ((LineCombinedXAxisRenderer) xAxisRenderer).setBarWidth(f);
            }
            super.setBarWidth(f);
        }
    }

    public void setDefaultBatHeightScale(float f) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setDefaultBatHeightScale(f, getAxisRight().mAxisMinimum);
        }
    }

    public void setDrawAllBarShadow(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            ((BaseBarChartRenderer) dataRenderer).setDrawAllShadow(z);
        }
        setDrawBarShadow(z);
    }

    public void setEntryList(List<HealthSingleBarEntry> list) {
        if (!handleErrorEntry(list)) {
            list = new ArrayList<>();
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(list), "health bar data set");
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        barDataSet.setColor(this.barColor);
        GradientColor gradientColor = this.barGradientColor;
        if (gradientColor != null) {
            barDataSet.setGradientColors(Collections.singletonList(gradientColor));
        }
        barDataSet.setHighLightAlpha(0);
        barDataSet.setColor(this.barColor);
        barDataSet.setDrawValues(false);
        barDataSet.setDrawIcons(false);
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(this.barWidth);
        setData(barData);
        postInvalidate();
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
        if (xAxisRenderer instanceof HealthXAxisRenderer) {
            ((HealthXAxisRenderer) xAxisRenderer).setForceGranularity(z);
        }
    }

    public void setForceLabelMultipleOfGranularity(boolean z) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setForceLabelMultipleOfGranularity(z);
        }
    }

    public void setForceRadiusHalfBarWidth(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            ((BaseBarChartRenderer) dataRenderer).setForceRadiusHalfBarWidth(z);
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

    public void setGridLinePos(float[] fArr) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setGridLinePos(fArr);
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

    public void setLstBarNotEnabled(boolean z, int i) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            this.lastBarNotEnabled = z;
            ((HealthBarChartRenderer) dataRenderer).setLstBarNotEnabled(z, i);
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart
    public void setMarker(IMarker iMarker) {
        if (iMarker instanceof MarkerView) {
            ((MarkerView) iMarker).setChartView(this);
        }
        super.setMarker(iMarker);
    }

    public void setNeedChangeMonthBar(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setNeedChangeMonthBar(z);
        }
    }

    public void setOnHighestVisibleIndexValueChangeListener(OnHighestVisibleIndexValueChangeListener onHighestVisibleIndexValueChangeListener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setOnHighestVisibleIndexValueChangeListener(onHighestVisibleIndexValueChangeListener);
        }
    }

    public void setRadius(float f) {
        this.radius = f;
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            ((BaseBarChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelected(int i) {
        BarData barData = (BarData) getData();
        if (barData == null || barData.getDataSetCount() < 1 || !(barData.getDataSetByIndex(0) instanceof BarDataSet)) {
            return;
        }
        BarDataSet barDataSet = (BarDataSet) barData.getDataSetByIndex(0);
        if (i < 0 || i >= barDataSet.getEntryCount()) {
            return;
        }
        highlightValue(((BarEntry) barDataSet.getEntryForIndex(i)).getX(), 0);
    }

    public void setShowBarRoundTop(boolean z) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setShowBarRoundTop(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShowYAxisEndLine(boolean z) {
        BarData barData = (BarData) getData();
        if (barData == null || barData.getDataSetCount() < 1) {
            return;
        }
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawTopGridLine(z);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawTopGridLine(z);
        postInvalidate();
    }

    public void setShowYAxisStartLine(boolean z) {
        if (this.showYAxisStartLine == z) {
            return;
        }
        this.showYAxisStartLine = z;
        ((HealthYAxisRenderer) this.mAxisRendererRight).setDrawZeroGridLine(z);
        ((HealthYAxisRenderer) this.mAxisRendererLeft).setDrawZeroGridLine(z);
        postInvalidate();
    }

    public void setSingleBarColorChangeBean(SingleBarColorChangeBean singleBarColorChangeBean) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setSingleBarColorChangeBean(singleBarColorChangeBean);
        }
    }

    public void setUseDefaultLabelPosition(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setUseDefaultLabelPosition(z);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setUseDefaultLabelPosition(z);
        }
    }

    public void setVibrate(boolean z) {
        ChartTouchListener chartTouchListener = this.mChartTouchListener;
        if (chartTouchListener instanceof HealthBarLineChartTouchListener) {
            ((HealthBarLineChartTouchListener) chartTouchListener).setVibrate(z);
        } else if (chartTouchListener instanceof HealthBarChartAutoScrollTouchListener) {
            ((HealthBarChartAutoScrollTouchListener) chartTouchListener).setVibrate(z);
        } else if (chartTouchListener instanceof HealthBarChartTouchListener) {
            ((HealthBarChartTouchListener) chartTouchListener).setVibrate(z);
        }
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRange(float f, float f2) {
        float f3 = this.barWidth;
        float f4 = this.extraXAxisSpace;
        super.setVisibleXRange(f + f3 + (f4 * 2.0f), f2 + f3 + (f4 * 2.0f));
    }

    public void setXAxisLabelCount(int i) {
        if (this.xAxisLabelCount == i) {
            return;
        }
        this.xAxisLabelCount = i;
        getXAxis().setLabelCount(i, true);
        postInvalidate();
    }

    public void setXAxisLabelOffsetX(float f) {
        XAxisRenderer xAxisRenderer = this.mXAxisRenderer;
        if (xAxisRenderer instanceof LineCombinedXAxisRenderer) {
            ((LineCombinedXAxisRenderer) xAxisRenderer).setLabelOffsetX(f);
        }
    }

    public void setXAxisMaximum(float f) {
        getXAxis().setAxisMaximum(f + (getBarWidth() / 2.0f) + this.extraXAxisSpace);
        postInvalidate();
    }

    public void setXAxisMinimum(float f) {
        getXAxis().setAxisMinimum((f - (getBarWidth() / 2.0f)) - this.extraXAxisSpace);
        postInvalidate();
    }

    @Override // com.heytap.health.core.widget.charts.ScalingXAxisChart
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
            getAxisLeft().setLabelCount(i, true);
        } else {
            int i2 = i + 1;
            getAxisRight().setLabelCount(i2, true);
            getAxisLeft().setLabelCount(i2, true);
        }
        postInvalidate();
    }

    public void setYAxisMaximum(float f) {
        getAxisRight().setAxisMaximum(f);
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof HealthBarChartRenderer) {
            ((HealthBarChartRenderer) dataRenderer).setMaxY(f);
        }
        postInvalidate();
    }

    public void setYAxisMinimum(float f) {
        getAxisRight().setAxisMinimum(f);
        postInvalidate();
    }

    public void setYAxisValueFormatter(AxisValueFormatter axisValueFormatter) {
        this.yAxisValueFormatter = axisValueFormatter;
    }

    public void setYInterval(float f) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer).setInterval(f, false);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof BaseYAxisRenderer) {
            ((BaseYAxisRenderer) yAxisRenderer2).setInterval(f, false);
        }
    }

    public void setYLabelsIndent(boolean z) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer).setYLabelsIndent(z);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererLeft;
        if (yAxisRenderer2 instanceof HealthYAxisRenderer) {
            ((HealthYAxisRenderer) yAxisRenderer2).setYLabelsIndent(z);
        }
    }

    public void showLimitLine(float f, String str, int i) {
        LimitLine limitLine = new LimitLine(f, str);
        limitLine.setLineWidth(0.7f);
        limitLine.setLineColor(i);
        limitLine.setTextColor(i);
        limitLine.enableDashedLine(UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f), 0.0f);
        getAxisRight().setDrawLimitLinesBehindData(true);
        getAxisRight().removeAllLimitLines();
        getAxisRight().addLimitLine(limitLine);
        notifyDataSetChanged();
        invalidate();
    }

    public HealthBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getVisibleRangeMaxValue(boolean z) {
        float lowestVisibleX = getLowestVisibleX();
        float highestVisibleX = getHighestVisibleX();
        if (!z && ((int) highestVisibleX) % 24 == 0) {
            highestVisibleX -= 1.0f;
        }
        IDataSet iDataSet = (IDataSet) ((BarData) getData()).getDataSets().get(0);
        int iIndexedBinarySearch = indexedBinarySearch(iDataSet, lowestVisibleX);
        int iIndexedBinarySearch2 = indexedBinarySearch(iDataSet, highestVisibleX);
        if (iIndexedBinarySearch < 0) {
            iIndexedBinarySearch = Math.abs(iIndexedBinarySearch) - 5;
        }
        if (iIndexedBinarySearch2 < 0) {
            iIndexedBinarySearch2 = Math.abs(iIndexedBinarySearch2) + 5;
        }
        int iMin = Math.min(iDataSet.getEntryCount() - 1, iIndexedBinarySearch2);
        float f = 0.0f;
        for (int iMax = Math.max(0, iIndexedBinarySearch); iMax <= iMin; iMax++) {
            float x = iDataSet.getEntryForIndex(iMax).getX();
            if (x > lowestVisibleX && x < highestVisibleX) {
                float y = ((TimeStampedData) iDataSet.getEntryForIndex(iMax).getData()).getY();
                if (y >= f) {
                    f = y;
                }
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float highlightMaxData(boolean z) {
        float lowestVisibleX = getLowestVisibleX();
        float highestVisibleX = getHighestVisibleX();
        if (!z && ((int) highestVisibleX) % 24 == 0) {
            highestVisibleX -= 1.0f;
        }
        int i = 0;
        IDataSet iDataSet = (IDataSet) ((BarData) getData()).getDataSets().get(0);
        int iIndexedBinarySearch = indexedBinarySearch(iDataSet, lowestVisibleX);
        int iIndexedBinarySearch2 = indexedBinarySearch(iDataSet, highestVisibleX);
        if (iIndexedBinarySearch < 0) {
            iIndexedBinarySearch = Math.abs(iIndexedBinarySearch) - 5;
        }
        if (iIndexedBinarySearch2 < 0) {
            iIndexedBinarySearch2 = Math.abs(iIndexedBinarySearch2) + 5;
        }
        int iMin = Math.min(iDataSet.getEntryCount() - 1, iIndexedBinarySearch2);
        float f = 0.0f;
        for (int iMax = Math.max(0, iIndexedBinarySearch); iMax <= iMin; iMax++) {
            float x = iDataSet.getEntryForIndex(iMax).getX();
            if (x > lowestVisibleX && x < highestVisibleX) {
                float y = ((TimeStampedData) iDataSet.getEntryForIndex(iMax).getData()).getY();
                if (y >= f) {
                    i = iMax;
                    f = y;
                }
            }
        }
        setSelected(i);
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void moveToIndex(int i, float f) {
        BarData barData = (BarData) getData();
        if (barData == null || barData.getDataSetCount() < 1 || !(barData.getDataSetByIndex(0) instanceof BarDataSet)) {
            return;
        }
        BarDataSet barDataSet = (BarDataSet) barData.getDataSetByIndex(0);
        if (i < 0 || i >= barDataSet.getEntryCount()) {
            return;
        }
        moveViewToX(((BarEntry) barDataSet.getEntryForIndex(i)).getX() + f);
    }

    public HealthBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.barWidth = 0.85f;
        this.radius = 0.0f;
        this.yAxisLabelCount = 2;
        this.xAxisLabelCount = 5;
        this.showYAxisStartLine = false;
        this.xAxisTimeUnit = TimeUnit.ORIGINAL;
        this.extraXAxisSpace = 0.0f;
        config();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBarWidth(final float f, Context context) {
        if (context instanceof LifecycleOwner) {
            a.m(context).p().observe((LifecycleOwner) context, new Observer() { // from class: com.oplus.aiunit.vision.qs8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.lambda$setBarWidth$0(f, (NearUIConfig.Status) obj);
                }
            });
        } else {
            setBarWidth(f);
        }
    }
}
