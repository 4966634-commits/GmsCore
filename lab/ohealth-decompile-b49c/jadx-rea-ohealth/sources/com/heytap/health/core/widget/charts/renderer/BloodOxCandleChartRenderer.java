package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.time.LocalDateTime;

/* loaded from: classes10.dex */
public class BloodOxCandleChartRenderer extends BaseCandleStickChartRenderer {
    private boolean forceCandleHeightBiggerThanWidth;
    private int highestVisibleEntryIndex;
    private int lowestVisibleEntryIndex;
    private float lowestVisibleYValue;
    private float[] mBodyBuffers;
    protected GradientColor normalGradientColor;
    private OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener;
    private OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener;
    protected float radius;
    protected GradientColor urgentGradientColor;
    protected float urgentNumber;
    protected int warnColor;
    protected GradientColor warnGradientColor;
    protected float warnNumber;
    private WaveAnimatorHelper waveAnimatorHelper;

    public BloodOxCandleChartRenderer(CandleDataProvider candleDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(candleDataProvider, chartAnimator, viewPortHandler);
        this.mBodyBuffers = new float[4];
        this.highestVisibleEntryIndex = -1;
        this.lowestVisibleEntryIndex = -1;
        this.lowestVisibleYValue = -2.0f;
        this.warnNumber = 95.0f;
        this.urgentNumber = 70.0f;
        this.warnColor = -16711936;
        this.forceCandleHeightBiggerThanWidth = true;
        this.radius = Utils.convertDpToPixel(33.3f);
    }

    private void drawCanvas(Canvas canvas, Path path, GradientColor gradientColor, float[] fArr) {
        if (fArr == null || fArr.length != 4) {
            return;
        }
        RtlTransformer.mirrorRectBufferX(this.mChart, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentRight(), fArr);
        canvas.save();
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        canvas.clipRect(fArr[0], fArr[1], fArr[2], fArr[3]);
        setPaintColor(this.mRenderPaint, gradientColor, fArr);
        canvas.drawPath(path, this.mRenderPaint);
        canvas.restore();
    }

    private float getBarPhaseY(int i) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        return waveAnimatorHelper != null ? waveAnimatorHelper.getBarPhaseY(this.mAnimator, i) : this.mAnimator.getPhaseY();
    }

    private void setPaintColor(ICandleDataSet iCandleDataSet, GradientColor gradientColor, int i, float f, float f2, float f3, float f4) {
        if (iCandleDataSet.getIncreasingColor() == 1122867) {
            setPaintColor(gradientColor, iCandleDataSet.getColor(i), f, f2, f3, f4);
        } else {
            setPaintColor(gradientColor, iCandleDataSet.getIncreasingColor(), f, f2, f3, f4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer
    public void drawDataSet(Canvas canvas, ICandleDataSet iCandleDataSet) {
        char c;
        int i;
        ICandleDataSet iCandleDataSet2 = iCandleDataSet;
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        Transformer transformer = this.mChart.getTransformer(iCandleDataSet2.getAxisDependency());
        this.mAnimator.getPhaseY();
        float barSpace = iCandleDataSet2.getBarSpace();
        this.mXBounds.set(this.mChart, iCandleDataSet2);
        float yChartMin = this.mChart.getYChartMin();
        Path path = new Path();
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            ChartAnimator chartAnimator2 = this.mAnimator;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            waveAnimatorHelper.setBarPhases(iCandleDataSet2, chartAnimator2, xBounds.min, xBounds.max);
        }
        int i2 = this.mXBounds.min;
        float f = 100.0f;
        int i3 = 0;
        int i4 = 0;
        float f2 = 0.0f;
        while (true) {
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            if (i2 > xBounds2.range + xBounds2.min) {
                break;
            }
            CandleEntry candleEntry = (CandleEntry) iCandleDataSet2.getEntryForIndex(i2);
            if (candleEntry != null) {
                float x = candleEntry.getX();
                float high = candleEntry.getHigh();
                float low = candleEntry.getLow();
                if (x >= this.mChart.getLowestVisibleX() && x <= this.mChart.getHighestVisibleX()) {
                    if (high >= f2) {
                        i3 = i2;
                        f2 = high;
                    }
                    if (low <= f && low > 0.0f) {
                        f = low;
                        i4 = i2;
                    }
                }
                float[] fArr = this.mBodyBuffers;
                float f3 = (1.0f - barSpace) / 2.0f;
                fArr[0] = x - f3;
                fArr[1] = high;
                fArr[2] = x + f3;
                fArr[3] = low;
                transformer.pointValuesToPixel(fArr);
                RtlTransformer.normalizeRectBuffer(this.mBodyBuffers);
                float[] fArr2 = this.mBodyBuffers;
                float f4 = fArr2[1];
                float f5 = fArr2[3];
                if (f4 == f5 && high > 0.0f) {
                    fArr2[1] = f4 + 1.0f;
                }
                float f6 = fArr2[2] - fArr2[0];
                float f7 = fArr2[1];
                float f8 = f5 - f7;
                if (f8 < f6) {
                    float f9 = (f6 - f8) / 2.0f;
                    fArr2[1] = f7 - f9;
                    fArr2[3] = f5 + f9;
                }
                float barPhaseY = getBarPhaseY(i2);
                float[] fArr3 = this.mBodyBuffers;
                RectF animatedMidRectFByPhaseY = AnimatorUtil.getAnimatedMidRectFByPhaseY(barPhaseY, fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
                float f10 = this.radius;
                path.addRoundRect(animatedMidRectFByPhaseY, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, Path.Direction.CW);
            }
            i2++;
            iCandleDataSet2 = iCandleDataSet;
        }
        float fContentRight = this.mViewPortHandler.contentRight();
        float[] fArr4 = {0.0f, this.warnNumber, 0.0f, this.urgentNumber};
        if (this.needChangeMonthBar) {
            CandleDataProvider candleDataProvider = this.mChart;
            if (candleDataProvider instanceof HeartRateBarChart) {
                LocalDateTime lowestVisibleDate = ((HeartRateBarChart) candleDataProvider).getLowestVisibleDate();
                if (lowestVisibleDate.getDayOfMonth() == 1) {
                    int iLengthOfMonth = lowestVisibleDate.toLocalDate().lengthOfMonth();
                    if (31 - iLengthOfMonth > 0) {
                        fContentRight = this.mViewPortHandler.contentLeft() + ((iLengthOfMonth * (this.mViewPortHandler.contentRight() - this.mViewPortHandler.contentLeft())) / 31.0f);
                    }
                }
            }
        }
        transformer.pointValuesToPixel(fArr4);
        fArr4[2] = fContentRight;
        GradientColor gradientColor = this.normalGradientColor;
        if (gradientColor != null) {
            c = 1;
            drawCanvas(canvas, path, gradientColor, new float[]{this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), fArr4[2], fArr4[1]});
        } else {
            c = 1;
        }
        GradientColor gradientColor2 = this.warnGradientColor;
        if (gradientColor2 != null) {
            float fContentLeft = this.mViewPortHandler.contentLeft();
            float f11 = fArr4[c];
            float f12 = fArr4[2];
            float f13 = fArr4[3];
            float[] fArr5 = new float[4];
            fArr5[0] = fContentLeft;
            fArr5[c] = f11;
            fArr5[2] = f12;
            fArr5[3] = f13;
            drawCanvas(canvas, path, gradientColor2, fArr5);
        }
        GradientColor gradientColor3 = this.urgentGradientColor;
        if (gradientColor3 != null && yChartMin < this.urgentNumber) {
            drawCanvas(canvas, path, gradientColor3, new float[]{this.mViewPortHandler.contentLeft(), fArr4[3], fArr4[2], this.mViewPortHandler.contentBottom()});
        }
        if (this.needChangeMonthBar && fContentRight < this.mViewPortHandler.contentRight()) {
            int i5 = this.notWholeMonthBarColor;
            drawCanvas(canvas, path, new GradientColor(i5, i5), new float[]{fArr4[2], this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom()});
        }
        OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener = this.onHighestVisibleIndexChangeListener;
        if (onHighestVisibleIndexChangeListener != null && i3 != (i = this.highestVisibleEntryIndex)) {
            onHighestVisibleIndexChangeListener.onHighestVisibleChange(i);
        }
        OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener = this.onLowestVisibleIndexChangeListener;
        if (onLowestVisibleIndexChangeListener != null && i4 != this.lowestVisibleEntryIndex) {
            onLowestVisibleIndexChangeListener.onLowestVisibleChange(f);
        }
        this.lowestVisibleYValue = f;
        this.lowestVisibleEntryIndex = i4;
        this.highestVisibleEntryIndex = i3;
    }

    public float getBarWidth() {
        float[] fArr = this.mBodyBuffers;
        return fArr[2] - fArr[0];
    }

    public int getHighestVisibleEntryIndex() {
        return this.highestVisibleEntryIndex;
    }

    public float getLowestVisibleYValue() {
        return this.lowestVisibleYValue;
    }

    public void setForceCandleHeightBiggerThanWidth(boolean z) {
        this.forceCandleHeightBiggerThanWidth = z;
    }

    public void setNormalGradientColor(GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }

    public void setOnHighestVisibleIndexChangeListener(OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener) {
        this.onHighestVisibleIndexChangeListener = onHighestVisibleIndexChangeListener;
    }

    public void setOnLowestVisibleIndexChangeListener(OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener) {
        this.onLowestVisibleIndexChangeListener = onLowestVisibleIndexChangeListener;
    }

    public void setRadius(float f) {
        this.radius = f;
    }

    public void setUrgentGradientColor(GradientColor gradientColor) {
        this.urgentGradientColor = gradientColor;
    }

    public void setUrgentNumber(float f) {
        this.urgentNumber = f;
    }

    public void setWarnColor(int i) {
        this.warnColor = i;
    }

    public void setWarnGradientColor(GradientColor gradientColor) {
        this.warnGradientColor = gradientColor;
    }

    public void setWarnNumber(float f) {
        this.warnNumber = f;
    }

    private void setPaintColor(Paint paint, GradientColor gradientColor, float[] fArr) {
        if (gradientColor == null || fArr == null || fArr.length != 4) {
            return;
        }
        float f = fArr[0];
        paint.setShader(new LinearGradient(f, fArr[1], fArr[2], f, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
    }

    private void setPaintColor(GradientColor gradientColor, int i, float f, float f2, float f3, float f4) {
        if (gradientColor != null) {
            this.mRenderPaint.setShader(new LinearGradient(f, f2, f3, f4, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
        } else {
            this.mRenderPaint.setColor(i);
        }
    }
}
