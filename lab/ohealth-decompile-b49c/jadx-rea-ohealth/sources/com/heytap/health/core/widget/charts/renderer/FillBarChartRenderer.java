package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.RectF;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;

/* loaded from: classes10.dex */
public class FillBarChartRenderer extends BarChartRenderer {
    private RectF mBarShadowRectBuffer;

    public FillBarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.mBarShadowRectBuffer = new RectF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01db  */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        Canvas canvas2;
        float f;
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        boolean z = iBarDataSet.getBarBorderWidth() > 0.0f;
        boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        float f2 = 2.0f;
        if (this.mChart.isDrawBarShadowEnabled()) {
            this.mShadowPaint.setColor(iBarDataSet.getBarShadowColor());
            float barWidth = this.mChart.getBarData().getBarWidth() / 2.0f;
            int iMin = Math.min((int) Math.ceil(iBarDataSet.getEntryCount() * phaseX), iBarDataSet.getEntryCount());
            int i2 = 0;
            while (i2 < iMin) {
                float x = ((BarEntry) iBarDataSet.getEntryForIndex(i2)).getX();
                RectF rectF = this.mBarShadowRectBuffer;
                f = f2;
                rectF.left = x - barWidth;
                rectF.right = x + barWidth;
                transformer.rectValueToPixel(rectF);
                RtlTransformer.normalizeRect(this.mBarShadowRectBuffer);
                ViewPortHandler viewPortHandler = this.mViewPortHandler;
                RectF rectF2 = this.mBarShadowRectBuffer;
                if (!zIsRtl ? viewPortHandler.isInBoundsLeft(rectF2.right) : viewPortHandler.isInBoundsRight(rectF2.left)) {
                    ViewPortHandler viewPortHandler2 = this.mViewPortHandler;
                    RectF rectF3 = this.mBarShadowRectBuffer;
                    if (zIsRtl) {
                        if (!viewPortHandler2.isInBoundsLeft(rectF3.right)) {
                            canvas2 = canvas;
                            break;
                        }
                        this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                        this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                        canvas.drawRect(this.mBarShadowRectBuffer, this.mShadowPaint);
                    } else {
                        if (!viewPortHandler2.isInBoundsRight(rectF3.left)) {
                            canvas2 = canvas;
                            break;
                        }
                        this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                        this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                        canvas.drawRect(this.mBarShadowRectBuffer, this.mShadowPaint);
                    }
                }
                i2++;
                f2 = f;
            }
            canvas2 = canvas;
            f = f2;
        } else {
            canvas2 = canvas;
            f = f2;
        }
        BarBuffer barBuffer = this.mBarBuffers[i];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(i);
        barBuffer.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        float barWidth2 = this.mChart.getBarData().getBarWidth();
        for (int i3 = 0; i3 < barBuffer.size(); i3 += 4) {
            float[] fArr = barBuffer.buffer;
            float f3 = barWidth2 / f;
            fArr[i3] = fArr[i3] + f3;
            int i4 = i3 + 2;
            fArr[i4] = fArr[i4] + f3;
        }
        for (int i5 = 0; i5 < iBarDataSet.getEntryCount(); i5++) {
        }
        transformer.pointValuesToPixel(barBuffer.buffer);
        RtlTransformer.normalizeRectBuffer(barBuffer.buffer);
        boolean z2 = iBarDataSet.getColors().size() == 1;
        if (z2) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        int i6 = 0;
        while (i6 < barBuffer.size() - 8) {
            if (i6 % 8 != 0) {
                ViewPortHandler viewPortHandler3 = this.mViewPortHandler;
                float[] fArr2 = barBuffer.buffer;
                if (zIsRtl) {
                    if (viewPortHandler3.isInBoundsRight(fArr2[i6])) {
                        ViewPortHandler viewPortHandler4 = this.mViewPortHandler;
                        float[] fArr3 = barBuffer.buffer;
                        if (zIsRtl) {
                            if (!viewPortHandler4.isInBoundsLeft(fArr3[i6 + 2])) {
                                break;
                            }
                            if (!z2) {
                                this.mRenderPaint.setColor(iBarDataSet.getColor(i6 / 4));
                            }
                            if (zIsRtl) {
                                float[] fArr4 = barBuffer.buffer;
                                canvas.drawRect(fArr4[i6], fArr4[i6 + 1], fArr4[i6 + 8], fArr4[i6 + 3], this.mRenderPaint);
                            } else {
                                float[] fArr5 = barBuffer.buffer;
                                canvas2.drawRect(fArr5[i6 + 8], fArr5[i6 + 1], fArr5[i6], fArr5[i6 + 3], this.mRenderPaint);
                            }
                        } else {
                            if (!viewPortHandler4.isInBoundsRight(fArr3[i6])) {
                                break;
                            }
                            if (!z2) {
                            }
                            if (zIsRtl) {
                            }
                        }
                    } else {
                        continue;
                    }
                } else if (!viewPortHandler3.isInBoundsLeft(fArr2[i6 + 2])) {
                    continue;
                }
            }
            i6 += 4;
            canvas2 = canvas;
        }
        if (z) {
            this.mBarBorderPaint.setPathEffect(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f));
            this.mBarBorderPaint.setColor(-16776961);
            this.mBarBorderPaint.setStrokeWidth(3.0f);
        }
    }
}
