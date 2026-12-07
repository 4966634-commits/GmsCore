package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.CrossAnalysisCompat;
import com.heytap.health.core.widget.charts.components.axis.BaseYAxis;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.CrossAnaCombinedRenderer;
import com.heytap.health.core.widget.charts.renderer.CrossAnaXAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u00016B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u0013J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010\u001d\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020(H\u0002J0\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\b\u0002\u0010,\u001a\u00020-2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0002J*\u0010/\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010,\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0!J:\u0010)\u001a\u0002012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020$0!2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u00102\u001a\u00020\n2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\n0!H\u0002J2\u00104\u001a\u0002012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020$0!2\u0006\u0010,\u001a\u00020-2\u0006\u00102\u001a\u00020\n2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0!R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u00067"}, d2 = {"Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "compat", "Lcom/heytap/health/core/widget/charts/CrossAnalysisCompat$CompatColor;", "getCompat", "()Lcom/heytap/health/core/widget/charts/CrossAnalysisCompat$CompatColor;", "setCompat", "(Lcom/heytap/health/core/widget/charts/CrossAnalysisCompat$CompatColor;)V", "init", "", "initChartAttr", "initAxisAttr", "addRightHighlightLimitLine", "value", "", "label", "", "addRightNormalLimitLine", "setColorCompat", "setCombinedData", "buildCombinedData", "Lcom/github/mikephil/charting/data/CombinedData;", "barEntries", "", "Lcom/github/mikephil/charting/data/BarEntry;", "lineEntries", "Lcom/github/mikephil/charting/data/Entry;", "fakeBarData", "Lcom/github/mikephil/charting/data/BarData;", "fakeLineData", "Lcom/github/mikephil/charting/data/LineData;", "buildDataSet", "Lcom/github/mikephil/charting/data/BarDataSet;", "entries", "axisDependency", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "colors", "getBarDataSet", "barColors", "Lcom/github/mikephil/charting/data/LineDataSet;", "lineColor", "circleColors", "getLineDataSet", "circleColor", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossAnalysisChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossAnalysisChart.kt\ncom/heytap/health/core/widget/charts/CrossAnalysisChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n1563#2:236\n1634#2,3:237\n1563#2:240\n1634#2,3:241\n*S KotlinDebug\n*F\n+ 1 CrossAnalysisChart.kt\ncom/heytap/health/core/widget/charts/CrossAnalysisChart\n*L\n191#1:236\n191#1:237,3\n213#1:240\n213#1:241,3\n*E\n"})
/* loaded from: classes10.dex */
public final class CrossAnalysisChart extends ControllableOffsetCombinedChart {
    public static final float BAR_WIDTH = 0.424f;
    public static final float INVALID_ENTRY_VALUE = -99.0f;
    public CrossAnalysisCompat.CompatColor compat;

    public CrossAnalysisChart(@Nullable Context context) {
        super(context);
    }

    private final CombinedData buildCombinedData() {
        CombinedData combinedData = new CombinedData();
        combinedData.setData(fakeLineData());
        combinedData.setData(fakeBarData());
        return combinedData;
    }

    private final BarDataSet buildDataSet(List<? extends BarEntry> entries, YAxis.AxisDependency axisDependency, List<Integer> colors) {
        BarDataSet barDataSet = new BarDataSet(entries, "");
        barDataSet.setAxisDependency(axisDependency);
        barDataSet.setColors(colors);
        barDataSet.setDrawValues(false);
        return barDataSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BarDataSet buildDataSet$default(CrossAnalysisChart crossAnalysisChart, List list, YAxis.AxisDependency axisDependency, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            axisDependency = YAxis.AxisDependency.RIGHT;
        }
        if ((i & 4) != 0) {
            List list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                Object data = ((BarEntry) it.next()).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
                arrayList.add(Integer.valueOf(w0h.e(((Boolean) data).booleanValue() ? crossAnalysisChart.getCompat().getBarHighlight() : crossAnalysisChart.getCompat().getBarNormal())));
            }
            list2 = arrayList;
        }
        return crossAnalysisChart.buildDataSet(list, axisDependency, list2);
    }

    private final BarData fakeBarData() {
        ArrayList arrayList = new ArrayList();
        Boolean bool = Boolean.TRUE;
        arrayList.add(new BarEntry(0.0f, 6.0f, bool));
        Boolean bool2 = Boolean.FALSE;
        arrayList.add(new BarEntry(1.0f, 5.0f, bool2));
        arrayList.add(new BarEntry(2.0f, 7.0f, bool2));
        arrayList.add(new BarEntry(3.0f, 8.0f, bool));
        return new BarData(buildDataSet$default(this, arrayList, null, null, 6, null));
    }

    private final LineData fakeLineData() {
        ArrayList arrayList = new ArrayList();
        Boolean bool = Boolean.FALSE;
        arrayList.add(new Entry(0.0f, 6.0f, bool));
        arrayList.add(new Entry(1.0f, 5.0f, Boolean.TRUE));
        arrayList.add(new Entry(2.0f, 7.0f));
        arrayList.add(new Entry(3.0f, 8.0f, bool));
        return new LineData(buildDataSet$default(this, arrayList, null, 0, null, 14, null));
    }

    private final void initAxisAttr() {
        YAxis axisRight = getAxisRight();
        axisRight.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        setLeftYAxisValueOffsets(-4.0f, 4.0f);
        axisRight.setDrawGridLines(false);
        axisRight.setTextSize(8.0f);
        int i = R$color.lib_chart_66000000;
        axisRight.setTextColor(w0h.e(i));
        YAxis axisLeft = getAxisLeft();
        axisLeft.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        setLeftYAxisValueOffsets(-4.0f, 4.0f);
        axisLeft.setDrawGridLines(false);
        axisLeft.setTextSize(8.0f);
        axisLeft.setTextColor(w0h.e(i));
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.CrossAnalysisChart$initAxisAttr$3$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return String.valueOf(value);
            }
        });
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setAxisMaximum(6.5f);
        int i2 = R$color.lib_chart_1a000000;
        xAxis.setAxisLineColor(w0h.e(i2));
        xAxis.setGridColor(w0h.e(i2));
        xAxis.setTextSize(10.0f);
        xAxis.setTextColor(w0h.e(i));
        xAxis.setDrawGridLines(false);
    }

    private final void initChartAttr() {
        setExtraRightOffset(10.0f);
        setScaleEnabled(false);
        setPinchZoom(false);
        getLegend().setEnabled(false);
        setHighlightPerTapEnabled(false);
        setTouchEnabled(false);
        getDescription().setEnabled(false);
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.CrossAnaCombinedRenderer");
        ((CrossAnaCombinedRenderer) dataRenderer).setBarRadius(2.0f);
        customOffsetsEnabled(false, true, false, false);
        setOffsets(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void addRightHighlightLimitLine(float value, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        YAxis axisRight = getAxisRight();
        LimitLine limitLine = new LimitLine(value, label);
        limitLine.setLineColor(w0h.e(R$color.lib_chart_D9A75FFF));
        limitLine.setTextColor(w0h.e(R$color.lib_chart_7366FF));
        limitLine.setTextSize(8.0f);
        limitLine.enableDashedLine(4.0f, 5.0f, 0.0f);
        axisRight.addLimitLine(limitLine);
    }

    public final void addRightNormalLimitLine(float value, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        YAxis axisRight = getAxisRight();
        LimitLine limitLine = new LimitLine(value, label);
        limitLine.setTextSize(8.0f);
        limitLine.setLineColor(w0h.e(R$color.lib_chart_D9E1E1E1));
        limitLine.setTextColor(w0h.e(R$color.lib_chart_1a000000));
        limitLine.enableDashedLine(4.0f, 5.0f, 0.0f);
        axisRight.addLimitLine(limitLine);
    }

    @NotNull
    public final BarDataSet getBarDataSet(@NotNull List<? extends BarEntry> entries, @NotNull YAxis.AxisDependency axisDependency, @NotNull List<Integer> barColors) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(axisDependency, "axisDependency");
        Intrinsics.checkNotNullParameter(barColors, "barColors");
        return buildDataSet(entries, axisDependency, barColors);
    }

    @NotNull
    public final CrossAnalysisCompat.CompatColor getCompat() {
        CrossAnalysisCompat.CompatColor compatColor = this.compat;
        if (compatColor != null) {
            return compatColor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("compat");
        return null;
    }

    @NotNull
    public final LineDataSet getLineDataSet(@NotNull List<? extends Entry> entries, @NotNull YAxis.AxisDependency axisDependency, int lineColor, @NotNull List<Integer> circleColor) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(axisDependency, "axisDependency");
        Intrinsics.checkNotNullParameter(circleColor, "circleColor");
        return buildDataSet(entries, axisDependency, lineColor, circleColor);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        setCompat(CrossAnalysisCompat.CompatColor.SLEEP);
        this.mAxisLeft = new BaseYAxis(YAxis.AxisDependency.LEFT);
        this.mAxisRight = new BaseYAxis(YAxis.AxisDependency.RIGHT);
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.LINE};
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new CrossAnaCombinedRenderer(this, mAnimator, mViewPortHandler);
        this.mAxisRendererRight = new BaseYAxisRenderer(this.mViewPortHandler, this.mAxisRight, this.mRightAxisTransformer);
        this.mAxisRendererLeft = new BaseYAxisRenderer(this.mViewPortHandler, this.mAxisLeft, this.mLeftAxisTransformer);
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler2, "mViewPortHandler");
        XAxis mXAxis = this.mXAxis;
        Intrinsics.checkNotNullExpressionValue(mXAxis, "mXAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mXAxisRenderer = new CrossAnaXAxisRenderer(mViewPortHandler2, mXAxis, mLeftAxisTransformer);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        initAxisAttr();
        initChartAttr();
    }

    public final void setColorCompat(@NotNull CrossAnalysisCompat.CompatColor compat) {
        Intrinsics.checkNotNullParameter(compat, "compat");
        setCompat(compat);
        initAxisAttr();
        initChartAttr();
    }

    public final void setCombinedData() {
        setData(buildCombinedData());
    }

    public final void setCompat(@NotNull CrossAnalysisCompat.CompatColor compatColor) {
        Intrinsics.checkNotNullParameter(compatColor, "<set-?>");
        this.compat = compatColor;
    }

    public CrossAnalysisChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void setCombinedData(@NotNull List<? extends BarEntry> barEntries, @NotNull List<? extends Entry> lineEntries) {
        Intrinsics.checkNotNullParameter(barEntries, "barEntries");
        Intrinsics.checkNotNullParameter(lineEntries, "lineEntries");
        CombinedData combinedData = new CombinedData();
        combinedData.setData(new LineData(buildDataSet$default(this, lineEntries, null, 0, null, 14, null)));
        combinedData.setData(new BarData(buildDataSet$default(this, barEntries, null, null, 6, null)));
        setData(combinedData);
    }

    public CrossAnalysisChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private final LineDataSet buildDataSet(List<? extends Entry> entries, YAxis.AxisDependency axisDependency, int lineColor, List<Integer> circleColors) {
        LineDataSet lineDataSet = new LineDataSet(entries, "");
        lineDataSet.setAxisDependency(axisDependency);
        lineDataSet.setColor(lineColor);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setCircleColors(circleColors);
        lineDataSet.setCircleRadius(3.0f);
        lineDataSet.setCircleHoleRadius(2.0f);
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        lineDataSet.setDrawValues(false);
        return lineDataSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LineDataSet buildDataSet$default(CrossAnalysisChart crossAnalysisChart, List list, YAxis.AxisDependency axisDependency, int i, List list2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            axisDependency = YAxis.AxisDependency.RIGHT;
        }
        if ((i2 & 4) != 0) {
            i = w0h.e(crossAnalysisChart.getCompat().getLineColor());
        }
        if ((i2 & 8) != 0) {
            List list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                Object data = ((Entry) it.next()).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
                arrayList.add(Integer.valueOf(w0h.e(((Boolean) data).booleanValue() ? crossAnalysisChart.getCompat().getCircleHighlight() : crossAnalysisChart.getCompat().getCircleNormal())));
            }
            list2 = arrayList;
        }
        return crossAnalysisChart.buildDataSet(list, axisDependency, i, list2);
    }
}
