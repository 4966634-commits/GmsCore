package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.oplus.aiunit.vision.f2b;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class HealthXAxisRenderer extends XAxisRenderer {
    private static final String TAG = "HealthXAxisRenderer";
    protected boolean avoidLastClipping;
    float[] axisLineStartEndPos;
    protected boolean forceGranularity;
    protected boolean formatXLabelFromLowX;
    protected float[] gridLinePos;
    protected float[] xAxisValues;

    public HealthXAxisRenderer(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        this.formatXLabelFromLowX = false;
        this.forceGranularity = false;
        this.avoidLastClipping = false;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxis(float f, float f2, boolean z) {
        if (this.mViewPortHandler.contentWidth() > 10.0f && !this.mViewPortHandler.isFullyZoomedOutX()) {
            MPPointD valuesByTouchPoint = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop());
            MPPointD valuesByTouchPoint2 = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentTop());
            float fMin = (float) Math.min(valuesByTouchPoint.x, valuesByTouchPoint2.x);
            float fMax = (float) Math.max(valuesByTouchPoint.x, valuesByTouchPoint2.x);
            if (fMin < this.mXAxis.getAxisMinimum()) {
                fMin = this.mXAxis.getAxisMinimum();
            }
            if (fMax > this.mXAxis.getAxisMaximum()) {
                fMax = this.mXAxis.getAxisMaximum();
            }
            MPPointD.recycleInstance(valuesByTouchPoint);
            MPPointD.recycleInstance(valuesByTouchPoint2);
            f = fMin;
            f2 = fMax;
        }
        computeAxisValues(f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxisValues(float f, float f2) {
        double d;
        float granularity;
        float f3 = f;
        int labelCount = this.mAxis.getLabelCount();
        double dAbs = Math.abs(f2 - f3);
        if (labelCount == 0 || dAbs <= AudioStats.AUDIO_AMPLITUDE_NONE || Double.isInfinite(dAbs)) {
            AxisBase axisBase = this.mAxis;
            axisBase.mEntries = new float[0];
            axisBase.mCenteredEntries = new float[0];
            axisBase.mEntryCount = 0;
            return;
        }
        int i = labelCount - 1;
        double dFloor = dAbs / i;
        if (dFloor % 1.0d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            dFloor = Math.round(dFloor);
        }
        if (this.mAxis.isGranularityEnabled()) {
            if (this.forceGranularity) {
                if (this.mAxis.getGranularity() != 0.0f) {
                    granularity = this.mAxis.getGranularity();
                    dFloor = granularity;
                }
            } else if (dFloor < this.mAxis.getGranularity()) {
                granularity = this.mAxis.getGranularity();
                dFloor = granularity;
            }
        }
        if (dFloor % 1.0d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            d = 0.0d;
            double dRoundToNextSignificant = Utils.roundToNextSignificant(Math.pow(10.0d, (int) Math.log10(dFloor)));
            if (((int) (dFloor / dRoundToNextSignificant)) > 5) {
                dFloor = Math.floor(dRoundToNextSignificant * 10.0d);
            }
        } else {
            d = 0.0d;
        }
        ?? IsCenterAxisLabelsEnabled = this.mAxis.isCenterAxisLabelsEnabled();
        if (this.mAxis.isForceLabelsEnabled()) {
            dFloor = ((float) dAbs) / i;
            AxisBase axisBase2 = this.mAxis;
            axisBase2.mEntryCount = labelCount;
            float[] fArr = axisBase2.mEntries;
            if (fArr.length < labelCount || fArr.length > labelCount * 3) {
                axisBase2.mEntries = new float[labelCount];
            }
            for (int i2 = 0; i2 < labelCount; i2++) {
                this.mAxis.mEntries[i2] = f3;
                f3 = (float) (f3 + dFloor);
            }
        } else {
            double dCeil = dFloor == d ? d : Math.ceil(f3 / dFloor) * dFloor;
            if (this.formatXLabelFromLowX) {
                int i3 = (int) f3;
                if (i3 != 0) {
                    i3++;
                }
                dCeil = i3;
            }
            if (f3 < this.mXAxis.getAxisMinimum()) {
                dCeil = f3;
            }
            if (this.mAxis.isCenterAxisLabelsEnabled()) {
                dCeil -= dFloor;
            }
            double dNextUp = dFloor == d ? d : Utils.nextUp(Math.floor(f2 / dFloor) * dFloor);
            if (this.formatXLabelFromLowX) {
                dNextUp = (int) f2;
            }
            if (f2 > this.mXAxis.getAxisMaximum()) {
                dNextUp = this.mXAxis.getAxisMaximum();
            }
            if (dFloor != d) {
                double d2 = dCeil;
                IsCenterAxisLabelsEnabled = IsCenterAxisLabelsEnabled;
                while (d2 <= dNextUp) {
                    d2 += dFloor;
                    IsCenterAxisLabelsEnabled++;
                }
            }
            labelCount = IsCenterAxisLabelsEnabled;
            AxisBase axisBase3 = this.mAxis;
            axisBase3.mEntryCount = labelCount;
            float[] fArr2 = axisBase3.mEntries;
            if (fArr2.length < labelCount || fArr2.length > labelCount * 3) {
                axisBase3.mEntries = new float[labelCount];
            }
            for (int i4 = 0; i4 < labelCount; i4++) {
                if (dCeil == d) {
                    dCeil = d;
                }
                this.mAxis.mEntries[i4] = (float) dCeil;
                dCeil += dFloor;
            }
        }
        if (dFloor < 1.0d) {
            this.mAxis.mDecimals = (int) Math.ceil(-Math.log10(dFloor));
        } else {
            this.mAxis.mDecimals = 0;
        }
        if (this.mAxis.isCenterAxisLabelsEnabled()) {
            AxisBase axisBase4 = this.mAxis;
            if (axisBase4.mCenteredEntries.length < labelCount) {
                axisBase4.mCenteredEntries = new float[labelCount];
            }
            float f4 = ((float) dFloor) / 2.0f;
            for (int i5 = 0; i5 < labelCount; i5++) {
                AxisBase axisBase5 = this.mAxis;
                axisBase5.mCenteredEntries[i5] = axisBase5.mEntries[i5] + f4;
            }
        }
        f2b.c(TAG, "mXAxis entries length:" + this.mAxis.mEntries.length + ",axis min:" + this.mAxis.mAxisMinimum + ",max:" + this.mAxis.mAxisMaximum);
        computeSize();
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer
    public void drawLabels(Canvas canvas, float f, MPPointF mPPointF) {
        HealthXAxisRenderer healthXAxisRenderer;
        Canvas canvas2;
        float f2;
        MPPointF mPPointF2;
        float fCalcTextWidth;
        float labelRotationAngle = this.mXAxis.getLabelRotationAngle();
        boolean zIsCenterAxisLabelsEnabled = this.mXAxis.isCenterAxisLabelsEnabled();
        int i = this.mXAxis.mEntryCount * 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2 += 2) {
            if (zIsCenterAxisLabelsEnabled) {
                fArr[i2] = this.mXAxis.mCenteredEntries[i2 / 2];
            } else {
                fArr[i2] = this.mXAxis.mEntries[i2 / 2];
            }
        }
        this.mTrans.pointValuesToPixel(fArr);
        int i3 = 0;
        while (i3 < i) {
            float chartWidth = fArr[i3];
            if (this.mViewPortHandler.isInBoundsX(chartWidth)) {
                ValueFormatter valueFormatter = this.mXAxis.getValueFormatter();
                XAxis xAxis = this.mXAxis;
                int i4 = i3 / 2;
                String axisLabel = valueFormatter.getAxisLabel(xAxis.mEntries[i4], xAxis);
                if (this.mXAxis.isAvoidFirstLastClippingEnabled()) {
                    int i5 = this.mXAxis.mEntryCount;
                    if (i4 == i5 - 1 && i5 > 1) {
                        float fCalcTextWidth2 = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        if (this.avoidLastClipping || (fCalcTextWidth2 > this.mViewPortHandler.offsetRight() * 2.0f && chartWidth + fCalcTextWidth2 > this.mViewPortHandler.getChartWidth())) {
                            chartWidth -= fCalcTextWidth2 / 2.0f;
                        }
                    } else if (i3 == 0) {
                        fCalcTextWidth = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel) / 2.0f;
                        chartWidth += fCalcTextWidth;
                    }
                    canvas2 = canvas;
                    f2 = f;
                    mPPointF2 = mPPointF;
                    float f3 = chartWidth;
                    healthXAxisRenderer = this;
                    healthXAxisRenderer.drawLabel(canvas2, axisLabel, f3, f2, mPPointF2, labelRotationAngle);
                } else {
                    int i6 = this.mXAxis.mEntryCount;
                    if (i4 == i6 - 1 && i6 > 1) {
                        float fCalcTextWidth3 = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        if (((1.0f - mPPointF.x) * fCalcTextWidth3) + chartWidth > this.mViewPortHandler.getChartWidth()) {
                            chartWidth -= (((1.0f - mPPointF.x) * fCalcTextWidth3) + chartWidth) - this.mViewPortHandler.getChartWidth();
                        }
                    } else if (i3 == 0) {
                        float fCalcTextWidth4 = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        float f4 = mPPointF.x;
                        if (chartWidth - (fCalcTextWidth4 * f4) < 0.0f) {
                            fCalcTextWidth = (fCalcTextWidth4 * f4) - chartWidth;
                            chartWidth += fCalcTextWidth;
                        }
                    }
                    canvas2 = canvas;
                    f2 = f;
                    mPPointF2 = mPPointF;
                    float f32 = chartWidth;
                    healthXAxisRenderer = this;
                    healthXAxisRenderer.drawLabel(canvas2, axisLabel, f32, f2, mPPointF2, labelRotationAngle);
                }
            } else {
                healthXAxisRenderer = this;
                canvas2 = canvas;
                f2 = f;
                mPPointF2 = mPPointF;
            }
            i3 += 2;
            this = healthXAxisRenderer;
            canvas = canvas2;
            f = f2;
            mPPointF = mPPointF2;
        }
    }

    public void enableFormatXLabelFromLowX() {
        this.formatXLabelFromLowX = true;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderAxisLine(Canvas canvas) {
        float[] fArr = this.axisLineStartEndPos;
        if (fArr == null || fArr.length != 2) {
            super.renderAxisLine(canvas);
            return;
        }
        if (this.mXAxis.isDrawAxisLineEnabled() && this.mXAxis.isEnabled()) {
            this.mAxisLinePaint.setColor(this.mXAxis.getAxisLineColor());
            this.mAxisLinePaint.setStrokeWidth(this.mXAxis.getAxisLineWidth());
            this.mAxisLinePaint.setPathEffect(this.mXAxis.getAxisLineDashPathEffect());
            canvas.drawLine(this.axisLineStartEndPos[0], this.mViewPortHandler.contentBottom(), this.axisLineStartEndPos[1], this.mViewPortHandler.contentBottom(), this.mAxisLinePaint);
        }
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderGridLines(Canvas canvas) {
        if (!this.mXAxis.isDrawGridLinesEnabled() || !this.mXAxis.isEnabled()) {
            return;
        }
        if (this.gridLinePos == null) {
            super.renderGridLines(canvas);
            return;
        }
        Path path = this.mRenderGridLinesPath;
        path.reset();
        setupGridPaint();
        int i = 0;
        while (true) {
            float[] fArr = this.gridLinePos;
            if (i >= fArr.length) {
                return;
            }
            float f = fArr[i];
            drawGridLine(canvas, f, f, path);
            i += 2;
        }
    }

    public void setAvoidLastClipping(boolean z) {
        this.avoidLastClipping = z;
    }

    public void setAxisLineStartEndPos(float[] fArr) {
        this.axisLineStartEndPos = fArr;
    }

    public void setForceGranularity(boolean z) {
        this.forceGranularity = z;
    }

    public void setGridLinePos(float[] fArr) {
        this.gridLinePos = Arrays.copyOf(fArr, fArr.length * 2);
        for (int i = 0; i < fArr.length; i++) {
            this.gridLinePos[i * 2] = fArr[i];
        }
    }

    public void setXAxisValues(float[] fArr) {
        this.xAxisValues = fArr;
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer
    public void setupGridPaint() {
        this.mGridPaint.setColor(this.mXAxis.getGridColor());
        this.mGridPaint.setStrokeWidth(Math.max(Math.round(this.mXAxis.getGridLineWidth()), 1));
        this.mGridPaint.setPathEffect(this.mXAxis.getGridDashPathEffect());
    }
}
