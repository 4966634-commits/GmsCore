package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.listener.OnCandleHighestAllMiddleIndexListener;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;

/* loaded from: classes10.dex */
public class HeartRateCandleChartRenderer extends BaseCandleStickChartRenderer {
    private static String TAG = "HeartRateCandleChartRenderer";
    private float barDp;
    private boolean drawCandleMode;
    private boolean forceCandleHeightBiggerThanWidth;
    private int highestVisibleIndexInAllBar;
    private int highestVisibleIndexInMiddleBar;
    private int highestVisibleIndexInMiddleV2Bar;
    private float highestVisibleValueInAllBar;
    private boolean lastBarNotDraw;
    private float lowestVisibleIndexInAllBar;
    private float lowestVisibleValueInAllBar;
    private float[] mShadowBuffers;
    private OnCandleHighestAllMiddleIndexListener onCandleHighestAllMiddleIndexListener;
    private float radius;
    private WaveAnimatorHelper waveAnimatorHelper;

    public HeartRateCandleChartRenderer(CandleDataProvider candleDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(candleDataProvider, chartAnimator, viewPortHandler);
        this.mShadowBuffers = new float[4];
        this.drawCandleMode = false;
        this.highestVisibleIndexInAllBar = -1;
        this.highestVisibleIndexInMiddleBar = -1;
        this.highestVisibleIndexInMiddleV2Bar = -1;
        this.highestVisibleValueInAllBar = 0.0f;
        this.lowestVisibleValueInAllBar = 0.0f;
        this.lowestVisibleIndexInAllBar = -1.0f;
        this.lastBarNotDraw = false;
        this.radius = Utils.convertDpToPixel(33.3f);
        this.forceCandleHeightBiggerThanWidth = true;
        this.barDp = 5.0f;
    }

    private float getPhaseY(int i) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        return waveAnimatorHelper != null ? waveAnimatorHelper.getBarPhaseY(this.mAnimator, i) : this.mAnimator.getPhaseY();
    }

    private int getValidIndex(ICandleDataSet iCandleDataSet, int i) {
        return Math.min(iCandleDataSet.getEntryCount() - 1, Math.max(0, i));
    }

    private boolean isInXBounds(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    private boolean isInvalidData(HeartRateCandleEntry heartRateCandleEntry) {
        return heartRateCandleEntry.getHigh() == 0.0f && heartRateCandleEntry.getLow() == 0.0f && heartRateCandleEntry.getMiddleHigh() == 0.0f && heartRateCandleEntry.getMiddleLow() == 0.0f;
    }

    private boolean needDrawCircle(float[] fArr) {
        if (fArr != null && fArr.length == 4) {
            float f = fArr[2] - fArr[0];
            float f2 = fArr[3];
            if (f > f2 - fArr[1] && f2 < this.mViewPortHandler.contentBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer
    public void drawDataSet(Canvas canvas, ICandleDataSet iCandleDataSet) {
        float f;
        char c;
        ChartAnimator chartAnimator = this.mAnimator;
        if ((chartAnimator instanceof CustomChartAnimator) && this.waveAnimatorHelper == null) {
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        if (iCandleDataSet.getEntryCount() <= 0) {
            return;
        }
        Transformer transformer = this.mChart.getTransformer(iCandleDataSet.getAxisDependency());
        float f2 = 2.0f;
        float f3 = this.barDp / 2.0f;
        iCandleDataSet.getShowCandleBar();
        this.mXBounds.set(this.mChart, iCandleDataSet);
        this.mRenderPaint.setStrokeWidth(iCandleDataSet.getShadowWidth());
        iCandleDataSet.getYMax();
        iCandleDataSet.getYMin();
        float phaseX = this.mAnimator.getPhaseX();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        int validIndex = getValidIndex(iCandleDataSet, Math.round(AnimatorUtil.getAnimatedBottom(phaseX, xBounds.min, xBounds.max)));
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            ChartAnimator chartAnimator2 = this.mAnimator;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            waveAnimatorHelper.setBarPhases(iCandleDataSet, chartAnimator2, xBounds2.min, xBounds2.max);
        }
        float highestVisibleX = this.mChart.getHighestVisibleX();
        float lowestVisibleX = this.mChart.getLowestVisibleX();
        int i = this.mXBounds.min;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f4 = 210.0f;
        float f5 = -1.0f;
        float f6 = -1.0f;
        float f7 = -1.0f;
        int i5 = -1;
        while (i <= validIndex) {
            float phaseY = getPhaseY(i);
            float f8 = f2;
            HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) iCandleDataSet.getEntryForIndex(i);
            if (heartRateCandleEntry != null) {
                float x = heartRateCandleEntry.getX();
                float middleHigh = heartRateCandleEntry.getMiddleHigh();
                float middleLow = heartRateCandleEntry.getMiddleLow();
                float middleHighV2 = heartRateCandleEntry.getMiddleHighV2();
                float middleLowV2 = heartRateCandleEntry.getMiddleLowV2();
                float high = heartRateCandleEntry.getHigh();
                float low = heartRateCandleEntry.getLow();
                boolean zIsInXBounds = isInXBounds(x, lowestVisibleX, highestVisibleX);
                if (zIsInXBounds && high >= f5) {
                    i5 = i;
                    f5 = high;
                }
                if (zIsInXBounds && low > 0.0f && low <= f4) {
                    i4 = i;
                    f4 = low;
                }
                if (zIsInXBounds && middleHigh > 0.0f && middleLow > 0.0f && middleHigh >= f6) {
                    i2 = i;
                    f6 = middleHigh;
                }
                if (zIsInXBounds && middleHighV2 > 0.0f && middleLowV2 > 0.0f && (middleHighV2 <= f7 || f7 == -1.0f)) {
                    i3 = i;
                    f7 = middleHighV2;
                }
                f = f3;
                if (((this.lastBarNotDraw && heartRateCandleEntry.getX() % 1440.0f == 0.0f && Math.abs(((float) Math.round(highestVisibleX - f3)) - heartRateCandleEntry.getX()) < 20.0f) || isInvalidData(heartRateCandleEntry)) ? false : iCandleDataSet.getShowCandleBar()) {
                    if (high > low) {
                        float f9 = (high + low) / f8;
                        c = 3;
                        float[] fArr = this.mShadowBuffers;
                        fArr[0] = x - f;
                        fArr[1] = f9 + ((high - f9) * phaseY);
                        fArr[2] = x + f;
                        fArr[3] = f9 + ((low - f9) * phaseY);
                    } else {
                        c = 3;
                        float f10 = (high + low) / f8;
                        float[] fArr2 = this.mShadowBuffers;
                        fArr2[0] = x - f;
                        fArr2[1] = f10 + ((high - f10) * phaseY);
                        fArr2[2] = x + f;
                        fArr2[3] = f10 + (((high - 1.0f) - f10) * phaseY);
                    }
                    if (this.drawCandleMode) {
                        transformer.pointValuesToPixel(this.mShadowBuffers);
                        RtlTransformer.normalizeRectBuffer(this.mShadowBuffers);
                        this.mRenderPaint.setColor(iCandleDataSet.getIncreasingColor());
                        setRoundBarColor(iCandleDataSet, i);
                        this.mRenderPaint.setStyle(iCandleDataSet.getIncreasingPaintStyle());
                        float[] fArr3 = this.mShadowBuffers;
                        float f11 = fArr3[0];
                        float f12 = fArr3[1];
                        float f13 = fArr3[2];
                        float f14 = fArr3[c];
                        float f15 = this.radius;
                        canvas.drawRoundRect(f11, f12, f13, f14, f15, f15, this.mRenderPaint);
                    }
                }
            } else {
                f = f3;
            }
            i++;
            f2 = f8;
            f3 = f;
        }
        OnCandleHighestAllMiddleIndexListener onCandleHighestAllMiddleIndexListener = this.onCandleHighestAllMiddleIndexListener;
        if (onCandleHighestAllMiddleIndexListener != null && (i5 != this.highestVisibleIndexInAllBar || i4 != this.lowestVisibleIndexInAllBar || i2 != this.highestVisibleIndexInMiddleBar || i3 != this.highestVisibleIndexInMiddleV2Bar)) {
            onCandleHighestAllMiddleIndexListener.onHighestVisibleChange(i5, i2, i3, i4, f5, f6, f7, f4);
        }
        float f16 = f4;
        this.highestVisibleIndexInAllBar = i5;
        this.highestVisibleIndexInMiddleBar = i2;
        this.lowestVisibleIndexInAllBar = i4;
        this.lowestVisibleValueInAllBar = f16;
        this.highestVisibleIndexInMiddleV2Bar = i3;
        this.highestVisibleValueInAllBar = f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseCandleStickChartRenderer, com.github.mikephil.charting.renderer.CandleStickChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        CandleData candleData = this.mChart.getCandleData();
        for (Highlight highlight : highlightArr) {
            ILineScatterCandleRadarDataSet iLineScatterCandleRadarDataSet = (ICandleDataSet) candleData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iLineScatterCandleRadarDataSet != null && iLineScatterCandleRadarDataSet.isHighlightEnabled()) {
                CandleEntry candleEntry = (CandleEntry) iLineScatterCandleRadarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(candleEntry, iLineScatterCandleRadarDataSet)) {
                    MPPointD pixelForValues = this.mChart.getTransformer(iLineScatterCandleRadarDataSet.getAxisDependency()).getPixelForValues(candleEntry.getX(), candleEntry instanceof HeartRateCandleEntry ? candleEntry.getHigh() : (candleEntry.getLow() + candleEntry.getHigh()) / 2.0f);
                    highlight.setDraw((float) pixelForValues.x, (float) pixelForValues.y);
                    drawHighlightLines(canvas, (float) pixelForValues.x, (float) pixelForValues.y, iLineScatterCandleRadarDataSet);
                }
            }
        }
    }

    public void enableLastBarNotDraw() {
        this.lastBarNotDraw = true;
    }

    public int getHighestVisibleIndexInAllBar() {
        return this.highestVisibleIndexInAllBar;
    }

    public int getHighestVisibleIndexInMiddleBar() {
        return this.highestVisibleIndexInMiddleBar;
    }

    public int getHighestVisibleIndexInMiddleV2Bar() {
        return this.highestVisibleIndexInMiddleV2Bar;
    }

    public float getHighestVisibleValueInAllBar() {
        return this.highestVisibleValueInAllBar;
    }

    public float getLowestVisibleValueInAllBar() {
        return this.lowestVisibleValueInAllBar;
    }

    public float getRadius() {
        return this.radius;
    }

    public void setBarWidth(float f) {
        this.barDp = f;
    }

    public void setDrawCandleMode(boolean z) {
        this.drawCandleMode = z;
    }

    public void setForceCandleHeightBiggerThanWidth(boolean z) {
        this.forceCandleHeightBiggerThanWidth = z;
    }

    public void setOnCandleHighestAllMiddleIndexListener(OnCandleHighestAllMiddleIndexListener onCandleHighestAllMiddleIndexListener) {
        this.onCandleHighestAllMiddleIndexListener = onCandleHighestAllMiddleIndexListener;
    }

    public void setRadius(float f) {
        this.radius = Utils.convertDpToPixel(f);
    }
}
