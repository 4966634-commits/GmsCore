package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class SnoreLineChartRenderer extends BorderCompatibilityRenderer {
    protected Path cubicPathForFill;
    protected float phaseY;
    protected float xCutInterval;
    protected float yAxisMin;

    public SnoreLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.xCutInterval = 120.0f;
        this.cubicPathForFill = new Path();
        this.phaseY = 1.0f;
        this.yAxisMin = 0.0f;
    }

    public void disconnectLine(Entry entry, Entry entry2, float f) {
        if (entry.getX() <= 0.0f || entry2.getX() <= 0.0f) {
            return;
        }
        this.cubicPathForFill.lineTo(entry.getX(), f);
        this.cubicPathForFill.lineTo(entry2.getX(), f);
        this.cubicPathForFill.lineTo(entry2.getX(), entry2.getY() * this.phaseY);
        this.cubicPath.moveTo(entry2.getX(), entry2.getY() * this.phaseY);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.phaseY = this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            this.cubicPath.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(entryForIndex.getY() * this.phaseY, false));
            this.cubicPathForFill.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(entryForIndex.getY() * this.phaseY, false));
            int i = this.mXBounds.min + 1;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                Entry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
                entryForIndex.getX();
                entryForIndex2.getX();
                entryForIndex.getX();
                if (judgeXCutInterval(entryForIndex.getX(), entryForIndex2.getX())) {
                    disconnectLine(entryForIndex, entryForIndex2, this.yAxisMin);
                } else {
                    this.cubicPath.lineTo(entryForIndex2.getX(), entryForIndex2.getY());
                    this.cubicPathForFill.lineTo(entryForIndex2.getX(), entryForIndex2.getY());
                }
                i++;
                entryForIndex = entryForIndex2;
            }
            if (iLineDataSet.isDrawFilledEnabled()) {
                float fillLinePosition = iLineDataSet.getFillFormatter().getFillLinePosition(iLineDataSet, this.mChart);
                Path path = this.cubicPathForFill;
                BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                path.lineTo(iLineDataSet.getEntryForIndex(xBounds3.min + xBounds3.range).getX(), fillLinePosition);
                this.cubicPathForFill.lineTo(iLineDataSet.getEntryForIndex(this.mXBounds.min).getX(), fillLinePosition);
                this.cubicPathForFill.close();
                this.mRenderPaint.setColor(iLineDataSet.getFillColor());
                this.mRenderPaint.setStyle(Paint.Style.FILL);
                this.cubicPathForFill.setFillType(Path.FillType.WINDING);
                transformer.pathValueToPixel(this.cubicPathForFill);
                this.mBitmapCanvas.drawPath(this.cubicPathForFill, this.mRenderPaint);
            }
            this.mRenderPaint.setColor(iLineDataSet.getColor());
            this.mRenderPaint.setStyle(Paint.Style.STROKE);
            transformer.pathValueToPixel(this.cubicPath);
            this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
            this.mRenderPaint.setPathEffect(null);
        }
    }

    public boolean judgeXCutInterval(float f, float f2) {
        return Math.abs(f2 - f) > this.xCutInterval;
    }

    public void setXCutInterval(float f) {
        this.xCutInterval = f;
    }
}
