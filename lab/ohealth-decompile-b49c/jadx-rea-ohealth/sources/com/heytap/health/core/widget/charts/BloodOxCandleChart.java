package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010%\u001a\u00020\u0016H\u0014J\u001c\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010*\u001a\u00020\u0016H\u0014J\u0010\u0010+\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\nH\u0016J\u0016\u0010.\u001a\u00020\u00162\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0016J\u0016\u00102\u001a\u00020\u00162\f\u00103\u001a\b\u0012\u0004\u0012\u00020400H\u0016J\u0010\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\rH\u0016J\u000e\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\rJ\u000e\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\rJ\u0010\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\rH\u0016J\u0010\u0010=\u001a\u00020\u00162\b\u0010>\u001a\u0004\u0018\u00010?J\u0010\u0010@\u001a\u00020\u00162\b\u0010>\u001a\u0004\u0018\u00010AJ\u0010\u0010B\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010DJ\u0010\u0010E\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010DJ\u000e\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u001cJ\u000e\u0010H\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u001cJ\u0006\u0010J\u001a\u00020\u001cR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R9\u0010\u0010\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR7\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\u001a\u0010 \u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006K"}, d2 = {"Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "Lcom/heytap/health/core/widget/charts/HeartRateBarChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "fixedYMin", "", "spo2RangeStr", "", "onChartScrolledCallback", "Lkotlin/Function1;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "Lkotlin/ParameterName;", "name", "state", "", "getOnChartScrolledCallback", "()Lkotlin/jvm/functions/Function1;", "setOnChartScrolledCallback", "(Lkotlin/jvm/functions/Function1;)V", "onMarkerViewVisibleChange", "", "visible", "getOnMarkerViewVisibleChange", "setOnMarkerViewVisibleChange", "selectedIndex", "getSelectedIndex", "()I", "setSelectedIndex", "(I)V", "init", "getDrawTextCentreHeight", "paint", "Landroid/graphics/Paint;", "str", DBTableConstants.BreathRateTable.CONFIG, "setSpo2RangeStr", "setSelected", "index", "setHeartRateData", "data", "", "Lcom/heytap/health/core/widget/charts/data/HeartRateData;", "setEntryList", "entryList", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "setYAxisMinimum", "min", "setYAxisLabel", "minValue", "setWarnNumber", "warnNumber", "setRadius", "radius", "setOnHighestVisibleIndexChangeListener", "listener", "Lcom/heytap/health/core/widget/charts/listener/OnHighestVisibleIndexChangeListener;", "setOnLowestVisibleIndexChangeListener", "Lcom/heytap/health/core/widget/charts/listener/OnLowestVisibleIndexChangeListener;", "setNormalGradientColor", "color", "Lcom/github/mikephil/charting/model/GradientColor;", "setUrgentGradientColor", "setLimitLabelStyleSameAsAxis", "limitLabelStyleSameAsAxis", "setNeedChangeMonthBar", "needChangeMonthBar", "isAnimate", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BloodOxCandleChart extends HeartRateBarChart {
    private final float fixedYMin;

    @Nullable
    private Function1<? super ChartScrollState, Unit> onChartScrolledCallback;

    @Nullable
    private Function1<? super Boolean, Unit> onMarkerViewVisibleChange;
    private int selectedIndex;

    @Nullable
    private String spo2RangeStr;

    public BloodOxCandleChart(@Nullable Context context) {
        super(context);
        this.fixedYMin = 70.0f;
        this.selectedIndex = -1;
    }

    private final float getDrawTextCentreHeight(Paint paint, String str) {
        Rect rect = new Rect();
        Intrinsics.checkNotNull(paint);
        Intrinsics.checkNotNull(str);
        paint.getTextBounds(str, 0, str.length(), rect);
        float fAbs = Math.abs(rect.top) + rect.bottom;
        return fAbs + (fAbs / 2);
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart, com.heytap.health.core.widget.charts.HealthCandleStickChart
    public void config() {
        super.config();
        YAxisRenderer yAxisRenderer = this.mAxisRendererRight;
        Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
        ((HealthYAxisRenderer) yAxisRenderer).setDrawZeroGridLine(this.showYAxisStartLine);
        int[][] iArr = ml0.o(getContext()) ? new int[][]{new int[]{R$color.lib_core_charts_blood_ox_candle_warn_start_color_night, R$color.lib_core_charts_blood_ox_candle_warn_end_color_night}, new int[]{R$color.lib_core_charts_blood_ox_candle_normal_start_color_night, R$color.lib_core_charts_blood_ox_candle_normal_end_color_night}} : new int[][]{new int[]{R$color.lib_core_charts_blood_ox_candle_warn_start_color, R$color.lib_core_charts_blood_ox_candle_warn_end_color}, new int[]{R$color.lib_core_charts_blood_ox_candle_normal_start_color, R$color.lib_core_charts_blood_ox_candle_normal_end_color}};
        int length = iArr.length;
        GradientColor[] gradientColorArr = new GradientColor[length];
        for (int i = 0; i < length; i++) {
            gradientColorArr[i] = new GradientColor(ContextCompat.getColor(getContext(), iArr[i][0]), ContextCompat.getColor(getContext(), iArr[i][1]));
        }
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
        BloodOxCandleChartRenderer bloodOxCandleChartRenderer = (BloodOxCandleChartRenderer) dataRenderer;
        bloodOxCandleChartRenderer.setWarnGradientColor((GradientColor) ArraysKt.getOrNull(gradientColorArr, 0));
        bloodOxCandleChartRenderer.setNormalGradientColor((GradientColor) ArraysKt.getOrNull(gradientColorArr, 1));
        DataRenderer dataRenderer2 = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
        ((BloodOxCandleChartRenderer) dataRenderer2).setForceCandleHeightBiggerThanWidth(true);
        customOffsetsEnabled(true, true, true, true);
        setOffsets(0.0f, 78.0f, 34.0f, 22.0f);
        setWarnNumber(90.0f);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{UIUtil.dip(getContext(), 3.67f), UIUtil.dip(getContext(), 3.67f)}, 0.0f);
        XAxis xAxis = getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(getContext().getColor(com.heytap.health.base.R$color.lib_base_color_nx_transparence));
        xAxis.setGranularity(1.0f);
        xAxis.setYOffset(8.0f);
        xAxis.setDrawGridLines(true);
        xAxis.setGridDashedLine(dashPathEffect);
        xAxis.setGridLineWidth(0.6f);
        if (getRendererXAxis() instanceof HealthXAxisRenderer) {
            XAxisRenderer rendererXAxis = getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis).setForceGranularity(true);
            float fA = oth.a(getContext(), 294.0f);
            XAxisRenderer rendererXAxis2 = getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis2).setGridLinePos(new float[]{0.3f, (fA - 0.3f) / 2, fA});
        }
        enableFormatXLabelFromLowX();
        YAxis axisRight = getAxisRight();
        axisRight.setAxisMaximum(100.0f);
        axisRight.setXOffset(17.0f);
        axisRight.setDrawGridLines(true);
        axisRight.setGridDashedLine(dashPathEffect);
        axisRight.setGridLineWidth(0.6f);
        setHighlightPerDragEnabled(true);
        setHighlightPerTapEnabled(true);
    }

    @Nullable
    public final Function1<ChartScrollState, Unit> getOnChartScrolledCallback() {
        return this.onChartScrolledCallback;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnMarkerViewVisibleChange() {
        return this.onMarkerViewVisibleChange;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart, com.heytap.health.core.widget.charts.HealthCandleStickChart, com.heytap.health.core.widget.charts.ControllableOffsetCandleChart, com.github.mikephil.charting.charts.CandleStickChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new BloodOxCandleChartRenderer(this, this.mAnimator, this.mViewPortHandler);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
    }

    public final boolean isAnimate() {
        ChartAnimator chartAnimator = this.mAnimator;
        if (!(chartAnimator instanceof CustomChartAnimator)) {
            return false;
        }
        Intrinsics.checkNotNull(chartAnimator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
        return ((CustomChartAnimator) chartAnimator).isAnimate();
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setEntryList(@NotNull List<? extends HealthCandleEntry> entryList) {
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        int size = entryList.size();
        float low = 100.0f;
        for (int i = 0; i < size; i++) {
            if (entryList.get(i).getLow() < low) {
                low = entryList.get(i).getLow();
            }
        }
        getAxisRight().setLabelCount(4, true);
        super.setEntryList(entryList);
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setHeartRateData(@NotNull List<? extends HeartRateData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            clear();
            return;
        }
        LinkedList linkedList = new LinkedList();
        int size = data.size();
        float f = 100.0f;
        for (int i = 0; i < size; i++) {
            HeartRateData heartRateData = data.get(i);
            float fMin = Math.min(heartRateData.getMinimum(), heartRateData.getMaximum());
            float fMax = Math.max(heartRateData.getMinimum(), heartRateData.getMaximum());
            if (fMin < f) {
                f = fMin;
            }
            linkedList.add(new HealthCandleEntry((float) (this.xAxisTimeUnit.timeStampToUnitDouble(heartRateData.getTimestamp()) - this.xStart), fMin, fMax, heartRateData));
        }
        setEntryList(linkedList);
    }

    public final void setLimitLabelStyleSameAsAxis(boolean limitLabelStyleSameAsAxis) {
        YAxisRenderer yAxisRenderer = this.mAxisRendererLeft;
        if (yAxisRenderer instanceof HealthYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
            ((HealthYAxisRenderer) yAxisRenderer).setLimitLabelStyleSameAsAxis(limitLabelStyleSameAsAxis);
        }
        YAxisRenderer yAxisRenderer2 = this.mAxisRendererRight;
        if (yAxisRenderer2 instanceof HealthYAxisRenderer) {
            Intrinsics.checkNotNull(yAxisRenderer2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthYAxisRenderer");
            ((HealthYAxisRenderer) yAxisRenderer2).setLimitLabelStyleSameAsAxis(limitLabelStyleSameAsAxis);
        }
    }

    public final void setNeedChangeMonthBar(boolean needChangeMonthBar) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setNeedChangeMonthBar(needChangeMonthBar);
        }
    }

    public final void setNormalGradientColor(@Nullable GradientColor color) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setNormalGradientColor(color);
        }
    }

    public final void setOnChartScrolledCallback(@Nullable Function1<? super ChartScrollState, Unit> function1) {
        this.onChartScrolledCallback = function1;
    }

    public final void setOnHighestVisibleIndexChangeListener(@Nullable OnHighestVisibleIndexChangeListener listener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setOnHighestVisibleIndexChangeListener(listener);
        }
    }

    public final void setOnLowestVisibleIndexChangeListener(@Nullable OnLowestVisibleIndexChangeListener listener) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setOnLowestVisibleIndexChangeListener(listener);
        }
    }

    public final void setOnMarkerViewVisibleChange(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onMarkerViewVisibleChange = function1;
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setRadius(float radius) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setRadius(Utils.convertDpToPixel(radius));
        }
    }

    @Override // com.heytap.health.core.widget.charts.HealthCandleStickChart
    public void setSelected(int index) {
        this.selectedIndex = index;
        super.setSelected(index);
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void setSpo2RangeStr(@Nullable String spo2RangeStr) {
        this.spo2RangeStr = spo2RangeStr;
    }

    public final void setUrgentGradientColor(@Nullable GradientColor color) {
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setUrgentGradientColor(color);
        }
    }

    public final void setWarnNumber(float warnNumber) {
        if (warnNumber > 100.0f || warnNumber < this.fixedYMin) {
            return;
        }
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BloodOxCandleChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BloodOxCandleChartRenderer");
            ((BloodOxCandleChartRenderer) dataRenderer).setWarnNumber(warnNumber);
        }
    }

    public final void setYAxisLabel(float minValue) {
        setShowYAxisStartLine(true);
        if (minValue >= 90.0f || minValue == 0.0f) {
            setYAxisLabelCount(2);
            setYAxisMinimum(90.0f);
            setYAxisValues(new float[]{90.0f, 95.0f, 100.0f});
        } else if (minValue >= 80.0f) {
            setYAxisLabelCount(2);
            setYAxisMinimum(80.0f);
            setYAxisValues(new float[]{80.0f, 90.0f, 100.0f});
        } else {
            setYAxisLabelCount(3);
            setYAxisMinimum(70.0f);
            setYAxisValues(new float[]{70.0f, 80.0f, 90.0f, 100.0f});
        }
        notifyDataSetChanged();
        invalidate();
    }

    @Override // com.heytap.health.core.widget.charts.HeartRateBarChart
    public void setYAxisMinimum(float min) {
        float f = this.fixedYMin;
        if (min < f) {
            min = f;
        }
        getAxisRight().setAxisMinimum(min);
    }

    public BloodOxCandleChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fixedYMin = 70.0f;
        this.selectedIndex = -1;
    }

    public BloodOxCandleChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fixedYMin = 70.0f;
        this.selectedIndex = -1;
    }
}
