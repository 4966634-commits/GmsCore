package com.heytap.health.core.widget.charts.renderer;

import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;

/* loaded from: classes10.dex */
public class EcgXAxisRenderer extends XAxisRenderer {
    private float granularity;

    public EcgXAxisRenderer(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxis(float f, float f2, boolean z) {
        if (this.mViewPortHandler.contentWidth() > 10.0f && !this.mViewPortHandler.isFullyZoomedOutX()) {
            MPPointD valuesByTouchPoint = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop());
            MPPointD valuesByTouchPoint2 = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentTop());
            float fMin = (float) Math.min(valuesByTouchPoint.x, valuesByTouchPoint2.x);
            float fMax = (float) Math.max(valuesByTouchPoint.x, valuesByTouchPoint2.x);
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
        } else {
            double dRoundToNextSignificant = Utils.roundToNextSignificant(dAbs / labelCount);
            if (this.mAxis.isGranularityEnabled()) {
                dRoundToNextSignificant = getGranularity() != 0.0f ? getGranularity() : this.mAxis.getGranularity();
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
                double dRound = dRoundToNextSignificant == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Math.round(f3 / dRoundToNextSignificant) * dRoundToNextSignificant;
                if (this.mAxis.isCenterAxisLabelsEnabled()) {
                    dRound -= dRoundToNextSignificant;
                }
                double dNextUp = dRoundToNextSignificant == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Utils.nextUp(Math.round(f2 / dRoundToNextSignificant) * dRoundToNextSignificant);
                if (dRoundToNextSignificant != AudioStats.AUDIO_AMPLITUDE_NONE) {
                    double d = dRound;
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
                    if (dRound == AudioStats.AUDIO_AMPLITUDE_NONE) {
                        dRound = 0.0d;
                    }
                    this.mAxis.mEntries[i2] = (float) dRound;
                    dRound += dRoundToNextSignificant;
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
        computeSize();
    }

    public float getGranularity() {
        return this.granularity;
    }

    public void setGranularity(float f) {
        this.granularity = f;
    }
}
