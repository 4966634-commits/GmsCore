package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/CrossAnaLineRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/LineChartFilledRenderer;", "chart", "Lcom/github/mikephil/charting/charts/CombinedChart;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/charts/CombinedChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "mLineBuffer", "", "drawLinear", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "mCirclesBuffer", "drawCircles", "drawWhiteBg", "drawNormalCircle", "index", "", "drawHighlightCircle", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CrossAnaLineRenderer extends LineChartFilledRenderer {

    @NotNull
    private final float[] mCirclesBuffer;

    @NotNull
    private float[] mLineBuffer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossAnaLineRenderer(@NotNull CombinedChart chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.mLineBuffer = new float[4];
        this.mCirclesBuffer = new float[2];
    }

    private final void drawHighlightCircle(Canvas c, ILineDataSet dataSet, int index) {
        float circleHoleRadius = dataSet.getCircleHoleRadius();
        this.mCirclePaintInner.setStyle(Paint.Style.FILL);
        this.mCirclePaintInner.setColor(dataSet.getCircleColor(index));
        float[] fArr = this.mCirclesBuffer;
        c.drawCircle(fArr[0], fArr[1], circleHoleRadius, this.mCirclePaintInner);
    }

    private final void drawNormalCircle(Canvas c, ILineDataSet dataSet, int index) {
        float circleHoleRadius = dataSet.getCircleHoleRadius();
        this.mCirclePaintInner.setStyle(Paint.Style.FILL);
        this.mCirclePaintInner.setColor(dataSet.getCircleColor(index));
        float[] fArr = this.mCirclesBuffer;
        c.drawCircle(fArr[0], fArr[1], circleHoleRadius, this.mCirclePaintInner);
    }

    private final void drawWhiteBg(Canvas c, ILineDataSet dataSet) {
        float circleRadius = dataSet.getCircleRadius();
        this.mCirclePaintInner.setStyle(Paint.Style.FILL);
        this.mCirclePaintInner.setColor(-1);
        float[] fArr = this.mCirclesBuffer;
        c.drawCircle(fArr[0], fArr[1], circleRadius, this.mCirclePaintInner);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCircles(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        float phaseY = this.mAnimator.getPhaseY();
        float[] fArr = this.mCirclesBuffer;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        List<T> dataSets = this.mChart.getLineData().getDataSets();
        int size = dataSets.size();
        for (int i = 0; i < size; i++) {
            ILineDataSet iLineDataSet = (ILineDataSet) dataSets.get(i);
            if (iLineDataSet.isVisible() && iLineDataSet.isDrawCirclesEnabled() && iLineDataSet.getEntryCount() != 0) {
                Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
                this.mXBounds.set(this.mChart, iLineDataSet);
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                int i2 = xBounds.min;
                int i3 = xBounds.range + i2;
                if (i2 <= i3) {
                    while (true) {
                        ?? entryForIndex = iLineDataSet.getEntryForIndex(i2);
                        if (entryForIndex == 0) {
                            break;
                        }
                        this.mCirclesBuffer[0] = entryForIndex.getX();
                        this.mCirclesBuffer[1] = entryForIndex.getY() * phaseY;
                        transformer.pointValuesToPixel(this.mCirclesBuffer);
                        if (this.mViewPortHandler.isInBoundsRight(this.mCirclesBuffer[0])) {
                            if (this.mViewPortHandler.isInBoundsLeft(this.mCirclesBuffer[0]) && this.mViewPortHandler.isInBoundsY(this.mCirclesBuffer[1])) {
                                Intrinsics.checkNotNull(iLineDataSet);
                                drawWhiteBg(c, iLineDataSet);
                                if (entryForIndex.getData() instanceof Boolean) {
                                    Object data = entryForIndex.getData();
                                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Boolean");
                                    if (((Boolean) data).booleanValue()) {
                                        drawHighlightCircle(c, iLineDataSet, i2);
                                    } else {
                                        drawNormalCircle(c, iLineDataSet, i2);
                                    }
                                } else {
                                    drawNormalCircle(c, iLineDataSet, i2);
                                }
                            }
                            if (i2 != i3) {
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.LineChartFilledRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinear(@NotNull Canvas c, @NotNull ILineDataSet dataSet) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mXBounds.set(this.mChart, dataSet);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        int i = xBounds.min;
        int i2 = xBounds.max;
        while (i < i2) {
            ?? entryForIndex = dataSet.getEntryForIndex(i);
            i++;
            ?? entryForIndex2 = dataSet.getEntryForIndex(i);
            if (entryForIndex2.getX() - entryForIndex.getX() == 1.0f) {
                this.mLineBuffer[0] = entryForIndex.getX();
                this.mLineBuffer[1] = entryForIndex.getY();
                this.mLineBuffer[2] = entryForIndex2.getX();
                this.mLineBuffer[3] = entryForIndex2.getY();
                transformer.pointValuesToPixel(this.mLineBuffer);
                this.mRenderPaint.setColor(dataSet.getColor());
                c.drawLines(this.mLineBuffer, this.mRenderPaint);
            }
        }
        this.mRenderPaint.setPathEffect(null);
        if (!dataSet.isDrawFilledEnabled() || dataSet.getEntryCount() <= 0) {
            return;
        }
        drawLinearFill(c, dataSet, transformer, this.mXBounds);
    }
}
