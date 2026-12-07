package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.Range;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.buffer.SleepDailyChartBuffer;
import com.heytap.health.core.widget.charts.data.SleepDailyEntry;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;

/* loaded from: classes10.dex */
public class SleepDailyChartRenderer extends BarChartRenderer {
    private RectF mBarShadowRectBuffer;

    public SleepDailyChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.mBarShadowRectBuffer = new RectF();
    }

    private GradientColor getGradientColor(int i, IBarDataSet iBarDataSet) {
        return i != 1 ? i != 2 ? i != 3 ? iBarDataSet.getGradientColors().get(3) : iBarDataSet.getGradientColors().get(2) : iBarDataSet.getGradientColors().get(1) : iBarDataSet.getGradientColors().get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        boolean z = iBarDataSet.getBarBorderWidth() > 0.0f;
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        BarBuffer barBuffer = this.mBarBuffers[i];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(i);
        barBuffer.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        RtlTransformer.normalizeRectBuffer(barBuffer.buffer);
        boolean z2 = iBarDataSet.getColors().size() == 1;
        if (z2) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
        for (int i2 = 0; i2 < barBuffer.size(); i2 += 4) {
            ViewPortHandler viewPortHandler = this.mViewPortHandler;
            float[] fArr = barBuffer.buffer;
            if (zIsRtl) {
                if (viewPortHandler.isInBoundsRight(fArr[i2])) {
                    ViewPortHandler viewPortHandler2 = this.mViewPortHandler;
                    float[] fArr2 = barBuffer.buffer;
                    if (zIsRtl) {
                        if (!viewPortHandler2.isInBoundsLeft(fArr2[i2 + 2])) {
                            return;
                        }
                    } else if (!viewPortHandler2.isInBoundsRight(fArr2[i2])) {
                        return;
                    }
                    if (!z2) {
                        this.mRenderPaint.setColor(iBarDataSet.getColor(i2 / 4));
                    }
                    int i3 = i2 / 4;
                    if (i3 < iBarDataSet.getEntryCount()) {
                        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i3);
                        if (barEntry.getData() != null && (barEntry.getData() instanceof SleepUnitData)) {
                            GradientColor gradientColor = getGradientColor(((SleepUnitData) barEntry.getData()).getType(), iBarDataSet);
                            Paint paint = this.mRenderPaint;
                            float[] fArr3 = barBuffer.buffer;
                            float f = fArr3[i2];
                            paint.setShader(new LinearGradient(f, fArr3[i2 + 3], f, fArr3[i2 + 1], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
                        }
                    }
                    float phaseY2 = this.mAnimator.getPhaseY();
                    float[] fArr4 = barBuffer.buffer;
                    int i4 = i2 + 1;
                    int i5 = i2 + 2;
                    int i6 = i2 + 3;
                    canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY2, fArr4[i2], fArr4[i4], fArr4[i5], fArr4[i6]), this.mRenderPaint);
                    if (z) {
                        float phaseY3 = this.mAnimator.getPhaseY();
                        float[] fArr5 = barBuffer.buffer;
                        canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY3, fArr5[i2], fArr5[i4], fArr5[i5], fArr5[i6]), this.mBarBorderPaint);
                    }
                } else {
                    continue;
                }
            } else if (!viewPortHandler.isInBoundsLeft(fArr[i2 + 2])) {
                continue;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        float y;
        float f;
        BarData barData = this.mChart.getBarData();
        for (Highlight highlight : highlightArr) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iBarDataSet != null && iBarDataSet.isHighlightEnabled()) {
                SleepDailyEntry sleepDailyEntry = (SleepDailyEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(sleepDailyEntry, iBarDataSet)) {
                    Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                    this.mHighlightPaint.setColor(iBarDataSet.getHighLightColor());
                    this.mHighlightPaint.setAlpha(iBarDataSet.getHighLightAlpha());
                    if (highlight.getStackIndex() < 0 || !sleepDailyEntry.isStacked()) {
                        y = sleepDailyEntry.getY();
                        f = 0.0f;
                    } else if (this.mChart.isHighlightFullBarEnabled()) {
                        y = sleepDailyEntry.getPositiveSum();
                        f = -sleepDailyEntry.getNegativeSum();
                    } else {
                        Range range = sleepDailyEntry.getRanges()[highlight.getStackIndex()];
                        float f2 = range.from;
                        f = range.to;
                        y = f2;
                    }
                    prepareBarHighlight(sleepDailyEntry.getX() + (sleepDailyEntry.getDuration() / 2.0f), y, f, sleepDailyEntry.getDuration() / 2.0f, transformer);
                    RtlTransformer.normalizeRect(this.mBarRect);
                    setHighlightDrawPos(highlight, this.mBarRect);
                    canvas.drawRect(this.mBarRect, this.mHighlightPaint);
                }
            }
        }
    }

    public RectF getBarRect() {
        return this.mBarRect;
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new BarBuffer[barData.getDataSetCount()];
        for (int i = 0; i < this.mBarBuffers.length; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            this.mBarBuffers[i] = new SleepDailyChartBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }
}
