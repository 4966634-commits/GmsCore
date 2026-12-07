package com.heytap.health.core.widget.charts;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.internal.view.SupportMenu;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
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
import com.heytap.health.core.widget.charts.components.axis.BaseYAxis;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.CrossAnaXAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SignsCombinedRenderer;
import com.heytap.health.core.widget.charts.renderer.SignsYAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 /2\u00020\u0001:\u0001/B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0002J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\rH\u0002J\u0006\u0010\u0013\u001a\u00020\rJ2\u0010\u0013\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J2\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0015J*\u0010%\u001a\u00020&2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020'0\u00152\u0006\u0010!\u001a\u00020\"2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0015J0\u0010)\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00152\b\b\u0002\u0010!\u001a\u00020\"2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002J\b\u0010,\u001a\u00020-H\u0002J4\u0010.\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¨\u00060"}, d2 = {"Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "initChartAttr", "setBarRadius", "radius", "", "initAxisAttr", "setCombinedData", "axisLeftEntries", "", "Lcom/github/mikephil/charting/data/Entry;", "axisRightEntries", "axisLeftYMax", "abnormalIndex", "", "setData", "data", "Lcom/github/mikephil/charting/data/CombinedData;", "getLineDataSet", "Lcom/github/mikephil/charting/data/LineDataSet;", "entries", "axisDependency", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "lineColor", "circleColor", "getBarDataSet", "Lcom/github/mikephil/charting/data/BarDataSet;", "Lcom/github/mikephil/charting/data/BarEntry;", "barColors", "buildBarData", "barEntries", "colors", "buildLineData1", "Lcom/github/mikephil/charting/data/LineData;", "buildLineData", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignsCombinedChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignsCombinedChart.kt\ncom/heytap/health/core/widget/charts/SignsCombinedChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,260:1\n1563#2:261\n1634#2,3:262\n1563#2:265\n1634#2,3:266\n1563#2:272\n1634#2,3:273\n1563#2:276\n1634#2,3:277\n1563#2:280\n1634#2,3:281\n1563#2:284\n1634#2,3:285\n1056#2:288\n3856#3:269\n4374#3,2:270\n*S KotlinDebug\n*F\n+ 1 SignsCombinedChart.kt\ncom/heytap/health/core/widget/charts/SignsCombinedChart\n*L\n142#1:261\n142#1:262,3\n150#1:265\n150#1:266,3\n159#1:272\n159#1:273,3\n203#1:276\n203#1:277,3\n225#1:280\n225#1:281,3\n239#1:284\n239#1:285,3\n249#1:288\n158#1:269\n158#1:270,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SignsCombinedChart extends ControllableOffsetCombinedChart {
    public static final float BAR_WIDTH = 0.42f;

    public SignsCombinedChart(@Nullable Context context) {
        super(context);
    }

    private final BarDataSet buildBarData(List<? extends BarEntry> barEntries, YAxis.AxisDependency axisDependency, List<Integer> colors) {
        BarDataSet barDataSet = new BarDataSet(barEntries, "");
        barDataSet.setColors(colors);
        barDataSet.setAxisDependency(axisDependency);
        barDataSet.setDrawValues(false);
        return barDataSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BarDataSet buildBarData$default(SignsCombinedChart signsCombinedChart, List list, YAxis.AxisDependency axisDependency, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            axisDependency = YAxis.AxisDependency.LEFT;
        }
        if ((i & 4) != 0) {
            List<BarEntry> list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (BarEntry barEntry : list3) {
                arrayList.add(Integer.valueOf(w0h.e(R$color.lib_chart_1aEC3E3E)));
            }
            list2 = arrayList;
        }
        return signsCombinedChart.buildBarData(list, axisDependency, list2);
    }

    private final LineDataSet buildLineData(List<? extends Entry> entries, YAxis.AxisDependency axisDependency, int lineColor, List<Integer> circleColor) {
        LineDataSet lineDataSet = new LineDataSet(CollectionsKt.sortedWith(entries, new Comparator() { // from class: com.heytap.health.core.widget.charts.SignsCombinedChart$buildLineData$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((Entry) t).getX()), Float.valueOf(((Entry) t2).getX()));
            }
        }), "");
        lineDataSet.setAxisDependency(axisDependency);
        lineDataSet.setColor(lineColor);
        lineDataSet.setCircleColors(circleColor);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setCircleRadius(3.0f);
        lineDataSet.setCircleHoleRadius(2.0f);
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        lineDataSet.setDrawValues(false);
        return lineDataSet;
    }

    private final LineData buildLineData1() {
        LineData lineData = new LineData();
        ArrayList<Entry> arrayList = new ArrayList();
        arrayList.add(new Entry(0.0f, 1.0f));
        arrayList.add(new Entry(1.0f, 3.0f));
        arrayList.add(new Entry(2.0f, -99.0f));
        arrayList.add(new Entry(3.0f, 4.0f));
        arrayList.add(new Entry(4.0f, 4.0f));
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Entry entry : arrayList) {
            arrayList2.add(Integer.valueOf(SupportMenu.CATEGORY_MASK));
        }
        lineData.addDataSet(buildLineData(arrayList, axisDependency, SupportMenu.CATEGORY_MASK, arrayList2));
        ArrayList<Entry> arrayList3 = new ArrayList();
        arrayList3.add(new Entry(0.0f, 1.0f));
        arrayList3.add(new Entry(1.0f, 5.0f));
        arrayList3.add(new Entry(2.0f, -99.0f));
        arrayList3.add(new Entry(3.0f, -99.0f, Boolean.FALSE));
        arrayList3.add(new Entry(4.0f, 3.0f));
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Entry entry2 : arrayList3) {
            arrayList4.add(-16776961);
        }
        lineData.addDataSet(buildLineData(arrayList3, axisDependency2, -16776961, arrayList4));
        return lineData;
    }

    private final void initAxisAttr() {
        YAxis axisRight = getAxisRight();
        axisRight.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        setLeftYAxisValueOffsets(-4.0f, 4.0f);
        axisRight.setDrawGridLines(false);
        axisRight.setDrawLimitLinesBehindData(true);
        int i = R$color.lib_chart_66000000;
        axisRight.setTextColor(w0h.e(i));
        axisRight.setTextSize(8.0f);
        YAxis axisLeft = getAxisLeft();
        axisLeft.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        setLeftYAxisValueOffsets(-4.0f, 4.0f);
        axisLeft.setDrawGridLines(false);
        axisLeft.setDrawLimitLinesBehindData(true);
        axisLeft.setTextColor(w0h.e(i));
        axisLeft.setTextSize(8.0f);
        XAxis xAxis = getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new ValueFormatter() { // from class: com.heytap.health.core.widget.charts.SignsCombinedChart$initAxisAttr$3$1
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
        xAxis.setTextColor(w0h.e(i));
        xAxis.setTextSize(10.0f);
        xAxis.setDrawGridLines(false);
    }

    private final void initChartAttr() {
        setScaleEnabled(false);
        setPinchZoom(false);
        getLegend().setEnabled(false);
        setHighlightPerTapEnabled(false);
        setTouchEnabled(false);
        getDescription().setEnabled(false);
        customOffsetsEnabled(false, true, false, false);
        setOffsets(0.0f, 0.0f, 0.0f, 0.0f);
        setExtraBottomOffset(5.0f);
        this.mAxisRight.setXOffset(10.0f);
        setMinOffset(0.0f);
    }

    @NotNull
    public final BarDataSet getBarDataSet(@NotNull List<? extends BarEntry> entries, @NotNull YAxis.AxisDependency axisDependency, @NotNull List<Integer> barColors) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(axisDependency, "axisDependency");
        Intrinsics.checkNotNullParameter(barColors, "barColors");
        return buildBarData(entries, axisDependency, barColors);
    }

    @NotNull
    public final LineDataSet getLineDataSet(@NotNull List<? extends Entry> entries, @NotNull YAxis.AxisDependency axisDependency, int lineColor, @NotNull List<Integer> circleColor) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(axisDependency, "axisDependency");
        Intrinsics.checkNotNullParameter(circleColor, "circleColor");
        return buildLineData(entries, axisDependency, lineColor, circleColor);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mAxisLeft = new BaseYAxis(YAxis.AxisDependency.LEFT);
        this.mAxisRight = new BaseYAxis(YAxis.AxisDependency.RIGHT);
        this.mDrawOrder = new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.LINE};
        ChartAnimator mAnimator = this.mAnimator;
        Intrinsics.checkNotNullExpressionValue(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
        this.mRenderer = new SignsCombinedRenderer(this, mAnimator, mViewPortHandler);
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler2, "mViewPortHandler");
        YAxis mAxisRight = this.mAxisRight;
        Intrinsics.checkNotNullExpressionValue(mAxisRight, "mAxisRight");
        Transformer mRightAxisTransformer = this.mRightAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mRightAxisTransformer, "mRightAxisTransformer");
        this.mAxisRendererRight = new SignsYAxisRenderer(mViewPortHandler2, mAxisRight, mRightAxisTransformer);
        ViewPortHandler mViewPortHandler3 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler3, "mViewPortHandler");
        YAxis mAxisLeft = this.mAxisLeft;
        Intrinsics.checkNotNullExpressionValue(mAxisLeft, "mAxisLeft");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new SignsYAxisRenderer(mViewPortHandler3, mAxisLeft, mLeftAxisTransformer);
        ViewPortHandler mViewPortHandler4 = this.mViewPortHandler;
        Intrinsics.checkNotNullExpressionValue(mViewPortHandler4, "mViewPortHandler");
        XAxis mXAxis = this.mXAxis;
        Intrinsics.checkNotNullExpressionValue(mXAxis, "mXAxis");
        Transformer mLeftAxisTransformer2 = this.mLeftAxisTransformer;
        Intrinsics.checkNotNullExpressionValue(mLeftAxisTransformer2, "mLeftAxisTransformer");
        this.mXAxisRenderer = new CrossAnaXAxisRenderer(mViewPortHandler4, mXAxis, mLeftAxisTransformer2);
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
        initAxisAttr();
        initChartAttr();
    }

    public final void setBarRadius(float radius) {
        DataRenderer dataRenderer = this.mRenderer;
        Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.SignsCombinedRenderer");
        ((SignsCombinedRenderer) dataRenderer).getBarRenderer().setRadius(radius);
    }

    public final void setCombinedData() {
    }

    public SignsCombinedChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void setCombinedData(@NotNull List<? extends Entry> axisLeftEntries, @NotNull List<? extends Entry> axisRightEntries, float axisLeftYMax, @NotNull int[] abnormalIndex) {
        Intrinsics.checkNotNullParameter(axisLeftEntries, "axisLeftEntries");
        Intrinsics.checkNotNullParameter(axisRightEntries, "axisRightEntries");
        Intrinsics.checkNotNullParameter(abnormalIndex, "abnormalIndex");
        CombinedData combinedData = new CombinedData();
        LineData lineData = new LineData();
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        int iE = w0h.e(R$color.lib_chart_66EC3E3E);
        List<? extends Entry> list = axisLeftEntries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Entry entry : list) {
            arrayList.add(Integer.valueOf(w0h.e(R$color.lib_chart_EC3E3E)));
        }
        lineData.addDataSet(buildLineData(axisLeftEntries, axisDependency, iE, arrayList));
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
        int iE2 = w0h.e(R$color.lib_chart_A75FFF);
        List<? extends Entry> list2 = axisRightEntries;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Entry entry2 : list2) {
            arrayList2.add(Integer.valueOf(w0h.e(R$color.lib_chart_66A75FFF)));
        }
        lineData.addDataSet(buildLineData(axisRightEntries, axisDependency2, iE2, arrayList2));
        combinedData.setData(lineData);
        if (!(abnormalIndex.length == 0)) {
            BarData barData = new BarData();
            ArrayList arrayList3 = new ArrayList();
            for (int i : abnormalIndex) {
                float f = i;
                if (f >= getXAxis().getAxisMinimum() && f <= getXAxis().getAxisMaximum()) {
                    arrayList3.add(Integer.valueOf(i));
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(new BarEntry(((Number) it.next()).intValue(), axisLeftYMax));
            }
            barData.addDataSet(buildBarData$default(this, arrayList4, null, null, 6, null));
            barData.setBarWidth(0.42f);
            combinedData.setData(barData);
        }
        setData(combinedData);
    }

    @Override // com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.Chart
    public void setData(@NotNull CombinedData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setMinOffset(0.0f);
        if (data.getLineData() == null) {
            data.setData(new LineData(new LineDataSet(CollectionsKt.listOf(new Entry(-1.0f, 0.0f)), "")));
        }
        if (data.getBarData() == null) {
            data.setData(new BarData(new BarDataSet(CollectionsKt.listOf(new BarEntry(-1.0f, 0.0f)), "")));
        }
        super.setData(data);
    }

    public SignsCombinedChart(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
