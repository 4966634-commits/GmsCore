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
import com.heytap.health.core.widget.charts.data.HealthRect;
import com.heytap.health.core.widget.charts.data.SleepDailyEntry;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;

/* loaded from: classes10.dex */
public class SleepDetailsChartRenderer extends BarChartRenderer {
    private final String TAG;
    private BarData barData;
    private int lineColor;
    private int lineWidth;
    private Paint mLinePaint;
    private Map<Integer, Integer> sleepDrawModelMap;

    public SleepDetailsChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.TAG = "SleepDetailsChartRenderer";
        Paint paint = new Paint(1);
        this.mLinePaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mLinePaint.setStrokeWidth(2.0f);
        this.lineWidth = 2;
    }

    private GradientColor getFilterGradientColor(int i, IBarDataSet iBarDataSet) {
        return i != 1 ? i != 2 ? i != 3 ? iBarDataSet.getGradientColors().get(3) : iBarDataSet.getGradientColors().get(2) : iBarDataSet.getGradientColors().get(1) : iBarDataSet.getGradientColors().get(0);
    }

    private GradientColor getGradientColor(int i, IBarDataSet iBarDataSet) {
        Integer num;
        Map<Integer, Integer> map = this.sleepDrawModelMap;
        return (map == null || !map.containsKey(Integer.valueOf(i)) || (num = this.sleepDrawModelMap.get(Integer.valueOf(i))) == null || num.intValue() == 1) ? getFilterGradientColor(i, iBarDataSet) : iBarDataSet.getGradientColors().get(4);
    }

    public void animate() {
        if (this.mAnimator.getPhaseY() <= 0.0f || this.mAnimator.getPhaseY() >= 1.0f) {
            this.mAnimator.setPhaseY(0.0f);
            this.mAnimator.animateY(500);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0216  */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        int endColor;
        int startColor;
        float x1;
        float x;
        float y1;
        float y;
        boolean z;
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        boolean z2 = true;
        Object[] objArr = iBarDataSet.getBarBorderWidth() > 0.0f;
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
        Object[] objArr2 = iBarDataSet.getColors().size() == 1;
        if (objArr2 != false) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        f2b.o("SleepDetailsChartRenderer", "buffer.size:" + barBuffer.size());
        int i2 = 4;
        if (barBuffer.size() < 4) {
            return;
        }
        float f = this.lineWidth / 2.0f;
        boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
        int i3 = 0;
        while (i3 < barBuffer.size()) {
            int i4 = i3 + 2;
            if (!this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i4]) || !this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[i3])) {
                return;
            }
            if (objArr2 == false) {
                this.mRenderPaint.setColor(iBarDataSet.getColor(i3 / 4));
            }
            int i5 = i3 / 4;
            if (i5 < iBarDataSet.getEntryCount()) {
                float[] fArr = barBuffer.buffer;
                float fContentLeft = fArr[i3];
                float f2 = fArr[i3 + 1];
                float fContentRight = fArr[i4];
                float f3 = fArr[i3 + 3];
                z = z2;
                if (i3 + 7 < fArr.length && fContentRight == fArr[i3 + 4]) {
                    fContentRight += f;
                }
                if (i3 - 4 >= 0 && fArr[i3 - 2] == fContentLeft) {
                    fContentLeft -= f;
                }
                if (fContentLeft < this.mViewPortHandler.contentLeft()) {
                    fContentLeft = this.mViewPortHandler.contentLeft();
                }
                float f4 = fContentLeft;
                if (fContentRight > this.mViewPortHandler.contentRight()) {
                    fContentRight = this.mViewPortHandler.contentRight();
                }
                BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i5);
                if (barEntry.getData() != null && (barEntry.getData() instanceof SleepUnitData)) {
                    GradientColor gradientColor = getGradientColor(((SleepUnitData) barEntry.getData()).getType(), iBarDataSet);
                    Paint paint = this.mRenderPaint;
                    LinearGradient linearGradient = new LinearGradient(f4, f3, f4, f2, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR);
                    f3 = f3;
                    f2 = f2;
                    paint.setShader(linearGradient);
                }
                float f5 = fContentRight;
                float f6 = f3;
                canvas.drawRect(f4, f3 - ((f3 - f2) * this.mAnimator.getPhaseY()), f5, f6, this.mRenderPaint);
                if (objArr != false) {
                    canvas.drawRect(f4, f2, f5, f6, this.mBarBorderPaint);
                }
            } else {
                z = z2;
            }
            i3 += 4;
            z2 = z;
        }
        BarEntry barEntry2 = (BarEntry) iBarDataSet.getEntryForIndex(0);
        float[] fArr2 = barBuffer.buffer;
        HealthRect healthRect = new HealthRect(fArr2[0], fArr2[z2 ? 1 : 0], fArr2[2], fArr2[3], barEntry2.getData());
        while (i2 < barBuffer.size()) {
            BarEntry barEntry3 = (BarEntry) iBarDataSet.getEntryForIndex(i2 / 4);
            float[] fArr3 = barBuffer.buffer;
            HealthRect healthRect2 = new HealthRect(fArr3[i2], fArr3[i2 + 1], fArr3[i2 + 2], fArr3[i2 + 3], barEntry3.getData());
            if (zIsRtl) {
                if (healthRect.getX() == healthRect2.getX1()) {
                    int i6 = this.lineColor;
                    if (healthRect.getData() == null || !(healthRect.getData() instanceof SleepUnitData)) {
                        endColor = i6;
                        startColor = endColor;
                    } else {
                        SleepUnitData sleepUnitData = (SleepUnitData) healthRect.getData();
                        SleepUnitData sleepUnitData2 = (SleepUnitData) healthRect2.getData();
                        GradientColor gradientColor2 = getGradientColor(sleepUnitData.getType(), iBarDataSet);
                        GradientColor gradientColor3 = getGradientColor(sleepUnitData2.getType(), iBarDataSet);
                        endColor = gradientColor2.getEndColor();
                        startColor = gradientColor3.getStartColor();
                    }
                    if (healthRect.getY() > healthRect2.getY()) {
                        if (zIsRtl) {
                            x1 = healthRect.getX() + f;
                            x = healthRect2.getX1() - f;
                        } else {
                            x1 = healthRect.getX1() - f;
                            x = healthRect2.getX() + f;
                        }
                        y1 = healthRect.getY() + 5.0f;
                        y = healthRect2.getY1() - 5.0f;
                    } else {
                        if (zIsRtl) {
                            x1 = healthRect.getX() + f;
                            x = healthRect2.getX1() - f;
                        } else {
                            x1 = healthRect.getX1() - f;
                            x = healthRect2.getX() + f;
                        }
                        y1 = healthRect.getY1() - 5.0f;
                        y = healthRect2.getY() + 5.0f;
                    }
                    float f7 = x1;
                    float f8 = y1;
                    float f9 = y;
                    this.mLinePaint.setShader(new LinearGradient(f7, f8, f7, f9, endColor, startColor, Shader.TileMode.MIRROR));
                    canvas.drawRect(Math.min(f7, x), f9 - ((f9 - f8) * this.mAnimator.getPhaseY()), Math.max(f7, x), f9, this.mLinePaint);
                }
            } else if (healthRect.getX1() == healthRect2.getX()) {
            }
            i2 += 4;
            healthRect = healthRect2;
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
        this.barData = barData;
        this.mBarBuffers = new BarBuffer[barData.getDataSetCount()];
        for (int i = 0; i < this.mBarBuffers.length; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) this.barData.getDataSetByIndex(i);
            this.mBarBuffers[i] = new SleepDailyChartBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), this.barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    public void setLineColor(int i) {
        this.lineColor = i;
    }

    public void setSleepDrawModelMap(Map<Integer, Integer> map) {
        this.sleepDrawModelMap = map;
    }
}
