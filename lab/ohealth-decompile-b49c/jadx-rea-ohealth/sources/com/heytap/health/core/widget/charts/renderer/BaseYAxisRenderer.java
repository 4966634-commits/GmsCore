package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.RtlTransformer;
import com.heytap.health.core.widget.charts.job.AnimatedVerticalViewJob;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class BaseYAxisRenderer extends YAxisRenderer {
    private static final int FIRST_LAST_OFFSET_TAG = -1;
    protected boolean customInterval;
    protected boolean customLabelCount;
    protected float interval;
    protected boolean limitLabelStyleSameAsAxis;
    protected ArrayList<Float> limitLabelYList;
    protected boolean limitLineStyleSameAsGrid;
    protected boolean limitStyleSameAsDefault;
    protected float[] limitValues;
    protected float lineEndPosInPx;
    private LinePosition lineEndPosition;
    private float lineEndValue;
    protected float lineStartPosInPx;
    private LinePosition lineStartPosition;
    private float lineStartValue;
    protected WeakReference<BarLineChartBase> mChart;
    protected Paint mLimitTextPaint;
    protected Paint tempPaint;
    protected boolean useDefaultLabelPosition;
    protected boolean useLimitLabelBottomAndTop;
    protected boolean useYLabelsInsideFormat;
    protected float[] yAxisValueOffset;
    protected float[] yAxisValues;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition;

        static {
            int[] iArr = new int[LinePosition.values().length];
            $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition = iArr;
            try {
                iArr[LinePosition.END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[LinePosition.WITH_X.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[LinePosition.CUSTOM_DP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[LinePosition.CUSTOM_PERCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[LinePosition.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum LinePosition {
        DEFAULT,
        END,
        WITH_X,
        CUSTOM_DP,
        CUSTOM_PERCENT
    }

    public BaseYAxisRenderer(ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(viewPortHandler, yAxis, transformer);
        this.limitLabelYList = new ArrayList<>();
        this.limitLineStyleSameAsGrid = false;
        this.limitLabelStyleSameAsAxis = false;
        this.limitStyleSameAsDefault = false;
        this.useDefaultLabelPosition = false;
        this.useLimitLabelBottomAndTop = false;
        LinePosition linePosition = LinePosition.DEFAULT;
        this.lineStartPosition = linePosition;
        this.lineEndPosition = linePosition;
        this.lineStartValue = 0.0f;
        this.lineEndValue = 0.0f;
        this.lineStartPosInPx = -1.0f;
        this.lineEndPosInPx = -1.0f;
        this.interval = -1.0f;
        this.customInterval = false;
        this.customLabelCount = false;
        this.tempPaint = new Paint();
        this.mLimitTextPaint = new Paint();
        this.useYLabelsInsideFormat = false;
    }

    @Override // com.github.mikephil.charting.renderer.AxisRenderer
    public void computeAxisValues(float f, float f2) {
        BaseYAxisRenderer baseYAxisRenderer;
        int labelCount = this.mAxis.getLabelCount();
        double dAbs = Math.abs(f2 - f);
        float[] fArr = this.yAxisValues;
        if (fArr != null && fArr.length > 0) {
            setEntryWithYAxisValue(f, f2);
        } else {
            if (!this.customInterval) {
                baseYAxisRenderer = this;
                baseYAxisRenderer.setEntryWithDefault(labelCount, f, f2, dAbs);
                baseYAxisRenderer.setLimitValues();
            }
            setEntryWithCustomInterval(labelCount, f, dAbs);
        }
        baseYAxisRenderer = this;
        baseYAxisRenderer.setLimitValues();
    }

    public float countLabelCenterPos(Paint paint) {
        YAxis.AxisDependency axisDependencyVisualAxisDependency = visualAxisDependency();
        float fCountLabelMaxWidth = countLabelMaxWidth(paint);
        if (fCountLabelMaxWidth == -1.0f) {
            return countLabelDefaultPos();
        }
        if (axisDependencyVisualAxisDependency != YAxis.AxisDependency.LEFT) {
            float fMax = Math.max(this.lineEndPosInPx, this.mViewPortHandler.contentRight());
            float chartWidth = this.mViewPortHandler.getChartWidth() - fMax;
            return chartWidth > fCountLabelMaxWidth ? fMax + ((chartWidth - fCountLabelMaxWidth) / 2.0f) : fMax;
        }
        float fContentLeft = this.mViewPortHandler.contentLeft() - this.mViewPortHandler.offsetLeft();
        float fMin = fContentLeft >= 0.0f ? Math.min(fContentLeft, this.lineStartPosInPx) : 0.0f;
        float fContentLeft2 = this.mViewPortHandler.contentLeft() - fMin;
        return fContentLeft2 > fCountLabelMaxWidth ? fMin + ((fContentLeft2 - fCountLabelMaxWidth) / 2.0f) : fMin;
    }

    public float countLabelDefaultPos() {
        float xOffset = this.mYAxis.getXOffset();
        YAxis.AxisDependency axisDependencyVisualAxisDependency = visualAxisDependency();
        YAxis.YAxisLabelPosition labelPosition = this.mYAxis.getLabelPosition();
        if (axisDependencyVisualAxisDependency == YAxis.AxisDependency.LEFT) {
            if (labelPosition == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
                this.mAxisLabelPaint.setTextAlign(Paint.Align.RIGHT);
                return this.mViewPortHandler.offsetLeft() - xOffset;
            }
            this.mAxisLabelPaint.setTextAlign(Paint.Align.LEFT);
            return this.mViewPortHandler.offsetLeft() + xOffset;
        }
        if (labelPosition == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
            this.mAxisLabelPaint.setTextAlign(Paint.Align.LEFT);
            return this.mViewPortHandler.contentRight() + xOffset;
        }
        this.mAxisLabelPaint.setTextAlign(Paint.Align.RIGHT);
        return this.mViewPortHandler.contentRight() - xOffset;
    }

    public float countLabelMaxWidth(Paint paint) {
        YAxis yAxis;
        float f = 0.0f;
        int i = 0;
        while (true) {
            yAxis = this.mYAxis;
            if (i >= yAxis.mEntryCount) {
                break;
            }
            String formattedLabel = yAxis.getFormattedLabel(i);
            if (formattedLabel == null || formattedLabel.equals("")) {
                f = -1.0f;
            } else {
                float fMeasureText = paint.measureText(formattedLabel);
                if (fMeasureText > f) {
                    f = fMeasureText;
                }
            }
            i++;
        }
        Iterator<LimitLine> it = yAxis.getLimitLines().iterator();
        while (it.hasNext()) {
            String label = it.next().getLabel();
            if (label == null || label.equals("")) {
                f = -1.0f;
            } else {
                float fMeasureText2 = paint.measureText(label);
                if (fMeasureText2 > f) {
                    f = fMeasureText2;
                }
            }
        }
        return f;
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer
    public void drawYLabels(Canvas canvas, float f, float[] fArr, float f2) {
        int i = !this.mYAxis.isDrawBottomYLabelEntryEnabled() ? 1 : 0;
        int i2 = this.mYAxis.isDrawTopYLabelEntryEnabled() ? this.mYAxis.mEntryCount : this.mYAxis.mEntryCount - 1;
        initOffsets(i2 - i, f2);
        while (i < i2) {
            if (!judgeAxisValueInLimit(this.mYAxis.mEntries[i])) {
                canvas.drawText(this.mYAxis.getFormattedLabel(i), f, fArr[(i * 2) + 1] + this.yAxisValueOffset[i], this.mAxisLabelPaint);
            }
            i++;
        }
    }

    public List<Float> filterYEntries(float f, float f2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            float[] fArr = this.yAxisValues;
            if (i >= fArr.length) {
                return arrayList;
            }
            float f3 = fArr[i];
            if (f3 >= f && f3 <= f2) {
                arrayList.add(Float.valueOf(f3));
            }
            i++;
        }
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer
    public RectF getGridClippingRect() {
        this.mGridClippingRect.set(this.lineStartPosInPx, this.mViewPortHandler.contentTop(), this.lineEndPosInPx, this.mViewPortHandler.contentBottom());
        this.mGridClippingRect.inset(0.0f, -this.mAxis.getGridLineWidth());
        return this.mGridClippingRect;
    }

    public double initInterval(double d, int i) {
        double dRoundToNextSignificant = Utils.roundToNextSignificant(d / i);
        if (this.mAxis.isGranularityEnabled() && dRoundToNextSignificant < this.mAxis.getGranularity()) {
            dRoundToNextSignificant = this.mAxis.getGranularity();
        }
        double dRoundToNextSignificant2 = Utils.roundToNextSignificant(Math.pow(10.0d, (int) Math.log10(dRoundToNextSignificant)));
        return ((int) (dRoundToNextSignificant / dRoundToNextSignificant2)) > 5 ? Math.floor(dRoundToNextSignificant2 * 10.0d) : dRoundToNextSignificant;
    }

    public void initOffsets(int i, float f) {
        float fCalcTextHeight = Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) / 2.5f;
        float[] fArr = this.yAxisValueOffset;
        int i2 = 0;
        if (fArr == null) {
            this.yAxisValueOffset = new float[i];
            while (i2 < i) {
                this.yAxisValueOffset[i2] = f;
                i2++;
            }
            return;
        }
        if (fArr[0] != -1.0f || fArr.length != 3) {
            if (fArr.length < i) {
                float[] fArr2 = new float[i];
                while (i2 < i) {
                    float[] fArr3 = this.yAxisValueOffset;
                    if (i2 < fArr3.length) {
                        fArr2[i2] = fArr3[i2] + fCalcTextHeight;
                    } else {
                        fArr2[i2] = fCalcTextHeight;
                    }
                    i2++;
                }
                this.yAxisValueOffset = fArr2;
                return;
            }
            return;
        }
        float[] fArr4 = new float[i];
        float f2 = fArr[1];
        float f3 = fArr[2];
        while (i2 < i) {
            if (i2 == 0) {
                fArr4[i2] = f2 + fCalcTextHeight;
            } else if (i2 == i - 1) {
                fArr4[i2] = f3 + fCalcTextHeight;
            } else {
                fArr4[i2] = fCalcTextHeight;
            }
            i2++;
        }
        this.yAxisValueOffset = fArr4;
    }

    public boolean judgeAxisValueInLimit(float f) {
        float[] fArr = this.limitValues;
        if (fArr != null && fArr.length > 0) {
            int i = 0;
            while (true) {
                float[] fArr2 = this.limitValues;
                if (i >= fArr2.length) {
                    break;
                }
                if (f == fArr2[i]) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public boolean judgeLabelCoincideWithLimit(float f, float f2) {
        if (this.limitLabelYList.isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.limitLabelYList.size(); i += 2) {
            float fFloatValue = this.limitLabelYList.get(i).floatValue();
            float fFloatValue2 = this.limitLabelYList.get(i + 1).floatValue();
            if (f > fFloatValue && f < fFloatValue2) {
                return true;
            }
            if (f2 > fFloatValue && f2 < fFloatValue2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer
    public Path linePath(Path path, int i, float[] fArr) {
        int i2 = i + 1;
        path.moveTo(this.lineStartPosInPx, fArr[i2]);
        path.lineTo(this.lineEndPosInPx, fArr[i2]);
        return path;
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderAxisLabels(Canvas canvas) {
        if (this.mYAxis.isEnabled() && this.mYAxis.isDrawLabelsEnabled()) {
            float[] transformedPositions = getTransformedPositions();
            setAxisLabelPaint();
            drawYLabels(canvas, this.useDefaultLabelPosition ? countLabelDefaultPos() : countLabelCenterPos(this.mAxisLabelPaint), transformedPositions, (Utils.calcTextHeight(this.mAxisLabelPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) / 2.5f) + this.mYAxis.getYOffset());
        }
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderAxisLine(Canvas canvas) {
        if (this.mYAxis.isEnabled() && this.mYAxis.isDrawAxisLineEnabled()) {
            this.mAxisLinePaint.setColor(this.mYAxis.getAxisLineColor());
            this.mAxisLinePaint.setStrokeWidth(this.mYAxis.getAxisLineWidth());
            this.mAxisLinePaint.setPathEffect(this.mYAxis.getAxisLineDashPathEffect());
            if (visualAxisDependency() == YAxis.AxisDependency.LEFT) {
                canvas.drawLine(this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentBottom(), this.mAxisLinePaint);
            } else {
                canvas.drawLine(this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom(), this.mAxisLinePaint);
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderGridLines(Canvas canvas) {
        setUpLinePos();
        if (this.mYAxis.isEnabled()) {
            if (this.mYAxis.isDrawGridLinesEnabled()) {
                int iSave = canvas.save();
                canvas.clipRect(getGridClippingRect());
                float[] transformedPositions = getTransformedPositions();
                setGridLinePaint();
                Path path = this.mRenderGridLinesPath;
                path.reset();
                for (int i = 0; i < transformedPositions.length; i += 2) {
                    if (!judgeAxisValueInLimit(this.mYAxis.mEntries[i / 2])) {
                        canvas.drawPath(linePath(path, i, transformedPositions), this.mGridPaint);
                        path.reset();
                    }
                }
                canvas.restoreToCount(iSave);
            }
            if (this.mYAxis.isDrawZeroLineEnabled()) {
                drawZeroLine(canvas);
            }
        }
    }

    public void renderLimitLabel(Canvas canvas, LimitLine limitLine, float[] fArr) {
        float fContentLeft;
        float f;
        String label = limitLine.getLabel();
        if (label == null || label.equals("")) {
            return;
        }
        Paint limitLinePaintForLabel = setLimitLinePaintForLabel(limitLine);
        this.mLimitTextPaint = limitLinePaintForLabel;
        float fCalcTextHeight = Utils.calcTextHeight(limitLinePaintForLabel, label);
        float fConvertDpToPixel = Utils.convertDpToPixel(4.0f) + limitLine.getXOffset();
        float lineWidth = limitLine.getLineWidth() + fCalcTextHeight + limitLine.getYOffset();
        LimitLine.LimitLabelPosition labelPosition = limitLine.getLabelPosition();
        if (this.useLimitLabelBottomAndTop) {
            boolean z = labelPosition == LimitLine.LimitLabelPosition.LEFT_TOP || labelPosition == LimitLine.LimitLabelPosition.LEFT_BOTTOM;
            if (RtlTransformer.isRtl(resolveChartView())) {
                z = !z;
            }
            boolean z2 = labelPosition == LimitLine.LimitLabelPosition.LEFT_BOTTOM || labelPosition == LimitLine.LimitLabelPosition.RIGHT_BOTTOM;
            fContentLeft = z ? this.mViewPortHandler.contentLeft() + fConvertDpToPixel : this.mViewPortHandler.contentRight() - fConvertDpToPixel;
            f = z2 ? lineWidth + fArr[1] : (fArr[1] - lineWidth) + fCalcTextHeight;
        } else {
            float fCalcTextHeight2 = (Utils.calcTextHeight(this.mLimitTextPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) / 2.5f) + this.mYAxis.getYOffset();
            fContentLeft = this.useDefaultLabelPosition ? countLabelDefaultPos() : countLabelCenterPos(this.mLimitTextPaint);
            f = fArr[1] + fCalcTextHeight2;
        }
        float f2 = f - fCalcTextHeight;
        fArr[0] = f2;
        fArr[1] = f;
        this.limitLabelYList.add(Float.valueOf(f2));
        this.limitLabelYList.add(Float.valueOf(f));
        canvas.drawText(label, fContentLeft, f, this.mLimitTextPaint);
        this.mLimitTextPaint.reset();
    }

    public void renderLimitLine(Canvas canvas, Path path, LimitLine limitLine, float[] fArr) {
        path.moveTo(this.lineStartPosInPx, fArr[1]);
        path.lineTo(this.lineEndPosInPx, fArr[1]);
        Paint limitLinePaintForLine = setLimitLinePaintForLine(limitLine);
        this.tempPaint = limitLinePaintForLine;
        canvas.drawPath(path, limitLinePaintForLine);
    }

    @Override // com.github.mikephil.charting.renderer.YAxisRenderer, com.github.mikephil.charting.renderer.AxisRenderer
    public void renderLimitLines(Canvas canvas) {
        List<LimitLine> list;
        boolean z;
        boolean z2;
        boolean z3;
        List<LimitLine> limitLines = this.mYAxis.getLimitLines();
        this.limitLabelYList.clear();
        if (limitLines == null || limitLines.isEmpty()) {
            return;
        }
        float[] fArr = this.mRenderLimitLinesBuffer;
        boolean z4 = false;
        boolean z5 = false;
        fArr[0] = 0.0f;
        boolean z6 = true;
        fArr[1] = 0.0f;
        Path path = this.mRenderLimitLines;
        path.reset();
        float fCalcTextHeight = Utils.calcTextHeight(this.mLimitTextPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        int i = 0;
        float f = 0.0f;
        float limit = 0.0f;
        float f2 = 0.0f;
        while (i < limitLines.size()) {
            LimitLine limitLine = limitLines.get(i);
            if (limitLine.isEnabled()) {
                int iSave = canvas.save();
                z = z4;
                z3 = z6;
                list = limitLines;
                this.mLimitLineClippingRect.set(this.lineStartPosInPx, this.mViewPortHandler.contentTop(), this.lineEndPosInPx, this.mViewPortHandler.contentBottom());
                this.mLimitLineClippingRect.inset(0.0f, -limitLine.getLineWidth());
                canvas.clipRect(this.mLimitLineClippingRect);
                fArr[z3 ? 1 : 0] = limitLine.getLimit();
                this.mTrans.pointValuesToPixel(fArr);
                renderLimitLine(canvas, path, limitLine, fArr);
                canvas.restoreToCount(iSave);
                path.reset();
                if (f == 0.0f || limit <= limitLine.getLimit() || fArr[z3 ? 1 : 0] - fCalcTextHeight >= f) {
                    z2 = false;
                    if (f2 != 0.0f && limit < limitLine.getLimit() && fArr[z3 ? 1 : 0] + fCalcTextHeight > f2) {
                        fArr[z3 ? 1 : 0] = f2 - fCalcTextHeight;
                    }
                } else {
                    fArr[z3 ? 1 : 0] = f + fCalcTextHeight;
                    z2 = false;
                }
                renderLimitLabel(canvas, limitLine, fArr);
                f2 = fArr[z ? 1 : 0];
                f = fArr[z3 ? 1 : 0];
                limit = limitLine.getLimit();
            } else {
                list = limitLines;
                z = z4;
                z2 = z5;
                z3 = z6;
            }
            i++;
            z4 = z;
            z6 = z3;
            z5 = z2;
            limitLines = list;
        }
    }

    public View resolveChartView() {
        WeakReference<BarLineChartBase> weakReference = this.mChart;
        BarLineChartBase barLineChartBase = weakReference != null ? weakReference.get() : null;
        if (barLineChartBase == null) {
            Transformer transformer = this.mTrans;
            if (transformer instanceof RtlTransformer) {
                return ((RtlTransformer) transformer).getChartView();
            }
        }
        return barLineChartBase;
    }

    public void setAxisLabelPaint() {
        this.mAxisLabelPaint.setTypeface(this.mYAxis.getTypeface());
        this.mAxisLabelPaint.setTextSize(this.mYAxis.getTextSize());
        this.mAxisLabelPaint.setColor(this.mYAxis.getTextColor());
    }

    public void setEntry(double d, double d2, int i) {
        YAxis yAxis = this.mYAxis;
        yAxis.mEntryCount = i;
        if (yAxis.mEntries.length < i) {
            yAxis.mEntries = new float[i];
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.mYAxis.mEntries[i2] = (float) d;
            d += d2;
        }
    }

    public void setEntryWithCustomInterval(int i, float f, double d) {
        if (i == 0 || d <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        if (this.customLabelCount) {
            setEntry(f, this.interval, i);
            return;
        }
        float f2 = this.interval;
        setEntry(f, f2, ((int) (d / f2)) + 1);
    }

    public void setEntryWithDefault(int i, float f, float f2, double d) {
        double entryWithNotForceLabel;
        int i2;
        if (i == 0 || d <= AudioStats.AUDIO_AMPLITUDE_NONE || Double.isInfinite(d)) {
            AxisBase axisBase = this.mAxis;
            axisBase.mEntries = new float[0];
            axisBase.mCenteredEntries = new float[0];
            axisBase.mEntryCount = 0;
            return;
        }
        double dInitInterval = initInterval(d, i);
        boolean zIsCenterAxisLabelsEnabled = this.mAxis.isCenterAxisLabelsEnabled();
        if (this.mAxis.isForceLabelsEnabled()) {
            entryWithNotForceLabel = ((float) d) / (i - 1);
            setEntry(f, entryWithNotForceLabel, i);
            i2 = i;
        } else {
            entryWithNotForceLabel = setEntryWithNotForceLabel(dInitInterval, f, f2, zIsCenterAxisLabelsEnabled ? 1 : 0);
            i2 = zIsCenterAxisLabelsEnabled ? 1 : 0;
        }
        if (entryWithNotForceLabel < 1.0d) {
            this.mAxis.mDecimals = (int) Math.ceil(-Math.log10(entryWithNotForceLabel));
        } else {
            this.mAxis.mDecimals = 0;
        }
        if (this.mAxis.isCenterAxisLabelsEnabled()) {
            AxisBase axisBase2 = this.mAxis;
            if (axisBase2.mCenteredEntries.length < i2) {
                axisBase2.mCenteredEntries = new float[i2];
            }
            float f3 = ((float) entryWithNotForceLabel) / 2.0f;
            for (int i3 = 0; i3 < i2; i3++) {
                AxisBase axisBase3 = this.mAxis;
                axisBase3.mCenteredEntries[i3] = axisBase3.mEntries[i3] + f3;
            }
        }
    }

    public double setEntryWithNotForceLabel(double d, float f, float f2, int i) {
        double dNextUp = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dCeil = d == AudioStats.AUDIO_AMPLITUDE_NONE ? 0.0d : Math.ceil(f / d) * d;
        if (this.mYAxis.isCenterAxisLabelsEnabled()) {
            dCeil -= d;
        }
        if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            dNextUp = Utils.nextUp(Math.floor(f2 / d) * d);
        }
        if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            double d2 = dCeil;
            while (d2 <= dNextUp) {
                i++;
                d2 += d;
            }
        }
        setEntry(dCeil, d, i);
        return d;
    }

    public void setEntryWithYAxisValue(float f, float f2) {
        List<Float> listFilterYEntries = filterYEntries(f, f2);
        this.mYAxis.mEntryCount = listFilterYEntries.size();
        YAxis yAxis = this.mYAxis;
        yAxis.mEntries = new float[yAxis.mEntryCount];
        int i = 0;
        while (true) {
            YAxis yAxis2 = this.mYAxis;
            if (i >= yAxis2.mEntryCount) {
                return;
            }
            yAxis2.mEntries[i] = listFilterYEntries.get(i).floatValue();
            i++;
        }
    }

    public void setFirstLastLabelOffsets(float f, float f2) {
        float[] fArr = new float[3];
        this.yAxisValueOffset = fArr;
        fArr[0] = -1.0f;
        fArr[1] = Utils.convertDpToPixel(Math.abs(f)) * (f < 0.0f ? -1 : 1);
        this.yAxisValueOffset[2] = Utils.convertDpToPixel(Math.abs(f2)) * (f2 >= 0.0f ? 1 : -1);
    }

    public void setGridLinePaint() {
        this.mGridPaint.setColor(this.mYAxis.getGridColor());
        this.mGridPaint.setStrokeWidth(this.mYAxis.getGridLineWidth());
        this.mGridPaint.setPathEffect(this.mYAxis.getGridDashPathEffect());
    }

    public void setInterval(float f) {
        if (f > 0.0f) {
            this.interval = f;
            this.customInterval = true;
        }
    }

    public void setLimitLabelStyleSameAsAxis(boolean z) {
        this.limitLabelStyleSameAsAxis = z;
        if (this.limitLineStyleSameAsGrid && z) {
            this.limitStyleSameAsDefault = true;
        }
    }

    public Paint setLimitLinePaintForLabel(LimitLine limitLine) {
        if (this.limitLabelStyleSameAsAxis) {
            return this.mAxisLabelPaint;
        }
        this.mLimitTextPaint.setStyle(Paint.Style.FILL);
        this.mLimitTextPaint.setStyle(limitLine.getTextStyle());
        this.mLimitTextPaint.setPathEffect(null);
        this.mLimitTextPaint.setColor(limitLine.getTextColor());
        this.mLimitTextPaint.setTypeface(limitLine.getTypeface());
        this.mLimitTextPaint.setAntiAlias(true);
        this.mLimitTextPaint.setStrokeWidth(0.5f);
        this.mLimitTextPaint.setTextSize(limitLine.getTextSize());
        return this.mLimitTextPaint;
    }

    public Paint setLimitLinePaintForLine(LimitLine limitLine) {
        if (this.limitLineStyleSameAsGrid) {
            return this.mGridPaint;
        }
        this.mLimitLinePaint.setStyle(Paint.Style.STROKE);
        this.mLimitLinePaint.setColor(limitLine.getLineColor());
        this.mLimitLinePaint.setStrokeWidth(limitLine.getLineWidth());
        this.mLimitLinePaint.setPathEffect(limitLine.getDashPathEffect());
        return this.mLimitLinePaint;
    }

    public void setLimitLineStyleSameAsGrid(boolean z) {
        this.limitLineStyleSameAsGrid = z;
        if (z && this.limitLabelStyleSameAsAxis) {
            this.limitStyleSameAsDefault = true;
        }
    }

    public void setLimitStyleSameAsDefault(boolean z) {
        this.limitStyleSameAsDefault = z;
        if (z) {
            this.limitLabelStyleSameAsAxis = true;
            this.limitLineStyleSameAsGrid = true;
        }
    }

    public void setLimitValues() {
        if (this.mYAxis.getLimitLines() == null || this.mYAxis.getLimitLines().isEmpty()) {
            this.limitValues = null;
            return;
        }
        this.limitValues = new float[this.mYAxis.getLimitLines().size()];
        int i = 0;
        while (true) {
            float[] fArr = this.limitValues;
            if (i >= fArr.length) {
                return;
            }
            fArr[i] = this.mYAxis.getLimitLines().get(i).getLimit();
            i++;
        }
    }

    public void setLineEndPos() {
        int i = AnonymousClass1.$SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[this.lineEndPosition.ordinal()];
        if (i == 1) {
            this.lineEndPosInPx = this.mViewPortHandler.contentRight() + this.mViewPortHandler.offsetRight();
            return;
        }
        if (i == 2) {
            float[] fArr = {this.lineEndValue, 0.0f};
            this.mTrans.pointValuesToPixel(fArr);
            this.lineEndPosInPx = fArr[0];
        } else {
            if (i == 3) {
                this.lineEndPosInPx = this.mViewPortHandler.getChartWidth() - Utils.convertDpToPixel(this.lineEndValue);
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                this.lineEndPosInPx = this.mViewPortHandler.contentRight();
            } else {
                float f = this.lineEndValue;
                if (f <= 0.0f || f > 1.0f) {
                    this.lineEndPosInPx = this.mViewPortHandler.contentRight();
                } else {
                    this.lineEndPosInPx = this.mViewPortHandler.getChartWidth() * this.lineEndValue;
                }
            }
        }
    }

    public void setLineStartPos() {
        int i = AnonymousClass1.$SwitchMap$com$heytap$health$core$widget$charts$renderer$BaseYAxisRenderer$LinePosition[this.lineStartPosition.ordinal()];
        if (i == 1) {
            this.lineStartPosInPx = this.mViewPortHandler.contentLeft() - this.mViewPortHandler.offsetLeft();
            return;
        }
        if (i == 2) {
            float[] fArr = {this.lineStartValue, 0.0f};
            this.mTrans.pointValuesToPixel(fArr);
            this.lineStartPosInPx = fArr[0];
        } else {
            if (i == 3) {
                this.lineStartPosInPx = Utils.convertDpToPixel(this.lineStartValue);
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                this.lineStartPosInPx = this.mViewPortHandler.contentLeft();
            } else {
                float f = this.lineStartValue;
                if (f <= 0.0f || f > 1.0f) {
                    this.lineStartPosInPx = this.mViewPortHandler.contentLeft();
                } else {
                    this.lineStartPosInPx = this.mViewPortHandler.getChartWidth() * this.lineStartValue;
                }
            }
        }
    }

    public void setUpLinePos() {
        setLineStartPos();
        setLineEndPos();
        if (this.lineStartPosInPx > this.lineEndPosInPx) {
            LinePosition linePosition = LinePosition.DEFAULT;
            setLineStartPos(linePosition, 0.0f);
            setLineEndPos(linePosition, 0.0f);
        }
    }

    public void setUseDefaultLabelPosition(boolean z) {
        this.useDefaultLabelPosition = z;
    }

    public void setYAxisValues(float[] fArr) {
        this.yAxisValues = fArr;
    }

    public void setYAxisValuesOffset(float[] fArr) {
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            boolean z = f < 0.0f;
            float fConvertDpToPixel = Utils.convertDpToPixel(Math.abs(f));
            fArr[i] = fConvertDpToPixel;
            if (z) {
                fArr[i] = -fConvertDpToPixel;
            }
        }
        this.yAxisValueOffset = fArr;
    }

    public YAxis.AxisDependency visualAxisDependency() {
        return RtlTransformer.visualDependency(this.mYAxis.getAxisDependency(), resolveChartView());
    }

    public void setYAxisValues(float[] fArr, boolean z) {
        WeakReference<BarLineChartBase> weakReference;
        WeakReference<BarLineChartBase> weakReference2;
        this.yAxisValues = fArr;
        f2b.c("BaseYAxisRenderer", "setYAxisValues  startAnimated is " + z);
        if (!z || fArr.length <= 1 || (weakReference2 = this.mChart) == null || weakReference2.get() == null) {
            if (fArr.length <= 1 || (weakReference = this.mChart) == null || weakReference.get() == null) {
                return;
            }
            this.mChart.get().getAxisRight().setAxisMinimum(fArr[0]);
            this.mChart.get().getAxisRight().setAxisMaximum(fArr[fArr.length - 1]);
            this.mChart.get().notifyDataSetChanged();
            return;
        }
        float f = this.mChart.get().getAxisRight().mAxisMaximum;
        float f2 = fArr[fArr.length - 1];
        f2b.c("BaseYAxisRenderer", "setYAxisValues curAxisMaximum is " + f + " yAxisMaxValues is " + f2);
        if (f == f2) {
            return;
        }
        this.mChart.get().addViewportJob(new AnimatedVerticalViewJob(this.mChart.get(), f, f2, fArr, AnimatorUtil.getHomeCardAnimateDur()));
    }

    public void setInterval(float f, boolean z) {
        setInterval(f);
        this.customLabelCount = z;
    }

    public void setLineEndPos(LinePosition linePosition, float f) {
        this.lineEndPosition = linePosition;
        this.lineEndValue = f;
    }

    public void setLineStartPos(LinePosition linePosition, float f) {
        this.lineStartPosition = linePosition;
        this.lineStartValue = f;
    }

    public BaseYAxisRenderer(BarLineChartBase barLineChartBase, ViewPortHandler viewPortHandler, YAxis yAxis, Transformer transformer) {
        super(viewPortHandler, yAxis, transformer);
        this.limitLabelYList = new ArrayList<>();
        this.limitLineStyleSameAsGrid = false;
        this.limitLabelStyleSameAsAxis = false;
        this.limitStyleSameAsDefault = false;
        this.useDefaultLabelPosition = false;
        this.useLimitLabelBottomAndTop = false;
        LinePosition linePosition = LinePosition.DEFAULT;
        this.lineStartPosition = linePosition;
        this.lineEndPosition = linePosition;
        this.lineStartValue = 0.0f;
        this.lineEndValue = 0.0f;
        this.lineStartPosInPx = -1.0f;
        this.lineEndPosInPx = -1.0f;
        this.interval = -1.0f;
        this.customInterval = false;
        this.customLabelCount = false;
        this.tempPaint = new Paint();
        this.mLimitTextPaint = new Paint();
        this.useYLabelsInsideFormat = false;
        this.mChart = new WeakReference<>(barLineChartBase);
    }
}
