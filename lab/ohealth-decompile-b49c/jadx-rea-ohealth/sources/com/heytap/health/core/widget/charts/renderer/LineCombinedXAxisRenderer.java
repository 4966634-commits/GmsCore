package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import android.util.Log;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class LineCombinedXAxisRenderer extends HealthXAxisRenderer {
    private static String TAG = "LineCombinedXAxisRenderer";
    private float barWidth;
    private float extraSpace;
    private boolean forceLabelMultipleOfGranularity;
    private boolean forceStartEndValue;
    private float labelOffsetX;
    private Map<String, Float> mTextWithCache;
    private boolean onlyOnePillar;

    public LineCombinedXAxisRenderer(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        this.barWidth = 0.0f;
        this.extraSpace = 0.0f;
        this.forceLabelMultipleOfGranularity = false;
        this.forceStartEndValue = true;
        this.onlyOnePillar = false;
        this.mTextWithCache = new HashMap();
        this.labelOffsetX = 0.0f;
    }

    private String printLog(float[] fArr, boolean z) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (z) {
            while (i < fArr.length) {
                sb.append(fArr[i]);
                sb.append(Consistents.CONTACT_DOS);
                i += 2;
            }
        } else {
            while (i < fArr.length) {
                sb.append(fArr[i]);
                sb.append(Consistents.CONTACT_DOS);
                i++;
            }
        }
        return sb.toString();
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxis(float f, float f2, boolean z) {
        float fRound;
        float fRound2;
        if (this.mViewPortHandler.contentWidth() > 10.0f && !this.mViewPortHandler.isFullyZoomedOutX()) {
            MPPointD valuesByTouchPoint = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop());
            MPPointD valuesByTouchPoint2 = this.mTrans.getValuesByTouchPoint(this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentTop());
            float fMin = (float) Math.min(valuesByTouchPoint.x, valuesByTouchPoint2.x);
            float fMax = (float) Math.max(valuesByTouchPoint.x, valuesByTouchPoint2.x);
            if (!this.forceLabelMultipleOfGranularity || this.mAxis.getGranularity() == 0.0f) {
                fRound = Math.round(fMin + (this.barWidth / 2.0f) + this.extraSpace);
                fRound2 = Math.round((fMax - (this.barWidth / 2.0f)) - this.extraSpace);
            } else {
                fRound = Math.round(((fMin + (this.barWidth / 2.0f)) + this.extraSpace) / this.mAxis.getGranularity()) * this.mAxis.getGranularity();
                fRound2 = Math.round(((fMax - (this.barWidth / 2.0f)) - this.extraSpace) / this.mAxis.getGranularity()) * this.mAxis.getGranularity();
            }
            if (fRound < this.mXAxis.getAxisMinimum()) {
                fRound = this.mXAxis.getAxisMinimum();
            }
            if (fRound2 > this.mXAxis.getAxisMaximum()) {
                fRound2 = this.mXAxis.getAxisMaximum();
            }
            MPPointD.recycleInstance(valuesByTouchPoint);
            MPPointD.recycleInstance(valuesByTouchPoint2);
            f = fRound;
            f2 = fRound2;
        } else if (!this.onlyOnePillar) {
            f = Math.round(f + (this.barWidth / 2.0f) + this.extraSpace);
            f2 = Math.round((f2 - (this.barWidth / 2.0f)) - this.extraSpace);
        }
        computeAxisValues(f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxisValues(float f, float f2) {
        double d;
        double d2;
        float fMin = f;
        int labelCount = this.mAxis.getLabelCount();
        float f3 = f2 - fMin;
        double dAbs = Math.abs(f3);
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
        if (!this.mAxis.isGranularityEnabled()) {
            d = 0.0d;
        } else if (this.forceGranularity) {
            if (this.mAxis.getGranularity() != 0.0f) {
                dFloor = this.mAxis.getGranularity();
            }
            d = 0.0d;
        } else {
            d = 0.0d;
            if (dFloor < this.mAxis.getGranularity()) {
                dFloor = this.mAxis.getGranularity();
            }
        }
        if (dFloor % 1.0d != d) {
            d2 = 1.0d;
            double dRoundToNextSignificant = Utils.roundToNextSignificant(Math.pow(10.0d, (int) Math.log10(dFloor)));
            if (((int) (dFloor / dRoundToNextSignificant)) > 5) {
                dFloor = Math.floor(dRoundToNextSignificant * 10.0d);
            }
        } else {
            d2 = 1.0d;
        }
        ?? IsCenterAxisLabelsEnabled = this.mAxis.isCenterAxisLabelsEnabled();
        if (this.mAxis.isForceLabelsEnabled()) {
            float f4 = i;
            double d3 = ((float) dAbs) / f4;
            AxisBase axisBase2 = this.mAxis;
            axisBase2.mEntryCount = labelCount;
            if (axisBase2.mEntries.length < labelCount) {
                axisBase2.mEntries = new float[labelCount];
            }
            if (this.forceStartEndValue) {
                double d4 = f3 / f4;
                for (int i2 = 0; i2 < labelCount; i2++) {
                    this.mAxis.mEntries[i2] = fMin;
                    fMin = (float) Math.min(Math.ceil(fMin + d4), f2);
                }
                dFloor = d4;
            } else {
                for (int i3 = 0; i3 < labelCount; i3++) {
                    this.mAxis.mEntries[i3] = fMin;
                    fMin = (float) (fMin + d3);
                }
                dFloor = d3;
            }
        } else {
            double dCeil = dFloor == d ? d : Math.ceil(fMin / dFloor) * dFloor;
            if (this.formatXLabelFromLowX) {
                int i4 = (int) fMin;
                if (i4 != 0) {
                    i4++;
                }
                dCeil = i4;
            }
            if (this.forceGranularity) {
                dCeil = fMin;
            }
            if (fMin < this.mXAxis.getAxisMinimum()) {
                dCeil = fMin;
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
                double d5 = dCeil;
                IsCenterAxisLabelsEnabled = IsCenterAxisLabelsEnabled;
                while (d5 <= dNextUp) {
                    d5 += dFloor;
                    IsCenterAxisLabelsEnabled++;
                }
            }
            labelCount = IsCenterAxisLabelsEnabled;
            AxisBase axisBase3 = this.mAxis;
            axisBase3.mEntryCount = labelCount;
            if (axisBase3.mEntries.length < labelCount) {
                axisBase3.mEntries = new float[labelCount];
            }
            for (int i5 = 0; i5 < labelCount; i5++) {
                if (dCeil == d) {
                    dCeil = d;
                }
                this.mAxis.mEntries[i5] = (float) dCeil;
                dCeil += dFloor;
            }
        }
        if (dFloor < d2) {
            this.mAxis.mDecimals = (int) Math.ceil(-Math.log10(dFloor));
        } else {
            this.mAxis.mDecimals = 0;
        }
        if (this.mAxis.isCenterAxisLabelsEnabled()) {
            AxisBase axisBase4 = this.mAxis;
            if (axisBase4.mCenteredEntries.length < labelCount) {
                axisBase4.mCenteredEntries = new float[labelCount];
            }
            float f5 = ((float) dFloor) / 2.0f;
            for (int i6 = 0; i6 < labelCount; i6++) {
                AxisBase axisBase5 = this.mAxis;
                axisBase5.mCenteredEntries[i6] = axisBase5.mEntries[i6] + f5;
            }
        }
        computeSize();
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer
    public void drawLabels(Canvas canvas, float f, MPPointF mPPointF) {
        LineCombinedXAxisRenderer lineCombinedXAxisRenderer;
        Canvas canvas2;
        float f2;
        MPPointF mPPointF2;
        float fFloatValue;
        float fFloatValue2;
        float labelRotationAngle = this.mXAxis.getLabelRotationAngle();
        boolean zIsCenterAxisLabelsEnabled = this.mXAxis.isCenterAxisLabelsEnabled();
        int i = this.mXAxis.mEntryCount * 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2 += 2) {
            if (zIsCenterAxisLabelsEnabled) {
                fArr[i2] = this.mXAxis.mCenteredEntries[i2 / 2] + this.labelOffsetX;
            } else {
                fArr[i2] = this.mXAxis.mEntries[i2 / 2] + this.labelOffsetX;
            }
        }
        this.mTrans.pointValuesToPixel(fArr);
        int i3 = 0;
        while (i3 < i) {
            float fFloatValue3 = fArr[i3];
            if (this.mViewPortHandler.isInBoundsX(fFloatValue3)) {
                ValueFormatter valueFormatter = this.mXAxis.getValueFormatter();
                XAxis xAxis = this.mXAxis;
                int i4 = i3 / 2;
                String axisLabel = valueFormatter.getAxisLabel(xAxis.mEntries[i4], xAxis);
                Float fValueOf = this.mTextWithCache.get(axisLabel);
                if (fValueOf == null || fValueOf.floatValue() == 0.0f) {
                    fValueOf = Float.valueOf(Utils.calcTextWidth(this.mAxisLabelPaint, axisLabel));
                    this.mTextWithCache.put(axisLabel, fValueOf);
                }
                if (this.mXAxis.isAvoidFirstLastClippingEnabled()) {
                    int i5 = this.mXAxis.mEntryCount;
                    if (i4 == i5 - 1 && i5 > 1) {
                        if (this.avoidLastClipping) {
                            fFloatValue2 = fValueOf.floatValue();
                        } else if (fValueOf.floatValue() > this.mViewPortHandler.offsetRight() * 2.0f && fValueOf.floatValue() + fFloatValue3 > this.mViewPortHandler.getChartWidth()) {
                            fFloatValue2 = fValueOf.floatValue();
                        }
                        fFloatValue3 -= fFloatValue2 / 2.0f;
                    } else if (i3 == 0) {
                        fFloatValue = fValueOf.floatValue() / 2.0f;
                        fFloatValue3 += fFloatValue;
                    }
                    canvas2 = canvas;
                    f2 = f;
                    mPPointF2 = mPPointF;
                    float f3 = fFloatValue3;
                    lineCombinedXAxisRenderer = this;
                    lineCombinedXAxisRenderer.drawLabel(canvas2, axisLabel, f3, f2, mPPointF2, labelRotationAngle);
                } else {
                    int i6 = this.mXAxis.mEntryCount;
                    if (i4 != i6 - 1 || i6 <= 1) {
                        if (i3 == 0 && fFloatValue3 - (fValueOf.floatValue() * mPPointF.x) < 0.0f) {
                            fFloatValue = (fValueOf.floatValue() * mPPointF.x) - fFloatValue3;
                            fFloatValue3 += fFloatValue;
                        }
                    } else if (((1.0f - mPPointF.x) * fValueOf.floatValue()) + fFloatValue3 > this.mViewPortHandler.getChartWidth()) {
                        fFloatValue3 -= (((1.0f - mPPointF.x) * fValueOf.floatValue()) + fFloatValue3) - this.mViewPortHandler.getChartWidth();
                    }
                    canvas2 = canvas;
                    f2 = f;
                    mPPointF2 = mPPointF;
                    float f32 = fFloatValue3;
                    lineCombinedXAxisRenderer = this;
                    lineCombinedXAxisRenderer.drawLabel(canvas2, axisLabel, f32, f2, mPPointF2, labelRotationAngle);
                }
            } else {
                lineCombinedXAxisRenderer = this;
                canvas2 = canvas;
                f2 = f;
                mPPointF2 = mPPointF;
            }
            i3 += 2;
            this = lineCombinedXAxisRenderer;
            canvas = canvas2;
            f = f2;
            mPPointF = mPPointF2;
        }
    }

    public void ifOnlyOnePillar(boolean z) {
        this.onlyOnePillar = z;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderGridLines(Canvas canvas) {
        if (!this.mXAxis.isDrawGridLinesEnabled() || !this.mXAxis.isEnabled()) {
            return;
        }
        float[] fArr = this.xAxisValues;
        int i = 0;
        if (fArr != null) {
            this.gridLinePos = Arrays.copyOf(fArr, fArr.length * 2);
            int i2 = 0;
            while (true) {
                float[] fArr2 = this.xAxisValues;
                if (i2 >= fArr2.length) {
                    break;
                }
                float[] fArr3 = this.gridLinePos;
                int i3 = i2 * 2;
                fArr3[i3] = fArr2[i2];
                fArr3[i3 + 1] = fArr2[i2];
                i2++;
            }
            this.mTrans.pointValuesToPixel(this.gridLinePos);
        }
        if (this.gridLinePos == null) {
            int iSave = canvas.save();
            canvas.clipRect(getGridClippingRect());
            if (this.mRenderGridLinesBuffer.length != this.mAxis.mEntryCount * 2) {
                this.mRenderGridLinesBuffer = new float[this.mXAxis.mEntryCount * 2];
            }
            float[] fArr4 = this.mRenderGridLinesBuffer;
            if (fArr4.length == 0) {
                Log.e("XAxisRenderer", "positions length == 0 !!");
                return;
            }
            for (int i4 = 0; i4 < fArr4.length; i4 += 2) {
                float[] fArr5 = this.mXAxis.mEntries;
                int i5 = i4 / 2;
                fArr4[i4] = fArr5[i5];
                fArr4[i4 + 1] = fArr5[i5];
            }
            this.mTrans.pointValuesToPixel(fArr4);
            setupGridPaint();
            Path path = this.mRenderGridLinesPath;
            path.reset();
            while (i < fArr4.length) {
                drawGridLine(canvas, fArr4[i], fArr4[i + 1], path);
                i += 2;
            }
            canvas.restoreToCount(iSave);
            return;
        }
        Path path2 = this.mRenderGridLinesPath;
        path2.reset();
        setupGridPaint();
        while (true) {
            float[] fArr6 = this.gridLinePos;
            if (i >= fArr6.length) {
                return;
            }
            float f = fArr6[i];
            drawGridLine(canvas, f, f, path2);
            i += 2;
        }
    }

    public void setBarWidth(float f) {
        this.barWidth = f;
    }

    public void setExtraSpace(float f) {
        this.extraSpace = f;
    }

    public void setForceLabelMultipleOfGranularity(boolean z) {
        this.forceLabelMultipleOfGranularity = z;
    }

    public void setForceStartEndValue(boolean z) {
        this.forceStartEndValue = z;
    }

    public void setLabelOffsetX(float f) {
        this.labelOffsetX = f;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer
    public void setupGridPaint() {
        this.mGridPaint.setColor(this.mXAxis.getGridColor());
        this.mGridPaint.setStrokeWidth(Math.max(Math.round(this.mXAxis.getGridLineWidth()), 1));
        this.mGridPaint.setPathEffect(this.mXAxis.getGridDashPathEffect());
    }
}
