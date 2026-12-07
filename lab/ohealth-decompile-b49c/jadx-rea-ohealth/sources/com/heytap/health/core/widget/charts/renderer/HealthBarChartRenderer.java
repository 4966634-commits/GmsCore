package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.animator.WaveAnimatorHelper;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.SingleBarColorChangeBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexValueChangeListener;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public class HealthBarChartRenderer extends BaseBarChartRenderer {
    private static final String TAG = "HealthBarChartRenderer";
    private float defaultBatHeightScale;
    private float highestVisibleYValue;
    private boolean lastBarNotDraw;
    protected boolean lastBarNotEnabled;
    protected int lastBarNotEnabledColor;
    private OnHighestVisibleIndexValueChangeListener listener;
    private LocalDate lowestLocalDate;
    private float maxY;
    private float minY;
    private boolean needChangeMonthBar;
    private int notWholeMonthBarColor;
    private SingleBarColorChangeBean singleBarColorChangeBean;
    private WaveAnimatorHelper waveAnimatorHelper;

    public HealthBarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.highestVisibleYValue = -1.0f;
        this.notWholeMonthBarColor = -7829368;
        this.defaultBatHeightScale = 0.0f;
        this.minY = 0.0f;
        this.maxY = 0.0f;
        this.lowestLocalDate = null;
        this.lastBarNotDraw = false;
        this.needChangeMonthBar = false;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.github.mikephil.charting.data.Entry] */
    private int findVisibleXMin(IBarDataSet iBarDataSet) {
        int i = this.mXBounds.min;
        int entryCount = iBarDataSet.getEntryCount();
        for (int i2 = i; i2 <= this.mXBounds.max && i2 < entryCount; i2++) {
            if (iBarDataSet.getEntryForIndex(i2).getX() >= this.mChart.getLowestVisibleX()) {
                return i2;
            }
        }
        return i;
    }

    private float getBarPhaseY(int i) {
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        return waveAnimatorHelper != null ? waveAnimatorHelper.getBarPhaseY(this.mAnimator, i) : this.mAnimator.getPhaseY();
    }

    private int getValidIndex(IBarDataSet iBarDataSet, int i) {
        return Math.min(iBarDataSet.getEntryCount() - 1, Math.max(0, i));
    }

    private boolean judgeHalfWidthBiggerThanHeight(float f, float f2, float f3, float f4) {
        return f2 != f4 && Math.abs(f3 - f) > Math.abs(f4 - f2) * 2.0f;
    }

    private boolean setCustomBarPaintColor(BarEntry barEntry, BarBuffer barBuffer, int i) {
        SingleBarColorChangeBean singleBarColorChangeBean = this.singleBarColorChangeBean;
        if (singleBarColorChangeBean == null || !singleBarColorChangeBean.isEnable()) {
            return false;
        }
        if (this.singleBarColorChangeBean.getColor() != 0) {
            this.mRenderPaint.setColor(barEntry.getY() >= this.singleBarColorChangeBean.getTargetY() ? this.singleBarColorChangeBean.getStandardsColor() : this.singleBarColorChangeBean.getColor());
        } else if (this.singleBarColorChangeBean.getGradientColor() != null) {
            Paint paint = this.mRenderPaint;
            float[] fArr = barBuffer.buffer;
            float f = fArr[i];
            paint.setShader(new LinearGradient(f, fArr[i + 3], f, fArr[i + 1], (barEntry.getY() >= this.singleBarColorChangeBean.getTargetY() ? this.singleBarColorChangeBean.getStandardsGradientColor() : this.singleBarColorChangeBean.getGradientColor()).getStartColor(), (barEntry.getY() >= this.singleBarColorChangeBean.getTargetY() ? this.singleBarColorChangeBean.getStandardsGradientColor() : this.singleBarColorChangeBean.getGradientColor()).getEndColor(), Shader.TileMode.MIRROR));
        } else {
            this.mRenderPaint.setShader(null);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ab A[SYNTHETIC] */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawBar(Canvas canvas, IBarDataSet iBarDataSet, BarBuffer barBuffer) {
        char c;
        char c2;
        int i;
        float f;
        float[] fArr;
        float f2;
        int i2;
        IBarDataSet iBarDataSet2 = iBarDataSet;
        int i3 = 2;
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            this.waveAnimatorHelper = ((CustomChartAnimator) chartAnimator).getWaveAnimatorHelper();
        }
        this.mXBounds.min = findVisibleXMin(iBarDataSet2);
        int validIndex = getValidIndex(iBarDataSet2, this.mXBounds.min);
        int validIndex2 = getValidIndex(iBarDataSet2, this.mXBounds.max);
        float f3 = 0.0f;
        boolean z = iBarDataSet2.getBarBorderWidth() > 0.0f;
        Transformer transformer = this.mChart.getTransformer(iBarDataSet2.getAxisDependency());
        float f4 = this.maxY * this.defaultBatHeightScale;
        float[] fArr2 = {0.0f, f4};
        transformer.pointValuesToPixel(fArr2);
        this.lowestLocalDate = null;
        float validIndex3 = getValidIndex(iBarDataSet2, Math.round(AnimatorUtil.getAnimatedBottom(this.mAnimator.getPhaseX(), validIndex, validIndex2)));
        WaveAnimatorHelper waveAnimatorHelper = this.waveAnimatorHelper;
        if (waveAnimatorHelper != null) {
            ChartAnimator chartAnimator2 = this.mAnimator;
            c = 0;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            c2 = 1;
            waveAnimatorHelper.setBarPhases(iBarDataSet2, chartAnimator2, xBounds.min, xBounds.max);
        } else {
            c = 0;
            c2 = 1;
        }
        float f5 = -1.0f;
        if (iBarDataSet2.getEntryCount() > 0) {
            boolean zIsRtl = RtlTransformer.isRtl(this.mChart);
            int i4 = validIndex * 4;
            while (i4 <= 4.0f * validIndex3) {
                ViewPortHandler viewPortHandler = this.mViewPortHandler;
                float[] fArr3 = barBuffer.buffer;
                if (!zIsRtl ? !viewPortHandler.isInBoundsLeft(fArr3[i4 + 2]) : !viewPortHandler.isInBoundsRight(fArr3[i4])) {
                    ViewPortHandler viewPortHandler2 = this.mViewPortHandler;
                    float[] fArr4 = barBuffer.buffer;
                    if (zIsRtl) {
                        if (!viewPortHandler2.isInBoundsLeft(fArr4[i4 + 2])) {
                            break;
                        }
                        float[] fArr5 = barBuffer.buffer;
                        float f6 = fArr5[i4];
                        int i5 = i4 + 1;
                        float f7 = fArr5[i5];
                        f = f3;
                        fArr = new float[i3];
                        fArr[c] = f6;
                        fArr[c2] = f7;
                        transformer.pixelsToValue(fArr);
                        f2 = fArr[c2];
                        if (f2 > f5) {
                            f5 = f2;
                        }
                        i2 = i4 / 4;
                        if (this.lastBarNotDraw) {
                            i = i3;
                        } else {
                            int highestVisibleX = (int) this.mChart.getHighestVisibleX();
                            i = i3;
                            if (((BarEntry) iBarDataSet2.getEntryForIndex(i2)).getX() == highestVisibleX && highestVisibleX % 24 == 0) {
                                f2b.b("skip draw last bar for 24:" + highestVisibleX);
                            }
                        }
                        if (!drawLastBarNotEnabled(iBarDataSet2, i2)) {
                            setBarPaintColor(iBarDataSet2, barBuffer, i4);
                        }
                        if (fArr[c2] <= this.minY || f4 <= f) {
                            if (this.barStyle != BaseBarChartRenderer.BarStyle.ROUND) {
                                drawRoundBar(canvas, iBarDataSet, barBuffer, i4, getBarPhaseY(i2));
                            } else {
                                float phaseY = this.mAnimator.getPhaseY();
                                float[] fArr6 = barBuffer.buffer;
                                canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY, fArr6[i4], fArr6[i5], fArr6[i4 + 2], fArr6[i4 + 3]), this.mRenderPaint);
                            }
                            if (!z) {
                                float phaseY2 = this.mAnimator.getPhaseY();
                                float[] fArr7 = barBuffer.buffer;
                                canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY2, fArr7[i4], fArr7[i5], fArr7[i4 + 2], fArr7[i4 + 3]), this.mBarBorderPaint);
                            }
                        } else {
                            float phaseY3 = this.mAnimator.getPhaseY();
                            float[] fArr8 = barBuffer.buffer;
                            canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(phaseY3, fArr8[i4], fArr2[c2], fArr8[i4 + 2], fArr8[i4 + 3]), this.mRenderPaint);
                        }
                    } else {
                        if (!viewPortHandler2.isInBoundsRight(fArr4[i4])) {
                            break;
                        }
                        float[] fArr52 = barBuffer.buffer;
                        float f62 = fArr52[i4];
                        int i52 = i4 + 1;
                        float f72 = fArr52[i52];
                        f = f3;
                        fArr = new float[i3];
                        fArr[c] = f62;
                        fArr[c2] = f72;
                        transformer.pixelsToValue(fArr);
                        f2 = fArr[c2];
                        if (f2 > f5) {
                        }
                        i2 = i4 / 4;
                        if (this.lastBarNotDraw) {
                        }
                        if (!drawLastBarNotEnabled(iBarDataSet2, i2)) {
                        }
                        if (fArr[c2] <= this.minY) {
                            if (this.barStyle != BaseBarChartRenderer.BarStyle.ROUND) {
                            }
                            if (!z) {
                            }
                        }
                    }
                } else {
                    i = i3;
                    f = f3;
                }
                i4 += 4;
                iBarDataSet2 = iBarDataSet;
                f3 = f;
                i3 = i;
            }
        }
        OnHighestVisibleIndexValueChangeListener onHighestVisibleIndexValueChangeListener = this.listener;
        if (onHighestVisibleIndexValueChangeListener != null && this.highestVisibleYValue != f5) {
            onHighestVisibleIndexValueChangeListener.onHighestVisibleIndexValueChange(-1, f5);
        }
        this.highestVisibleYValue = f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean drawLastBarNotEnabled(IBarDataSet iBarDataSet, int i) {
        if (!this.lastBarNotEnabled) {
            return false;
        }
        if (!(this.mChart instanceof HealthBarChart)) {
            return false;
        }
        int iRound = Math.round(r0.getLowestVisibleX() + ((HealthBarChart) this.mChart).getBarWidth());
        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i);
        Object data = barEntry.getData();
        if (barEntry.getX() == iRound) {
            if (!(data instanceof TimeStampedData)) {
                return false;
            }
            this.lowestLocalDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
            return false;
        }
        LocalDate localDate = this.lowestLocalDate;
        if (localDate == null || localDate.getDayOfMonth() != 1 || !(data instanceof TimeStampedData) || LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() == this.lowestLocalDate.getMonthValue()) {
            return false;
        }
        this.mRenderPaint.setColor(this.lastBarNotEnabledColor);
        this.mRenderPaint.setShader(null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
        if (this.forceRadiusHalfBarWidth) {
            float[] fArr = barBuffer.buffer;
            int i2 = i + 2;
            int i3 = i + 3;
            if (judgeHalfWidthBiggerThanHeight(fArr[i], fArr[i + 1], fArr[i2], fArr[i3])) {
                float[] fArr2 = barBuffer.buffer;
                float fAbs2 = Math.abs(fArr2[i2] - fArr2[i]) / 2.0f;
                Path path = this.roundPath;
                float[] fArr3 = barBuffer.buffer;
                path.addCircle((fArr3[i2] + fArr3[i]) / 2.0f, fArr3[i3], fAbs2, Path.Direction.CW);
            } else {
                if (this.forceRadiusHalfBarWidth) {
                    if (this.showBarRoundTop) {
                        float[] fArr4 = barBuffer.buffer;
                        fAbs = Math.abs(fArr4[i + 2] - fArr4[i]) / 2.0f;
                    } else {
                        fAbs = 0.0f;
                    }
                    f2 = this.showBarRoundBottom ? fAbs : 0.0f;
                }
                Path path2 = this.roundPath;
                float[] fArr5 = barBuffer.buffer;
                path2.addRoundRect(AnimatorUtil.getAnimatedRectFByPhaseY(f, fArr5[i], fArr5[i + 1], fArr5[i + 2], fArr5[i + 3]), new float[]{fAbs, fAbs, fAbs, fAbs, f2, f2, f2, f2}, Path.Direction.CW);
            }
        }
        if (this.needChangeMonthBar) {
            setRoundBarColor(iBarDataSet, i);
        }
        canvas.drawPath(this.roundPath, this.mRenderPaint);
    }

    public void enableLastBarNotDraw() {
        this.lastBarNotDraw = true;
    }

    public boolean isNeedChangeMonthBar() {
        return this.needChangeMonthBar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void setBarPaintColor(IBarDataSet iBarDataSet, BarBuffer barBuffer, int i) {
        boolean z = iBarDataSet.getColors().size() == 1;
        if (z) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        } else {
            this.mRenderPaint.setColor(iBarDataSet.getColor(i / 4));
        }
        int i2 = i / 4;
        if (i2 < iBarDataSet.getEntryCount()) {
            BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForIndex(i2);
            if (barEntry instanceof HealthSingleBarEntry) {
                HealthSingleBarEntry healthSingleBarEntry = (HealthSingleBarEntry) barEntry;
                if (healthSingleBarEntry.getColor() != 0) {
                    this.mRenderPaint.setColor(healthSingleBarEntry.getColor());
                } else if (z) {
                    this.mRenderPaint.setColor(iBarDataSet.getColor());
                } else {
                    this.mRenderPaint.setColor(iBarDataSet.getColor(i2));
                }
                if (setCustomBarPaintColor(barEntry, barBuffer, i)) {
                    return;
                }
                if (healthSingleBarEntry.getGradientColor() == null) {
                    this.mRenderPaint.setShader(null);
                    return;
                }
                Paint paint = this.mRenderPaint;
                float[] fArr = barBuffer.buffer;
                float f = fArr[i];
                paint.setShader(new LinearGradient(f, fArr[i + 3], f, fArr[i + 1], healthSingleBarEntry.getGradientColor().getStartColor(), healthSingleBarEntry.getGradientColor().getEndColor(), Shader.TileMode.MIRROR));
            }
        }
    }

    public void setDefaultBatHeightScale(float f, float f2) {
        this.defaultBatHeightScale = f;
        this.minY = f2;
    }

    public void setLstBarNotEnabled(boolean z, int i) {
        this.lastBarNotEnabled = z;
        this.lastBarNotEnabledColor = i;
    }

    public void setMaxY(float f) {
        this.maxY = f;
    }

    public void setNeedChangeMonthBar(boolean z) {
        this.needChangeMonthBar = z;
    }

    public void setNotWholeMonthBarColor(int i) {
        this.notWholeMonthBarColor = i;
    }

    public void setOnHighestVisibleIndexValueChangeListener(OnHighestVisibleIndexValueChangeListener onHighestVisibleIndexValueChangeListener) {
        this.listener = onHighestVisibleIndexValueChangeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRoundBarColor(IBarDataSet iBarDataSet, int i) {
        BarDataProvider barDataProvider = this.mChart;
        if (barDataProvider instanceof HealthTimeXBarChart) {
            LocalDateTime lowestVisiableDate = ((HealthTimeXBarChart) barDataProvider).getLowestVisiableDate();
            int i2 = i / 4;
            if (((BarEntry) iBarDataSet.getEntryForIndex(i2)).getData() instanceof TimeStampedData) {
                LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) ((BarEntry) iBarDataSet.getEntryForIndex(i2)).getData()).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
                if (lowestVisiableDate.getDayOfMonth() != 1 || localDate.getMonthValue() == lowestVisiableDate.getMonthValue()) {
                    return;
                }
                this.mRenderPaint.setColor(this.notWholeMonthBarColor);
            }
        }
    }

    public void setSingleBarColorChangeBean(SingleBarColorChangeBean singleBarColorChangeBean) {
        this.singleBarColorChangeBean = singleBarColorChangeBean;
    }
}
