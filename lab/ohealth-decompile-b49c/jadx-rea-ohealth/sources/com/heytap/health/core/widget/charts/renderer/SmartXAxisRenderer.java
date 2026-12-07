package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.utils.FSize;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class SmartXAxisRenderer extends HealthXAxisRenderer {
    public static final String STR = "&";
    private static final String TAG = "SmartXAxisRenderer";
    private static Rect mDrawTextRectBuffer = new Rect();
    private static Rect mDrawTextRectBufferV2 = new Rect();
    private static Paint.FontMetrics mFontMetricsBuffer = new Paint.FontMetrics();
    private boolean circlesMode;
    private boolean hasResetTextHeight;
    private float lableLineSpacing;
    private float lableToChartOffset;
    private float originOffset;
    private final float textHeightAfterLineBreak;

    public SmartXAxisRenderer(ViewPortHandler viewPortHandler, XAxis xAxis, Transformer transformer) {
        super(viewPortHandler, xAxis, transformer);
        this.originOffset = this.mXAxis.getYOffset();
        this.textHeightAfterLineBreak = Utils.convertDpToPixel(26.0f);
        this.hasResetTextHeight = false;
        this.circlesMode = true;
        this.lableToChartOffset = Utils.convertDpToPixel(3.0f);
        this.lableLineSpacing = Utils.convertDpToPixel(2.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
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
            if (axisBase2.mEntries.length < labelCount) {
                axisBase2.mEntries = new float[labelCount];
            }
            for (int i2 = 0; i2 < labelCount; i2++) {
                this.mAxis.mEntries[i2] = f3;
                f3 = (float) (f3 + dFloor);
            }
        } else {
            double dRound = dFloor == d ? d : Math.round(f3 / dFloor) * dFloor;
            if (this.formatXLabelFromLowX) {
                int i3 = (int) f3;
                if (i3 != 0) {
                    i3++;
                }
                dRound = i3;
            }
            if (f3 < this.mXAxis.getAxisMinimum()) {
                dRound = f3;
            }
            if (this.mAxis.isCenterAxisLabelsEnabled()) {
                dRound -= dFloor;
            }
            double dRound2 = dFloor == d ? d : Math.round(f2 / dFloor) * dFloor;
            if (this.formatXLabelFromLowX) {
                dRound2 = (int) f2;
            }
            if (f2 > this.mXAxis.getAxisMaximum() || dRound2 > this.mXAxis.getAxisMaximum()) {
                dRound2 = this.mXAxis.getAxisMaximum();
            }
            if (dFloor != d) {
                double d2 = dRound;
                IsCenterAxisLabelsEnabled = IsCenterAxisLabelsEnabled;
                while (d2 <= dRound2) {
                    d2 += dFloor;
                    IsCenterAxisLabelsEnabled++;
                }
            }
            labelCount = IsCenterAxisLabelsEnabled;
            AxisBase axisBase3 = this.mAxis;
            axisBase3.mEntryCount = labelCount;
            if (axisBase3.mEntries.length < labelCount) {
                axisBase3.mEntries = new float[labelCount];
            }
            for (int i4 = 0; i4 < labelCount; i4++) {
                if (dRound == d) {
                    dRound = d;
                }
                this.mAxis.mEntries[i4] = (float) dRound;
                dRound += dFloor;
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
        computeSize();
    }

    @Override // com.github.mikephil.charting.renderer.XAxisRenderer
    public void drawLabel(Canvas canvas, String str, float f, float f2, MPPointF mPPointF, float f3) {
        String[] strArrSplit = str.contains(STR) ? str.split(STR) : null;
        float f4 = f2 - this.textHeightAfterLineBreak;
        Paint paint = this.mAxisLabelPaint;
        paint.setTextSize(Utils.convertDpToPixel(10.0f));
        float fontMetrics = paint.getFontMetrics(mFontMetricsBuffer);
        paint.getTextBounds(str, 0, str.length(), mDrawTextRectBuffer);
        float f5 = (-mFontMetricsBuffer.ascent) + 0.0f;
        Paint.Align textAlign = paint.getTextAlign();
        paint.setTextAlign(Paint.Align.LEFT);
        if (f3 != 0.0f) {
            float fWidth = 0.0f - (mDrawTextRectBuffer.width() * 0.5f);
            float f6 = f5 - (fontMetrics * 0.5f);
            if (mPPointF.x != 0.5f || mPPointF.y != 0.5f) {
                FSize sizeOfRotatedRectangleByDegrees = Utils.getSizeOfRotatedRectangleByDegrees(mDrawTextRectBuffer.width(), fontMetrics, f3);
                f -= sizeOfRotatedRectangleByDegrees.width * (mPPointF.x - 0.5f);
                f4 = f2 - (sizeOfRotatedRectangleByDegrees.height * (mPPointF.y - 0.5f));
                FSize.recycleInstance(sizeOfRotatedRectangleByDegrees);
            }
            canvas.save();
            canvas.translate(f, f4);
            canvas.rotate(f3);
            canvas.drawText(str, fWidth, f6, paint);
            canvas.restore();
        } else {
            float f7 = f + 0.0f;
            float f8 = f5 + f4 + this.lableToChartOffset;
            if (strArrSplit == null || strArrSplit.length <= 0) {
                canvas.drawText(str, f7 - (mDrawTextRectBuffer.width() / 2.0f), f8, paint);
            } else {
                for (int i = 0; i < strArrSplit.length; i++) {
                    String str2 = strArrSplit[i];
                    if (TextUtils.isEmpty(str2)) {
                        f2b.g(TAG, "drawLabel str is null");
                        return;
                    }
                    paint.getTextBounds(str2, 0, str2.length(), mDrawTextRectBufferV2);
                    canvas.drawText(strArrSplit[i], f7 - (mDrawTextRectBufferV2.width() / 2.0f), f8, paint);
                    f8 += this.lableLineSpacing + fontMetrics;
                }
            }
        }
        paint.setTextAlign(textAlign);
    }

    public float getTextHeightAfterLineBreak() {
        return this.textHeightAfterLineBreak;
    }

    public boolean isHasResetTextHeight() {
        return this.hasResetTextHeight;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderGridLines(Canvas canvas) {
        if (this.mXAxis.isDrawGridLinesEnabled() && this.mXAxis.isEnabled()) {
            int iSave = canvas.save();
            canvas.clipRect(getGridClippingRect());
            if (this.mRenderGridLinesBuffer.length != this.mAxis.mEntryCount * 2) {
                this.mRenderGridLinesBuffer = new float[this.mXAxis.mEntryCount * 2];
            }
            float[] fArr = this.mRenderGridLinesBuffer;
            int i = 0;
            for (int i2 = 0; i2 < fArr.length; i2 += 2) {
                float[] fArr2 = this.mXAxis.mEntries;
                int i3 = i2 / 2;
                fArr[i2] = fArr2[i3];
                fArr[i2 + 1] = fArr2[i3];
            }
            this.mTrans.pointValuesToPixel(fArr);
            setupGridPaint();
            Path path = this.mRenderGridLinesPath;
            path.reset();
            if (this.circlesMode) {
                int i4 = this.mXAxis.mEntryCount;
                int i5 = i4 % 2 == 1 ? (i4 / 2) * 2 : -1;
                while (i < fArr.length) {
                    if (i == i5) {
                        this.mGridPaint.setStrokeWidth(Utils.convertDpToPixel(2.0f));
                        this.mGridPaint.setPathEffect(null);
                    } else {
                        this.mGridPaint.setStrokeWidth(Math.max(Math.round(this.mXAxis.getGridLineWidth()), 1));
                        this.mGridPaint.setPathEffect(this.mXAxis.getGridDashPathEffect());
                    }
                    drawGridLine(canvas, fArr[i], fArr[i + 1], path);
                    i += 2;
                }
            } else {
                while (i < fArr.length) {
                    this.mGridPaint.setStrokeWidth(Math.max(Math.round(this.mXAxis.getGridLineWidth()), 1));
                    this.mGridPaint.setPathEffect(this.mXAxis.getGridDashPathEffect());
                    drawGridLine(canvas, fArr[i], fArr[i + 1], path);
                    i += 2;
                }
            }
            canvas.restoreToCount(iSave);
        }
    }

    public void resetTextHeight() {
        if (this.hasResetTextHeight) {
            return;
        }
        this.originOffset = this.mXAxis.getYOffset();
        this.mXAxis.setYOffset(Utils.convertPixelsToDp(this.mXAxis.getYOffset() + this.textHeightAfterLineBreak));
        this.hasResetTextHeight = true;
    }

    public void resetTextHeightAfterLineBreak() {
    }

    public void setCirclesMode(boolean z) {
        this.circlesMode = z;
    }

    public void setHasResetTextHeight(boolean z) {
        this.hasResetTextHeight = z;
        resetTextHeightAfterLineBreak();
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer, com.github.mikephil.charting.renderer.XAxisRenderer
    public void setupGridPaint() {
        this.mGridPaint.setColor(this.mXAxis.getGridColor());
        this.mGridPaint.setStrokeWidth(Math.max(Math.round(this.mXAxis.getGridLineWidth()), 1));
        this.mGridPaint.setPathEffect(this.mXAxis.getGridDashPathEffect());
    }
}
