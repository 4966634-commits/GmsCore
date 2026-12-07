package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import java.util.List;

/* loaded from: classes10.dex */
public class SnoreRoundChartRenderer extends BorderCompatibilityRenderer {
    protected float phaseY;
    protected float yAxisMax;
    protected float yAxisMin;
    private float[] yAxisRange;

    public SnoreRoundChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.phaseY = 1.0f;
        this.yAxisMin = 0.0f;
        this.yAxisMax = 0.0f;
    }

    private void drawCircle(Entry entry, ILineDataSet iLineDataSet) {
        if (entry instanceof HealthSingleBarEntry) {
            drawDimCircle(entry.getX(), iLineDataSet);
            Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
            float[] fArr = {entry.getX(), entry.getY()};
            transformer.pointValuesToPixel(fArr);
            this.mRenderPaint.setColor(((HealthSingleBarEntry) entry).getColor());
            this.mBitmapCanvas.drawCircle(fArr[0], fArr[1], iLineDataSet.getCircleRadius(), this.mRenderPaint);
        }
    }

    private void drawDimCircle(float f, ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        float circleRadius = iLineDataSet.getCircleRadius();
        List<GradientColor> gradientColors = iLineDataSet.getGradientColors();
        int i = 0;
        while (true) {
            float[] fArr = this.yAxisRange;
            if (i >= fArr.length) {
                return;
            }
            float[] fArr2 = {f, fArr[i]};
            transformer.pointValuesToPixel(fArr2);
            this.mRenderPaint.setColor(gradientColors.get(i).getStartColor());
            this.mBitmapCanvas.drawCircle(fArr2[0], fArr2[1], circleRadius, this.mRenderPaint);
            i++;
        }
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        this.yAxisMax = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMaximum;
        iLineDataSet.getCircleRadius();
        this.mXBounds.set(this.mChart, iLineDataSet);
        this.cubicPath.reset();
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            drawCircle(iLineDataSet.getEntryForIndex(xBounds.min), iLineDataSet);
            int i = this.mXBounds.min + 1;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                drawCircle(iLineDataSet.getEntryForIndex(i), iLineDataSet);
                i++;
            }
        }
        transformer.pathValueToPixel(this.cubicPath);
        this.mRenderPaint.setPathEffect(null);
    }

    public void setYAxisRange(float[] fArr) {
        this.yAxisRange = fArr;
    }
}
