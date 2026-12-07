package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class SnoreCandleChartRenderer extends BaseCandleStickChartRenderer {
    protected float barWidth;
    private float[] mBodyBuffers;

    public SnoreCandleChartRenderer(CandleDataProvider candleDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(candleDataProvider, chartAnimator, viewPortHandler);
        this.mBodyBuffers = new float[4];
        this.barWidth = Utils.convertDpToPixel(5.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer
    public void drawDataSet(Canvas canvas, ICandleDataSet iCandleDataSet) {
        if (iCandleDataSet.getEntryCount() <= 0) {
            return;
        }
        Transformer transformer = this.mChart.getTransformer(iCandleDataSet.getAxisDependency());
        float f = this.barWidth / 2.0f;
        boolean showCandleBar = iCandleDataSet.getShowCandleBar();
        this.mXBounds.set(this.mChart, iCandleDataSet);
        this.mRenderPaint.setStrokeWidth(iCandleDataSet.getShadowWidth());
        int i = this.mXBounds.min;
        while (true) {
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            if (i > xBounds.range + xBounds.min) {
                return;
            }
            CandleEntry candleEntry = (CandleEntry) iCandleDataSet.getEntryForIndex(i);
            if (candleEntry != null) {
                float x = candleEntry.getX();
                candleEntry.getOpen();
                candleEntry.getClose();
                float high = candleEntry.getHigh();
                float low = candleEntry.getLow();
                if (showCandleBar) {
                    float[] fArr = this.mBodyBuffers;
                    fArr[0] = x;
                    fArr[1] = high;
                    fArr[2] = x;
                    fArr[3] = low;
                    transformer.pointValuesToPixel(fArr);
                    float[] fArr2 = this.mBodyBuffers;
                    fArr2[0] = fArr2[0] - f;
                    fArr2[2] = fArr2[2] + f;
                    this.mRenderPaint.setColor(iCandleDataSet.getDecreasingColor() == 1122867 ? iCandleDataSet.getColor(i) : iCandleDataSet.getDecreasingColor());
                    this.mRenderPaint.setStyle(iCandleDataSet.getDecreasingPaintStyle());
                    float[] fArr3 = this.mBodyBuffers;
                    canvas.drawRect(fArr3[0], fArr3[1], fArr3[2], fArr3[3], this.mRenderPaint);
                }
            }
            i++;
        }
    }

    public void setBarWidth(float f) {
        this.barWidth = Utils.convertDpToPixel(f);
    }
}
