package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.Range;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.dataprovider.BarLineScatterCandleBubbleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.buffer.BaseBarBuffer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.PathUtil;
import com.oplus.aiunit.vision.f2b;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class BaseBarChartRenderer extends BarChartRenderer {
    private static final String TAG = "BaseBarChartRenderer";
    private int RECT;
    private int ROUND;
    protected BarStyle barStyle;
    protected boolean drawAllShadow;
    protected boolean forceRadiusHalfBarWidth;
    private int highestVisibleEntryIndex;
    private RectF mBarShadowRectBuffer;
    protected float radius;
    protected Path roundClipPath;
    protected Path roundPath;
    protected boolean showBarRoundBottom;
    protected boolean showBarRoundTop;
    private int stackNum;
    protected LinkedList<Float> topBuffer;

    public enum BarStyle {
        RECT,
        ROUND
    }

    public BaseBarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.radius = 0.0f;
        this.showBarRoundTop = true;
        this.showBarRoundBottom = false;
        this.topBuffer = new LinkedList<>();
        this.forceRadiusHalfBarWidth = false;
        this.drawAllShadow = false;
        this.stackNum = 1;
        this.roundPath = new Path();
        this.roundClipPath = new Path();
        this.RECT = 0;
        this.ROUND = 1;
        this.barStyle = BarStyle.ROUND;
        this.mBarShadowRectBuffer = new RectF();
    }

    private void checkIfBufferError() {
        BarData barData = this.mChart.getBarData();
        boolean z = this.mBarBuffers == null || barData.getDataSetCount() != this.mBarBuffers.length;
        if (!z) {
            for (int i = 0; i < barData.getDataSetCount(); i++) {
                IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
                int entryCount = iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1);
                BarBuffer barBuffer = this.mBarBuffers[i];
                if (barBuffer == null || barBuffer.size() < entryCount) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("barBuffers.size:");
                    BarBuffer barBuffer2 = this.mBarBuffers[i];
                    sb.append(barBuffer2 == null ? 0 : barBuffer2.size());
                    sb.append(",dataSize:");
                    sb.append(entryCount);
                    f2b.g(TAG, sb.toString());
                    z = true;
                }
            }
        }
        if (z) {
            f2b.g(TAG, "checkIfBufferError initBuffers");
            initBuffers();
        }
    }

    private int getValidIndex(BarBuffer barBuffer, int i) {
        if (i >= 0) {
            if (i >= barBuffer.buffer.length) {
                return r0.length - 1;
            }
        }
        return i;
    }

    private float getYChartMin() {
        BarLineScatterCandleBubbleDataProvider barLineScatterCandleBubbleDataProvider = this.mChart;
        if (!(barLineScatterCandleBubbleDataProvider instanceof BarLineChartBase)) {
            return 0.0f;
        }
        BarLineChartBase barLineChartBase = (BarLineChartBase) barLineScatterCandleBubbleDataProvider;
        return Math.min(barLineChartBase.getAxisLeft().isEnabled() ? barLineChartBase.getAxisLeft().mAxisMinimum : 0.0f, barLineChartBase.getAxisRight().isEnabled() ? barLineChartBase.getAxisRight().mAxisMinimum : 0.0f);
    }

    private void setBarGradientColor(IBarDataSet iBarDataSet, BarBuffer barBuffer, int i) {
        if (iBarDataSet.getGradientColor() != null) {
            GradientColor gradientColor = iBarDataSet.getGradientColor();
            Paint paint = this.mRenderPaint;
            float[] fArr = barBuffer.buffer;
            float f = fArr[i];
            paint.setShader(new LinearGradient(f, fArr[i + 3], f, fArr[i + 1], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
            return;
        }
        if (iBarDataSet.getGradientColors() != null) {
            Paint paint2 = this.mRenderPaint;
            float[] fArr2 = barBuffer.buffer;
            float f2 = fArr2[i];
            float f3 = fArr2[i + 3];
            float f4 = fArr2[i + 1];
            int i2 = i / 4;
            paint2.setShader(new LinearGradient(f2, f3, f2, f4, iBarDataSet.getGradientColor(i2).getStartColor(), iBarDataSet.getGradientColor(i2).getEndColor(), Shader.TileMode.MIRROR));
        }
    }

    private void setBarSolidColor(IBarDataSet iBarDataSet, int i) {
        if (iBarDataSet.getColors().size() == 1) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        } else {
            this.mRenderPaint.setColor(iBarDataSet.getColor(i / 4));
        }
    }

    private void setBarStackColor(IBarDataSet iBarDataSet, BarBuffer barBuffer, int i) {
        MPPointF barHeightRange = getBarHeightRange(barBuffer, this.stackNum, i);
        float f = getBarWidthRange(barBuffer, i).x;
        this.mRenderPaint.setShader(new LinearGradient(f, barHeightRange.x, f, barHeightRange.y, getBarColorList(iBarDataSet), getBarColorPos(iBarDataSet, barBuffer, i), Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setShadowBuffer(IBarDataSet iBarDataSet, int i) {
        float barWidth = this.mChart.getBarData().getBarWidth() / 2.0f;
        if (this.drawAllShadow) {
            RectF rectF = this.mBarShadowRectBuffer;
            float f = i;
            rectF.left = f - barWidth;
            rectF.right = f + barWidth;
            return;
        }
        float x = ((BarEntry) iBarDataSet.getEntryForIndex(i)).getX();
        RectF rectF2 = this.mBarShadowRectBuffer;
        rectF2.left = x - barWidth;
        rectF2.right = x + barWidth;
    }

    public void drawBar(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer) {
        BaseBarChartRenderer baseBarChartRenderer;
        Canvas canvas2;
        IBarDataSet iBarDataSet2;
        BarBuffer barBuffer2;
        boolean z = iBarDataSet.getBarBorderWidth() > 0.0f;
        int stackSize = iBarDataSet.getStackSize();
        boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
        int stackSize2 = this.mXBounds.min * 4 * stackSize;
        while (true) {
            float f = stackSize2;
            float phaseX = this.mAnimator.getPhaseX();
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            if (f > AnimatorUtil.getAnimatedBottom(phaseX, xBounds.min, xBounds.max) * 4.0f * stackSize) {
                return;
            }
            ViewPortHandler viewPortHandler = this.mViewPortHandler;
            float[] fArr = barBuffer.buffer;
            if (!zIsRtl ? !viewPortHandler.isInBoundsLeft(fArr[stackSize2 + 2]) : !viewPortHandler.isInBoundsRight(fArr[stackSize2])) {
                ViewPortHandler viewPortHandler2 = this.mViewPortHandler;
                float[] fArr2 = barBuffer.buffer;
                if (zIsRtl) {
                    if (!viewPortHandler2.isInBoundsLeft(fArr2[stackSize2 + 2])) {
                        return;
                    }
                } else if (!viewPortHandler2.isInBoundsRight(fArr2[stackSize2])) {
                    return;
                }
                this.setBarPaintColor(iBarDataSet, barBuffer, stackSize2);
                if (this.barStyle == BarStyle.ROUND) {
                    baseBarChartRenderer = this;
                    canvas2 = canvas;
                    iBarDataSet2 = iBarDataSet;
                    barBuffer2 = barBuffer;
                    baseBarChartRenderer.drawRoundBar(canvas2, iBarDataSet2, barBuffer2, stackSize2, this.mAnimator.getPhaseY());
                    stackSize2 += (iBarDataSet2.getStackSize() - 1) * 4;
                } else {
                    baseBarChartRenderer = this;
                    canvas2 = canvas;
                    iBarDataSet2 = iBarDataSet;
                    barBuffer2 = barBuffer;
                    float phaseY = baseBarChartRenderer.mAnimator.getPhaseY();
                    float[] fArr3 = barBuffer2.buffer;
                    float f2 = fArr3[stackSize2];
                    int i = stackSize2 + 3;
                    float fMin = Math.min(fArr3[i] - baseBarChartRenderer.getMinHeight(), barBuffer2.buffer[stackSize2 + 1]);
                    float[] fArr4 = barBuffer2.buffer;
                    canvas2.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY, f2, fMin, fArr4[stackSize2 + 2], fArr4[i]), baseBarChartRenderer.mRenderPaint);
                }
                if (z) {
                    float phaseY2 = baseBarChartRenderer.mAnimator.getPhaseY();
                    float[] fArr5 = barBuffer2.buffer;
                    float f3 = fArr5[stackSize2];
                    int i2 = stackSize2 + 3;
                    float fMin2 = Math.min(fArr5[i2] - baseBarChartRenderer.getMinHeight(), barBuffer2.buffer[stackSize2 + 1]);
                    float[] fArr6 = barBuffer2.buffer;
                    canvas2.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY2, f3, fMin2, fArr6[stackSize2 + 2], fArr6[i2]), baseBarChartRenderer.mBarBorderPaint);
                }
            } else {
                baseBarChartRenderer = this;
                canvas2 = canvas;
                iBarDataSet2 = iBarDataSet;
                barBuffer2 = barBuffer;
            }
            stackSize2 += 4;
            this = baseBarChartRenderer;
            canvas = canvas2;
            iBarDataSet = iBarDataSet2;
            barBuffer = barBuffer2;
        }
    }

    public void drawBarShadow(Canvas canvas, IBarDataSet iBarDataSet, Transformer transformer) {
        float phaseX = this.mAnimator.getPhaseX();
        this.mAnimator.getPhaseY();
        this.mShadowPaint.setColor(iBarDataSet.getBarShadowColor());
        int xChartMax = this.drawAllShadow ? (int) this.mChart.getXChartMax() : Math.min((int) Math.ceil(iBarDataSet.getEntryCount() * phaseX), iBarDataSet.getEntryCount());
        for (int xChartMin = this.drawAllShadow ? (int) this.mChart.getXChartMin() : 0; xChartMin < xChartMax; xChartMin++) {
            setShadowBuffer(iBarDataSet, xChartMin);
            transformer.rectValueToPixel(this.mBarShadowRectBuffer);
            RtlTransformer.normalizeRect(this.mBarShadowRectBuffer);
            if (this.mViewPortHandler.isInBoundsLeft(this.mBarShadowRectBuffer.right)) {
                if (!this.mViewPortHandler.isInBoundsRight(this.mBarShadowRectBuffer.left)) {
                    return;
                }
                this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                if (this.showBarRoundTop || this.showBarRoundBottom) {
                    float fWidth = (this.mBarShadowRectBuffer.width() < this.mBarShadowRectBuffer.height() ? this.mBarShadowRectBuffer.width() : this.mBarShadowRectBuffer.height()) / 2.0f;
                    float f = this.radius;
                    float f2 = (f <= 0.0f || f >= fWidth) ? fWidth : f;
                    RectF rectF = this.mBarShadowRectBuffer;
                    float f3 = rectF.left;
                    float f4 = rectF.top;
                    float f5 = rectF.right;
                    float f6 = rectF.bottom;
                    boolean z = this.showBarRoundTop;
                    boolean z2 = this.showBarRoundBottom;
                    canvas.drawPath(PathUtil.roundedRectPath(f3, f4, f5, f6, f2, f2, z, z, z2, z2), this.mShadowPaint);
                } else {
                    canvas.drawRect(this.mBarShadowRectBuffer, this.mShadowPaint);
                }
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    public void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.highestVisibleEntryIndex = 0;
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        this.mXBounds.set(this.mChart, iBarDataSet);
        this.stackNum = iBarDataSet.getStackSize();
        if (this.mChart.isDrawBarShadowEnabled()) {
            drawBarShadow(canvas, iBarDataSet, transformer);
        }
        checkIfBufferError();
        BarBuffer barBuffer = this.mBarBuffers[i];
        putDataInBuffer(iBarDataSet, barBuffer, transformer, i);
        int iSave = canvas.save();
        drawBar(canvas, iBarDataSet, barBuffer);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        float y;
        float f;
        if (highlightArr != null) {
            BarData barData = this.mChart.getBarData();
            for (Highlight highlight : highlightArr) {
                IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(highlight.getDataSetIndex());
                if (iBarDataSet != null && iBarDataSet.isHighlightEnabled()) {
                    BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                    if (isInBoundsX(barEntry, iBarDataSet)) {
                        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                        this.mHighlightPaint.setColor(iBarDataSet.getHighLightColor());
                        this.mHighlightPaint.setAlpha(iBarDataSet.getHighLightAlpha());
                        if (highlight.getStackIndex() < 0 || !barEntry.isStacked()) {
                            y = barEntry.getY();
                            f = 0.0f;
                        } else if (this.mChart.isHighlightFullBarEnabled()) {
                            y = barEntry.getPositiveSum();
                            f = -barEntry.getNegativeSum();
                        } else if (barEntry.getRanges() != null) {
                            Range range = barEntry.getRanges()[highlight.getStackIndex()];
                            float f2 = range.from;
                            f = range.to;
                            y = f2;
                        } else {
                            f2b.g(TAG, "BarEntry Range is null");
                        }
                        prepareBarHighlight(barEntry.getX(), y, f, barData.getBarWidth() / 2.0f, transformer);
                        setHighlightDrawPos(highlight, this.mBarRect);
                        canvas.drawRect(this.mBarRect, this.mHighlightPaint);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawNonStackBarValues(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer, float f, float f2, MPPointF mPPointF) {
        ValueFormatter valueFormatter = iBarDataSet.getValueFormatter();
        for (int i = 0; i < barBuffer.buffer.length * this.mAnimator.getPhaseX(); i += 4) {
            float[] fArr = barBuffer.buffer;
            float f3 = (fArr[i] + fArr[i + 2]) / 2.0f;
            if (!this.mViewPortHandler.isInBoundsRight(f3)) {
                return;
            }
            int i2 = i + 1;
            if (this.mViewPortHandler.isInBoundsY(barBuffer.buffer[i2]) && this.mViewPortHandler.isInBoundsLeft(f3)) {
                int i3 = i / 4;
                BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i3);
                float y = barEntry.getY();
                if (iBarDataSet.isDrawValuesEnabled()) {
                    drawValue(canvas, valueFormatter.getBarLabel(barEntry), f3, y >= 0.0f ? barBuffer.buffer[i2] + f : barBuffer.buffer[i + 3] + f2, iBarDataSet.getValueTextColor(i3));
                }
                if (barEntry.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                    Drawable icon = barEntry.getIcon();
                    Utils.drawImage(canvas, icon, (int) (f3 + mPPointF.x), (int) ((y >= 0.0f ? barBuffer.buffer[i2] + f : barBuffer.buffer[i + 3] + f2) + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawNonStackValueInStackDataSet(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer, int i, int i2, float f, float f2, MPPointF mPPointF) {
        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i);
        int valueTextColor = iBarDataSet.getValueTextColor(i);
        ValueFormatter valueFormatter = iBarDataSet.getValueFormatter();
        float[] fArr = barBuffer.buffer;
        float f3 = (fArr[i2] + fArr[i2 + 2]) / 2.0f;
        if (iBarDataSet.isDrawValuesEnabled()) {
            drawValue(canvas, valueFormatter.getBarLabel(barEntry), f3, barBuffer.buffer[i2 + 1] + (barEntry.getY() >= 0.0f ? f : f2), valueTextColor);
        }
        if (barEntry.getIcon() == null || !iBarDataSet.isDrawIconsEnabled()) {
            return;
        }
        Drawable icon = barEntry.getIcon();
        Utils.drawImage(canvas, icon, (int) (f3 + mPPointF.x), (int) (barBuffer.buffer[i2 + 1] + (barEntry.getY() >= 0.0f ? f : f2) + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
    }

    public void drawRoundBar(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer, int i, float f) {
        float f2;
        this.roundPath.reset();
        float fAbs = this.radius;
        boolean z = this.showBarRoundTop;
        if (z && !this.showBarRoundBottom) {
            f2 = 0.0f;
        } else if (z || !this.showBarRoundBottom) {
            f2 = fAbs;
        } else {
            f2 = fAbs;
            fAbs = 0.0f;
        }
        MPPointF barHeightRange = getBarHeightRange(barBuffer, this.stackNum, i);
        setBarPaintColor(iBarDataSet, barBuffer, i);
        if (this.forceRadiusHalfBarWidth) {
            if (this.showBarRoundTop) {
                float[] fArr = barBuffer.buffer;
                fAbs = Math.abs(fArr[i + 2] - fArr[i]) / 2.0f;
            } else {
                fAbs = 0.0f;
            }
            f2 = this.showBarRoundBottom ? fAbs : 0.0f;
        }
        Path path = this.roundPath;
        float phaseY = this.mAnimator.getPhaseY();
        float[] fArr2 = barBuffer.buffer;
        path.addRoundRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY, fArr2[i], barHeightRange.y, fArr2[i + 2], barHeightRange.x), new float[]{fAbs, fAbs, fAbs, fAbs, f2, f2, f2, f2}, Path.Direction.CW);
        MPPointF.recycleInstance(barHeightRange);
        canvas.drawPath(this.roundPath, this.mRenderPaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawStackBarValues(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer, float f, float f2, MPPointF mPPointF) {
        int i;
        int i2;
        float[] fArr;
        int i3;
        float f3;
        float f4;
        BaseBarChartRenderer baseBarChartRenderer;
        int i4;
        IBarDataSet iBarDataSet2;
        Canvas canvas2;
        MPPointF mPPointF2;
        float f5;
        BaseBarChartRenderer baseBarChartRenderer2 = this;
        IBarDataSet iBarDataSet3 = iBarDataSet;
        BarBuffer barBuffer2 = barBuffer;
        float phaseY = baseBarChartRenderer2.mAnimator.getPhaseY();
        ValueFormatter valueFormatter = iBarDataSet3.getValueFormatter();
        Transformer transformer = baseBarChartRenderer2.mChart.getTransformer(iBarDataSet3.getAxisDependency());
        int i5 = 0;
        int length = 0;
        while (i5 < iBarDataSet3.getEntryCount() * baseBarChartRenderer2.mAnimator.getPhaseX()) {
            BarEntry barEntry = (BarEntry) iBarDataSet3.getEntryForIndex(i5);
            float[] yVals = barEntry.getYVals();
            float[] fArr2 = barBuffer2.buffer;
            float f6 = (fArr2[length] + fArr2[length + 2]) / 2.0f;
            if (yVals != null) {
                IBarDataSet iBarDataSet4 = iBarDataSet3;
                int i6 = i5;
                i = length;
                int length2 = yVals.length * 2;
                float[] fArr3 = new float[length2];
                float f7 = -barEntry.getNegativeSum();
                float f8 = 0.0f;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length2) {
                    float f9 = yVals[i8];
                    if (f9 == 0.0f && (f8 == 0.0f || f7 == 0.0f)) {
                        float f10 = f7;
                        f7 = f9;
                        f5 = f10;
                    } else if (f9 >= 0.0f) {
                        f8 += f9;
                        f5 = f7;
                        f7 = f8;
                    } else {
                        f5 = f7 - f9;
                    }
                    fArr3[i7 + 1] = f7 * phaseY;
                    i7 += 2;
                    i8++;
                    f7 = f5;
                }
                transformer.pointValuesToPixel(fArr3);
                int i9 = 0;
                while (i9 < length2) {
                    int i10 = i9 / 2;
                    float f11 = yVals[i10];
                    int i11 = length2;
                    float fMin = Math.min(fArr3[i9 + 1], baseBarChartRenderer2.mViewPortHandler.contentBottom() - baseBarChartRenderer2.getMinHeight()) + (((f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1)) == 0 && (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1)) == 0 && (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1)) > 0) || (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1)) < 0 ? f2 : f);
                    if (!baseBarChartRenderer2.mViewPortHandler.isInBoundsRight(f6)) {
                        break;
                    }
                    if (baseBarChartRenderer2.mViewPortHandler.isInBoundsLeft(f6)) {
                        int stackedBarValuesColor = baseBarChartRenderer2.getStackedBarValuesColor(iBarDataSet4, i6, i10);
                        if (iBarDataSet4.isDrawValuesEnabled()) {
                            fArr = fArr3;
                            i3 = i9;
                            float f12 = f6;
                            canvas2 = canvas;
                            baseBarChartRenderer2.drawValue(canvas2, valueFormatter.getBarStackedLabel(f11, barEntry), f12, fMin, stackedBarValuesColor);
                            f3 = fMin;
                            f4 = f12;
                            baseBarChartRenderer = this;
                            mPPointF2 = mPPointF;
                            iBarDataSet2 = iBarDataSet4;
                            i4 = i6;
                        } else {
                            fArr = fArr3;
                            i3 = i9;
                            f3 = fMin;
                            f4 = f6;
                            baseBarChartRenderer = this;
                            i4 = i6;
                            iBarDataSet2 = iBarDataSet4;
                            canvas2 = canvas;
                            mPPointF2 = mPPointF;
                        }
                        baseBarChartRenderer.drawStackedBarIcons(canvas2, iBarDataSet2, i4, f4, f3, mPPointF2);
                    } else {
                        fArr = fArr3;
                        i3 = i9;
                        f4 = f6;
                        i4 = i6;
                    }
                    iBarDataSet4 = iBarDataSet;
                    i6 = i4;
                    f6 = f4;
                    fArr3 = fArr;
                    length2 = i11;
                    i9 = i3 + 2;
                    baseBarChartRenderer2 = this;
                }
                i2 = i6;
            } else {
                if (!baseBarChartRenderer2.mViewPortHandler.isInBoundsRight(f6)) {
                    return;
                }
                if (baseBarChartRenderer2.mViewPortHandler.isInBoundsY(barBuffer2.buffer[length + 1]) && baseBarChartRenderer2.mViewPortHandler.isInBoundsLeft(f6)) {
                    baseBarChartRenderer2.drawNonStackValueInStackDataSet(canvas, iBarDataSet3, barBuffer2, i5, length, f, f2, mPPointF);
                    i = length;
                    i2 = i5;
                } else {
                    barBuffer2 = barBuffer;
                    i5 = i5;
                    length = length;
                    iBarDataSet3 = iBarDataSet3;
                }
            }
            length = yVals == null ? i + 4 : i + (yVals.length * 4);
            i5 = i2 + 1;
            baseBarChartRenderer2 = this;
            iBarDataSet3 = iBarDataSet;
            barBuffer2 = barBuffer;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawStackedBarIcons(Canvas canvas, IBarDataSet iBarDataSet, int i, float f, float f2, MPPointF mPPointF) {
        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i);
        if (barEntry.getIcon() == null || !iBarDataSet.isDrawIconsEnabled()) {
            return;
        }
        Drawable icon = barEntry.getIcon();
        Utils.drawImage(canvas, icon, (int) (f + mPPointF.x), (int) (f2 + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(Canvas canvas) {
        BaseBarChartRenderer baseBarChartRenderer;
        Canvas canvas2;
        if (isDrawingValuesAllowed(this.mChart)) {
            List<T> dataSets = this.mChart.getBarData().getDataSets();
            float fConvertDpToPixel = Utils.convertDpToPixel(4.5f);
            boolean zIsDrawValueAboveBarEnabled = this.mChart.isDrawValueAboveBarEnabled();
            int i = 0;
            while (i < this.mChart.getBarData().getDataSetCount()) {
                IBarDataSet iBarDataSet = (IBarDataSet) dataSets.get(i);
                if (this.shouldDrawValues(iBarDataSet)) {
                    this.applyValueTextStyle(iBarDataSet);
                    boolean zIsInverted = this.mChart.isInverted(iBarDataSet.getAxisDependency());
                    float fCalcTextHeight = Utils.calcTextHeight(this.mValuePaint, "8");
                    float f = zIsDrawValueAboveBarEnabled ? -fConvertDpToPixel : fCalcTextHeight + fConvertDpToPixel;
                    float f2 = zIsDrawValueAboveBarEnabled ? fCalcTextHeight + fConvertDpToPixel : -fConvertDpToPixel;
                    if (zIsInverted) {
                        f = (-f) - fCalcTextHeight;
                        f2 = (-f2) - fCalcTextHeight;
                    }
                    float f3 = f;
                    float f4 = f2;
                    BarBuffer barBuffer = this.mBarBuffers[i];
                    MPPointF mPPointF = MPPointF.getInstance(iBarDataSet.getIconsOffset());
                    mPPointF.x = Utils.convertDpToPixel(mPPointF.x);
                    mPPointF.y = Utils.convertDpToPixel(mPPointF.y);
                    if (iBarDataSet.isStacked()) {
                        baseBarChartRenderer = this;
                        canvas2 = canvas;
                        baseBarChartRenderer.drawStackBarValues(canvas2, iBarDataSet, barBuffer, f3, f4, mPPointF);
                    } else {
                        baseBarChartRenderer = this;
                        canvas2 = canvas;
                        baseBarChartRenderer.drawNonStackBarValues(canvas2, iBarDataSet, barBuffer, f3, f4, mPPointF);
                    }
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    baseBarChartRenderer = this;
                    canvas2 = canvas;
                }
                i++;
                this = baseBarChartRenderer;
                canvas = canvas2;
            }
        }
    }

    public int[] getBarColorList(IBarDataSet iBarDataSet) {
        int size = iBarDataSet.getColors().size() == 1 ? 1 : (iBarDataSet.getColors().size() * 3) - 2;
        if (size == 1) {
            return new int[]{iBarDataSet.getColor()};
        }
        int[] iArr = new int[size];
        int i = 0;
        while (i < iBarDataSet.getColors().size()) {
            int i2 = i * 3;
            int i3 = i2 + 1;
            if (i3 > size - 1) {
                iArr[i2] = iBarDataSet.getColor(i);
                return iArr;
            }
            iArr[i2] = iBarDataSet.getColor(i);
            iArr[i3] = iBarDataSet.getColor(i);
            i++;
            iArr[i2 + 2] = iBarDataSet.getColor(i);
        }
        return iArr;
    }

    public float[] getBarColorPos(IBarDataSet iBarDataSet, BarBuffer barBuffer, int i) {
        int stackSize = iBarDataSet.getStackSize() == 1 ? 1 : (iBarDataSet.getStackSize() * 3) - 2;
        if (stackSize == 1) {
            return new float[]{1.0f};
        }
        float[] fArr = new float[stackSize];
        MPPointF barHeightRange = getBarHeightRange(barBuffer, iBarDataSet.getStackSize(), i);
        float fAbs = Math.abs(barHeightRange.x - barHeightRange.y);
        for (int i2 = 0; i2 < iBarDataSet.getStackSize(); i2++) {
            int i3 = i2 * 3;
            int i4 = i2 * 4;
            int i5 = i3 + 1;
            if (i5 > stackSize - 1) {
                fArr[i3] = 1.0f;
                return fArr;
            }
            float fAbs2 = Math.abs(barBuffer.buffer[(i4 + i) + 1] - barHeightRange.x) / fAbs;
            if (this.barStyle == BarStyle.ROUND && iBarDataSet.isDrawValuesEnabled()) {
                fAbs2 = Math.max(fAbs2, getMinHeight() / fAbs);
            }
            fArr[i3] = fAbs2;
            fArr[i5] = fAbs2;
            fArr[i3 + 2] = fAbs2;
        }
        return fArr;
    }

    public MPPointF getBarHeightRange(BarBuffer barBuffer, int i, int i2) {
        MPPointF mPPointF = MPPointF.getInstance();
        float f = barBuffer.buffer[getValidIndex(barBuffer, i2 + 1)];
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (i3 * 4) + i2 + 1;
            if (f > barBuffer.buffer[getValidIndex(barBuffer, i4)]) {
                f = barBuffer.buffer[getValidIndex(barBuffer, i4)];
            }
        }
        float f2 = barBuffer.buffer[getValidIndex(barBuffer, i2 + 3)];
        mPPointF.x = f2;
        mPPointF.y = f;
        if (f2 > f && f2 - f < getMinHeight()) {
            mPPointF.y = mPPointF.x - getMinHeight();
        }
        return mPPointF;
    }

    public RectF getBarRect() {
        return this.mBarRect;
    }

    public MPPointF getBarWidthRange(BarBuffer barBuffer, int i) {
        MPPointF mPPointF = MPPointF.getInstance();
        mPPointF.x = barBuffer.buffer[getValidIndex(barBuffer, i)];
        mPPointF.y = barBuffer.buffer[getValidIndex(barBuffer, i + 2)];
        return mPPointF;
    }

    public int getHighestVisibleEntryIndex() {
        return this.highestVisibleEntryIndex;
    }

    public float getMinHeight() {
        IBarDataSet iBarDataSet = (IBarDataSet) this.mChart.getBarData().getDataSetByIndex(0);
        float fCalcTextHeight = Utils.calcTextHeight(this.mValuePaint, "8");
        float fConvertDpToPixel = Utils.convertDpToPixel(4.5f) * 2.0f;
        if (iBarDataSet.isDrawValuesEnabled()) {
            return fCalcTextHeight + fConvertDpToPixel;
        }
        return 0.0f;
    }

    public float getRadius() {
        return this.radius;
    }

    public int getStackBarHighestBar(Transformer transformer, BarBuffer barBuffer) {
        float[] fArr = {0.0f, 0.0f};
        transformer.pointValuesToPixel(fArr);
        float f = fArr[1];
        int i = 0;
        while (barBuffer.size() > 0) {
            float[] fArr2 = barBuffer.buffer;
            float f2 = fArr2[0];
            float f3 = fArr2[2];
            float f4 = f;
            float f5 = f4;
            for (int i2 = 0; i2 < barBuffer.size(); i2 += 4) {
                float[] fArr3 = barBuffer.buffer;
                if (fArr3[i2] == f2) {
                    float f6 = fArr3[i2 + 3];
                    if (f6 <= f) {
                        float f7 = fArr3[i2 + 1];
                        if (f4 > f7) {
                            i = i2;
                            f4 = f7;
                        }
                    } else if (fArr3[i2 + 1] >= f && f5 < f6) {
                        f5 = f6;
                    }
                }
            }
        }
        return i;
    }

    public int getStackedBarValuesColor(IBarDataSet iBarDataSet, int i, int i2) {
        return iBarDataSet.getValueTextColor(i);
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new BarBuffer[barData.getDataSetCount()];
        for (int i = 0; i < this.mBarBuffers.length; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            this.mBarBuffers[i] = new BaseBarBuffer(getYChartMin(), iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    public boolean isShowBarRoundBottom() {
        return this.showBarRoundBottom;
    }

    public boolean isShowBarRoundTop() {
        return this.showBarRoundTop;
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    public void prepareBarHighlight(float f, float f2, float f3, float f4, Transformer transformer) {
        this.mBarRect.set(f - f4, f2, f + f4, f3);
        transformer.rectToPixelPhase(this.mBarRect, Math.min(this.mAnimator.getPhaseY(), 1.0f));
        RtlTransformer.normalizeRect(this.mBarRect);
    }

    public void putDataInBuffer(IBarDataSet iBarDataSet, BarBuffer barBuffer, Transformer transformer, int i) {
        barBuffer.setDataSet(i);
        barBuffer.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        RtlTransformer.normalizeRectBuffer(barBuffer.buffer);
    }

    public void setBarPaintColor(IBarDataSet iBarDataSet, BarBuffer barBuffer, int i) {
        if (iBarDataSet.getStackSize() > 1 && iBarDataSet.getColors().size() > 1) {
            setBarStackColor(iBarDataSet, barBuffer, i);
        } else if (iBarDataSet.getGradientColor() == null && iBarDataSet.getGradientColors() == null) {
            setBarSolidColor(iBarDataSet, i);
        } else {
            setBarGradientColor(iBarDataSet, barBuffer, i);
        }
    }

    public void setBarStyle(BarStyle barStyle) {
        this.barStyle = barStyle;
    }

    public void setDrawAllShadow(boolean z) {
        this.drawAllShadow = z;
    }

    public void setForceRadiusHalfBarWidth(boolean z) {
        this.forceRadiusHalfBarWidth = z;
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    public void setHighlightDrawPos(Highlight highlight, RectF rectF) {
        super.setHighlightDrawPos(highlight, rectF);
        if (rectF.top < 0.0f) {
            highlight.setDraw(rectF.centerX(), this.mViewPortHandler.getContentRect().top);
        }
    }

    public void setRadius(float f) {
        this.radius = f;
    }

    public void setShowBarRoundBottom(boolean z) {
        this.showBarRoundBottom = z;
    }

    public void setShowBarRoundTop(boolean z) {
        this.showBarRoundTop = z;
    }
}
