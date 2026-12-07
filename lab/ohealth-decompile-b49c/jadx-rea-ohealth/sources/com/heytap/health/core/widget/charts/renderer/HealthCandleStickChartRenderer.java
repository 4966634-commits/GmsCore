package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.HealthCandleStickChart;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.PathUtil;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class HealthCandleStickChartRenderer extends BaseCandleStickChartRenderer {
    private float barMinHeight;
    private float currentHighestY;
    private boolean forceCandleHeightBiggerThanWidth;
    protected boolean forceRadiusHalfBarWidth;
    private int highestVisibleEntryIndex;
    private boolean isFirst;
    private float[] mBodyBuffers;
    private float[] mShadowBuffers;
    private WaveAnimatorHelper waveAnimatorHelper;

    public HealthCandleStickChartRenderer(CandleDataProvider candleDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(candleDataProvider, chartAnimator, viewPortHandler);
        this.mBodyBuffers = new float[4];
        this.forceCandleHeightBiggerThanWidth = false;
        this.forceRadiusHalfBarWidth = false;
        this.isFirst = true;
        this.barMinHeight = 2.0f;
        this.mShadowBuffers = new float[4];
    }

    private void drawCandleShadow(Canvas canvas, ICandleDataSet iCandleDataSet) {
        if (!iCandleDataSet.getShowCandleBar()) {
            return;
        }
        Path path = new Path();
        this.mRenderPaint.setShader(null);
        this.mRenderPaint.setColor(iCandleDataSet.getShadowColor());
        int xChartMin = (int) this.mChart.getXChartMin();
        while (true) {
            float f = xChartMin;
            if (f >= this.mChart.getXChartMax()) {
                this.mRenderPaint.setColor(-16776961);
                return;
            }
            float barSpace = 1.0f - iCandleDataSet.getBarSpace();
            float[] fArr = this.mShadowBuffers;
            float f2 = barSpace / 2.0f;
            fArr[0] = f - f2;
            fArr[1] = ((HealthCandleStickChart) this.mChart).getAxisRight().mAxisMaximum;
            float[] fArr2 = this.mShadowBuffers;
            fArr2[2] = f + f2;
            fArr2[3] = ((HealthCandleStickChart) this.mChart).getAxisRight().mAxisMinimum;
            this.mChart.getTransformer(iCandleDataSet.getAxisDependency()).pointValuesToPixel(this.mShadowBuffers);
            RtlTransformer.normalizeRectBuffer(this.mShadowBuffers);
            float[] fArr3 = this.mShadowBuffers;
            float f3 = fArr3[2];
            float f4 = fArr3[0];
            float f5 = (f3 - f4) / 2.0f;
            path.addRoundRect(f4, fArr3[1], f3, fArr3[3], f5, f5, Path.Direction.CW);
            canvas.drawPath(path, this.mRenderPaint);
            path.reset();
            xChartMin++;
        }
    }

    private float getBarPhaseY(int i) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        return waveAnimatorHelper != null ? waveAnimatorHelper.getBarPhaseY(this.mAnimator, i) : this.mAnimator.getPhaseY();
    }

    private float getCircleY(float[] fArr) {
        float f = (fArr[1] + fArr[3]) / 2.0f;
        float f2 = (fArr[2] - fArr[0]) / 2.0f;
        return f + f2 > this.mViewPortHandler.contentBottom() ? this.mViewPortHandler.contentBottom() - f2 : f - f2 < this.mViewPortHandler.contentTop() ? this.mViewPortHandler.contentTop() + f2 : f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer
    public void drawDataSet(Canvas canvas, ICandleDataSet iCandleDataSet) {
        float f;
        char c;
        float f2;
        float fConvertDpToPixel;
        Path path;
        float f3 = 0.0f;
        if (this.mAnimator.getPhaseY() <= 0.0f) {
            return;
        }
        char c2 = 0;
        if (this.isFirst) {
            CandleDataProvider candleDataProvider = this.mChart;
            if ((candleDataProvider instanceof HeartRateBarChart) && ((HeartRateBarChart) candleDataProvider).isCompelLocationToEnd()) {
                f2b.o("HealthCandleStickChartRenderer", this.mChart.getLowestVisibleX() + "/" + this.mChart.getHighestVisibleX() + "/end:" + this.mChart.getXChartMax());
                if (this.mChart.getXChartMax() - this.mChart.getHighestVisibleX() >= 0.5f) {
                    BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider = this.mChart;
                    ((BarLineChartBase) barLineScatterCandleBubbleDataProvider).moveViewToX(barLineScatterCandleBubbleDataProvider.getXChartMax());
                    this.isFirst = false;
                    return;
                }
                this.isFirst = false;
            }
        }
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        this.highestVisibleEntryIndex = 0;
        Transformer transformer = this.mChart.getTransformer(iCandleDataSet.getAxisDependency());
        float barSpace = iCandleDataSet.getBarSpace();
        this.mXBounds.set(this.mChart, iCandleDataSet);
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            ChartAnimator chartAnimator2 = this.mAnimator;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            waveAnimatorHelper.setBarPhases(iCandleDataSet, chartAnimator2, xBounds.min, xBounds.max);
        }
        this.currentHighestY = 0.0f;
        drawCandleShadow(canvas, iCandleDataSet);
        float f4 = 2.0f;
        float yMax = (iCandleDataSet.getYMax() - iCandleDataSet.getYMin()) / 2.0f;
        int i = this.mXBounds.min;
        while (true) {
            float f5 = i;
            float phaseX = this.mAnimator.getPhaseX();
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            if (f5 > AnimatorUtil.getAnimatedBottom(phaseX, xBounds2.min, xBounds2.max)) {
                return;
            }
            CandleEntry candleEntry = (CandleEntry) iCandleDataSet.getEntryForIndex(i);
            if (candleEntry == null) {
                f = f3;
                c = c2;
                f2 = f4;
            } else {
                float x = candleEntry.getX();
                candleEntry.getOpen();
                candleEntry.getClose();
                float high = candleEntry.getHigh();
                float low = candleEntry.getLow();
                if (x >= this.mChart.getLowestVisibleX() && x <= this.mChart.getHighestVisibleX() && high > this.currentHighestY) {
                    this.currentHighestY = high;
                    this.highestVisibleEntryIndex = i;
                }
                float f6 = (1.0f - barSpace) / f4;
                this.mBodyBuffers[c2] = x - f6;
                float barPhaseY = getBarPhaseY(i);
                float[] fArr = this.mBodyBuffers;
                fArr[1] = yMax + ((high - yMax) * barPhaseY);
                fArr[2] = x + f6;
                fArr[3] = ((low - yMax) * barPhaseY) + yMax;
                transformer.pointValuesToPixel(fArr);
                RtlTransformer.normalizeRectBuffer(this.mBodyBuffers);
                if (!this.forceCandleHeightBiggerThanWidth && high > f3) {
                    float[] fArr2 = this.mBodyBuffers;
                    float fAbs = Math.abs(fArr2[1] - fArr2[3]);
                    float f7 = this.barMinHeight;
                    if (fAbs < f7) {
                        float[] fArr3 = this.mBodyBuffers;
                        fArr3[1] = fArr3[1] + f7;
                    }
                }
                this.mRenderPaint.setStyle(Paint.Style.FILL);
                if (iCandleDataSet.getGradientColor() != null) {
                    GradientColor gradientColor = iCandleDataSet.getGradientColor();
                    Paint paint = this.mRenderPaint;
                    f = f3;
                    float[] fArr4 = this.mBodyBuffers;
                    paint.setShader(new LinearGradient(fArr4[c2], fArr4[1], fArr4[2], fArr4[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
                } else {
                    f = f3;
                    if (iCandleDataSet.getIncreasingColor() == 1122867) {
                        this.mRenderPaint.setColor(iCandleDataSet.getColor(i));
                    } else {
                        this.mRenderPaint.setColor(iCandleDataSet.getIncreasingColor());
                    }
                }
                float[] fArr5 = this.mBodyBuffers;
                float f8 = fArr5[2] - fArr5[c2];
                float f9 = fArr5[3] - fArr5[1];
                float f10 = f8 < f9 ? f8 / f4 : f9 / f4;
                CandleDataProvider candleDataProvider2 = this.mChart;
                c = c2;
                if (candleDataProvider2 instanceof HeartRateBarChart) {
                    float radius = ((HeartRateBarChart) candleDataProvider2).getRadius();
                    Path path2 = new Path();
                    f2 = f4;
                    boolean z = this.forceCandleHeightBiggerThanWidth;
                    if (!z || high == f || f9 < f || f9 >= f8) {
                        if (z) {
                            float[] fArr6 = this.mBodyBuffers;
                            fConvertDpToPixel = Math.abs(fArr6[2] - fArr6[c]);
                        } else {
                            fConvertDpToPixel = Utils.convertDpToPixel(radius);
                        }
                        float f11 = fConvertDpToPixel;
                        float[] fArr7 = this.mBodyBuffers;
                        path2.addRoundRect(fArr7[c], fArr7[1], fArr7[2], fArr7[3], f11, f11, Path.Direction.CW);
                        path = path2;
                    } else {
                        float[] fArr8 = this.mBodyBuffers;
                        path2.addCircle((fArr8[c] + fArr8[2]) / f2, getCircleY(fArr8), (f8 / f2) * barPhaseY, Path.Direction.CW);
                        path = path2;
                    }
                    canvas.drawPath(path, this.mRenderPaint);
                } else {
                    f2 = f4;
                    float[] fArr9 = this.mBodyBuffers;
                    RectF rectF = new RectF(fArr9[c], fArr9[1], fArr9[2], fArr9[3]);
                    canvas.drawPath(PathUtil.roundedRectPath(rectF.left, rectF.top, rectF.right, rectF.bottom, f10, f10, true, true, true, true), this.mRenderPaint);
                }
            }
            i++;
            f3 = f;
            c2 = c;
            f4 = f2;
        }
    }

    public float getBarWidth() {
        float[] fArr = this.mBodyBuffers;
        return fArr[2] - fArr[0];
    }

    public float getCurrentHighestY() {
        return this.currentHighestY;
    }

    public int getHighestVisibleEntryIndex() {
        return this.highestVisibleEntryIndex;
    }

    public void setBarMinHeight(float f) {
        this.barMinHeight = f;
    }

    public void setForceCandleHeightBiggerThanWidth(boolean z) {
        this.forceCandleHeightBiggerThanWidth = z;
    }

    public void setForceRadiusHalfBarWidth(boolean z) {
        this.forceRadiusHalfBarWidth = z;
    }
}
