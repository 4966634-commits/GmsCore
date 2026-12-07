package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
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

/* loaded from: classes10.dex */
public class SleepDailyXAxisRenderer extends XAxisRenderer {
    private boolean forceGranularity;

    public SleepDailyXAxisRenderer(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        this.forceGranularity = true;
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
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxisValues(float f, float f2) {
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
        double dRoundToNextSignificant = Utils.roundToNextSignificant(dAbs / labelCount);
        if (this.mAxis.isGranularityEnabled() && dRoundToNextSignificant < this.mAxis.getGranularity()) {
            dRoundToNextSignificant = this.mAxis.getGranularity();
        }
        if (this.forceGranularity) {
            dRoundToNextSignificant = this.mAxis.getGranularity();
        }
        double dRoundToNextSignificant2 = Utils.roundToNextSignificant(Math.pow(10.0d, (int) Math.log10(dRoundToNextSignificant)));
        if (((int) (dRoundToNextSignificant / dRoundToNextSignificant2)) > 5) {
            dRoundToNextSignificant = Math.floor(dRoundToNextSignificant2 * 10.0d);
        }
        ?? IsCenterAxisLabelsEnabled = this.mAxis.isCenterAxisLabelsEnabled();
        if (this.mAxis.isForceLabelsEnabled()) {
            dRoundToNextSignificant = ((float) dAbs) / (labelCount - 1);
            AxisBase axisBase2 = this.mAxis;
            axisBase2.mEntryCount = labelCount;
            if (axisBase2.mEntries.length < labelCount) {
                axisBase2.mEntries = new float[labelCount];
            }
            for (int i = 0; i < labelCount; i++) {
                this.mAxis.mEntries[i] = f3;
                f3 = (float) (f3 + dRoundToNextSignificant);
            }
        } else {
            double dCeil = dRoundToNextSignificant == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Math.ceil(f3 / dRoundToNextSignificant) * dRoundToNextSignificant;
            if (this.mAxis.isCenterAxisLabelsEnabled()) {
                dCeil -= dRoundToNextSignificant;
            }
            double dNextUp = dRoundToNextSignificant == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Utils.nextUp(Math.floor(f2 / dRoundToNextSignificant) * dRoundToNextSignificant);
            if (dRoundToNextSignificant != AudioStats.AUDIO_AMPLITUDE_NONE) {
                double d = dCeil;
                IsCenterAxisLabelsEnabled = IsCenterAxisLabelsEnabled;
                while (d <= dNextUp) {
                    d += dRoundToNextSignificant;
                    IsCenterAxisLabelsEnabled++;
                }
            }
            labelCount = IsCenterAxisLabelsEnabled;
            AxisBase axisBase3 = this.mAxis;
            axisBase3.mEntryCount = labelCount;
            if (axisBase3.mEntries.length < labelCount) {
                axisBase3.mEntries = new float[labelCount];
            }
            for (int i2 = 0; i2 < labelCount; i2++) {
                if (dCeil == AudioStats.AUDIO_AMPLITUDE_NONE) {
                    dCeil = 0.0d;
                }
                this.mAxis.mEntries[i2] = (float) dCeil;
                dCeil += dRoundToNextSignificant;
            }
        }
        if (dRoundToNextSignificant < 1.0d) {
            this.mAxis.mDecimals = (int) Math.ceil(-Math.log10(dRoundToNextSignificant));
        } else {
            this.mAxis.mDecimals = 0;
        }
        if (this.mAxis.isCenterAxisLabelsEnabled()) {
            AxisBase axisBase4 = this.mAxis;
            if (axisBase4.mCenteredEntries.length < labelCount) {
                axisBase4.mCenteredEntries = new float[labelCount];
            }
            float f4 = ((float) dRoundToNextSignificant) / 2.0f;
            for (int i3 = 0; i3 < labelCount; i3++) {
                AxisBase axisBase5 = this.mAxis;
                axisBase5.mCenteredEntries[i3] = axisBase5.mEntries[i3] + f4;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer
    public void drawLabels(Canvas canvas, float f, MPPointF mPPointF) {
        Canvas canvas2;
        float f2;
        MPPointF mPPointF2;
        SleepDailyXAxisRenderer sleepDailyXAxisRenderer;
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
            if (this.mXAxis.isForceLabelsEnabled() || this.mViewPortHandler.isInBoundsX(chartWidth)) {
                ValueFormatter valueFormatter = this.mXAxis.getValueFormatter();
                XAxis xAxis = this.mXAxis;
                int i4 = i3 / 2;
                String axisLabel = valueFormatter.getAxisLabel(xAxis.mEntries[i4], xAxis);
                if (this.mXAxis.isAvoidFirstLastClippingEnabled()) {
                    int i5 = this.mXAxis.mEntryCount;
                    if (i4 == i5 - 1 && i5 > 1) {
                        float fCalcTextWidth = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        if (((1.0f - mPPointF.x) * fCalcTextWidth) + chartWidth > this.mViewPortHandler.getChartWidth()) {
                            chartWidth -= (((1.0f - mPPointF.x) * fCalcTextWidth) + chartWidth) - this.mViewPortHandler.getChartWidth();
                        }
                    } else if (i3 == 0) {
                        float fCalcTextWidth2 = Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel);
                        float f3 = mPPointF.x;
                        if (chartWidth - (fCalcTextWidth2 * f3) < 0.0f) {
                            chartWidth += (fCalcTextWidth2 * f3) - chartWidth;
                        }
                    }
                }
                canvas2 = canvas;
                f2 = f;
                mPPointF2 = mPPointF;
                float f4 = chartWidth;
                sleepDailyXAxisRenderer = this;
                sleepDailyXAxisRenderer.drawLabel(canvas2, axisLabel, f4, f2, mPPointF2, labelRotationAngle);
            } else {
                sleepDailyXAxisRenderer = this;
                canvas2 = canvas;
                f2 = f;
                mPPointF2 = mPPointF;
            }
            i3 += 2;
            this = sleepDailyXAxisRenderer;
            canvas = canvas2;
            f = f2;
            mPPointF = mPPointF2;
        }
    }

    public void setForceGranularity(boolean z) {
        this.forceGranularity = z;
    }
}
