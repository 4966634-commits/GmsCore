package com.heytap.health.core.widget.charts.renderer;

import android.graphics.RectF;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J!\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u000e\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001J\u0011\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u0010H\u0096\u0001J\u0011\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00100\u0010H\u0096\u0001J\u0011\u0010\u0012\u001a\n \f*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001JI\u0010\u0014\u001aB\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \f*\u0004\u0018\u00010\u00170\u0017 \f*\u0014\u0012\u000e\b\u0001\u0012\n \f*\u0004\u0018\u00010\u00170\u0017\u0018\u00010\u00160\u0016 \f*\u000b\u0012\u0002\b\u0003\u0018\u00010\u0015¨\u0006\u00010\u0015¨\u0006\u0001H\u0096\u0001J\u0011\u0010\u0018\u001a\n \f*\u0004\u0018\u00010\u00190\u0019H\u0096\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u0096\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u0096\u0001J\t\u0010\u001e\u001a\u00020\u001dH\u0096\u0001J\t\u0010\u001f\u001a\u00020\u001dH\u0096\u0001J\t\u0010 \u001a\u00020\u001bH\u0096\u0001J!\u0010!\u001a\n \f*\u0004\u0018\u00010\"0\"2\u000e\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001J\t\u0010#\u001a\u00020\u001bH\u0096\u0001J\t\u0010$\u001a\u00020\u001dH\u0096\u0001J\t\u0010%\u001a\u00020\u001dH\u0096\u0001J\t\u0010&\u001a\u00020\u001dH\u0096\u0001J\t\u0010'\u001a\u00020\u001dH\u0096\u0001J\t\u0010(\u001a\u00020\u001dH\u0096\u0001J\u0019\u0010)\u001a\u00020*2\u000e\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001R\u001a\u0010\u0002\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006+"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/HeartDataProvider;", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "prox", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;)V", "getProx", "()Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "setProx", "getLineData", "Lcom/github/mikephil/charting/data/LineData;", "getAxis", "Lcom/github/mikephil/charting/components/YAxis;", "kotlin.jvm.PlatformType", "p0", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "getCenterOfView", "Lcom/github/mikephil/charting/utils/MPPointF;", "getCenterOffsets", "getContentRect", "Landroid/graphics/RectF;", "getData", "Lcom/github/mikephil/charting/data/BarLineScatterCandleBubbleData;", "Lcom/github/mikephil/charting/interfaces/datasets/IBarLineScatterCandleBubbleDataSet;", "Lcom/github/mikephil/charting/data/Entry;", "getDefaultValueFormatter", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "getHeight", "", "getHighestVisibleX", "", "getLowestVisibleX", "getMaxHighlightDistance", "getMaxVisibleCount", "getTransformer", "Lcom/github/mikephil/charting/utils/Transformer;", "getWidth", "getXChartMax", "getXChartMin", "getXRange", "getYChartMax", "getYChartMin", "isInverted", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartDataProvider implements LineDataProvider {
    private final /* synthetic */ LineDataProvider $$delegate_0;

    @NotNull
    private LineDataProvider prox;

    public HeartDataProvider(@NotNull LineDataProvider prox) {
        Intrinsics.checkNotNullParameter(prox, "prox");
        this.$$delegate_0 = prox;
        this.prox = prox;
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider
    public YAxis getAxis(YAxis.AxisDependency p0) {
        return this.$$delegate_0.getAxis(p0);
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public MPPointF getCenterOfView() {
        return this.$$delegate_0.getCenterOfView();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public MPPointF getCenterOffsets() {
        return this.$$delegate_0.getCenterOffsets();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public RectF getContentRect() {
        return this.$$delegate_0.getContentRect();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface, com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public BarLineScatterCandleBubbleData getData() {
        return this.$$delegate_0.getData();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public ValueFormatter getDefaultValueFormatter() {
        return this.$$delegate_0.getDefaultValueFormatter();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public int getHeight() {
        return this.$$delegate_0.getHeight();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getHighestVisibleX() {
        return this.$$delegate_0.getHighestVisibleX();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider
    @NotNull
    public LineData getLineData() {
        ILineDataSet iLineDataSet = (ILineDataSet) this.prox.getLineData().getDataSets().get(0);
        iLineDataSet.setVisible(true);
        return new LineData(iLineDataSet);
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public float getLowestVisibleX() {
        return this.$$delegate_0.getLowestVisibleX();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getMaxHighlightDistance() {
        return this.$$delegate_0.getMaxHighlightDistance();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public int getMaxVisibleCount() {
        return this.$$delegate_0.getMaxVisibleCount();
    }

    @NotNull
    public final LineDataProvider getProx() {
        return this.prox;
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public Transformer getTransformer(YAxis.AxisDependency p0) {
        return this.$$delegate_0.getTransformer(p0);
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public int getWidth() {
        return this.$$delegate_0.getWidth();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getXChartMax() {
        return this.$$delegate_0.getXChartMax();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getXChartMin() {
        return this.$$delegate_0.getXChartMin();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getXRange() {
        return this.$$delegate_0.getXRange();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getYChartMax() {
        return this.$$delegate_0.getYChartMax();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.ChartInterface
    public float getYChartMin() {
        return this.$$delegate_0.getYChartMin();
    }

    @Override // com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider
    public boolean isInverted(YAxis.AxisDependency p0) {
        return this.$$delegate_0.isInverted(p0);
    }

    public final void setProx(@NotNull LineDataProvider lineDataProvider) {
        Intrinsics.checkNotNullParameter(lineDataProvider, "<set-?>");
        this.prox = lineDataProvider;
    }
}
