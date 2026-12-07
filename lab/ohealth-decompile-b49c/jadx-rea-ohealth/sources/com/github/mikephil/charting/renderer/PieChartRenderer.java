package com.github.mikephil.charting.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes9.dex */
public class PieChartRenderer extends DataRenderer {
    protected Canvas mBitmapCanvas;
    private RectF mCenterTextLastBounds;
    private CharSequence mCenterTextLastValue;
    private StaticLayout mCenterTextLayout;
    private TextPaint mCenterTextPaint;
    protected PieChart mChart;
    protected WeakReference<Bitmap> mDrawBitmap;
    protected Path mDrawCenterTextPathBuffer;
    protected RectF mDrawHighlightedRectF;
    private Paint mEntryLabelsPaint;
    private Path mHoleCirclePath;
    protected Paint mHolePaint;
    private RectF mInnerRectBuffer;
    private Path mPathBuffer;
    private RectF[] mRectBuffer;
    protected Paint mTransparentCirclePaint;
    protected Paint mValueLinePaint;

    public PieChartRenderer(PieChart pieChart, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(chartAnimator, viewPortHandler);
        this.mCenterTextLastBounds = new RectF();
        this.mRectBuffer = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.mPathBuffer = new Path();
        this.mInnerRectBuffer = new RectF();
        this.mHoleCirclePath = new Path();
        this.mDrawCenterTextPathBuffer = new Path();
        this.mDrawHighlightedRectF = new RectF();
        this.mChart = pieChart;
        Paint paint = new Paint(1);
        this.mHolePaint = paint;
        paint.setColor(-1);
        Paint paint2 = this.mHolePaint;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.mTransparentCirclePaint = paint3;
        paint3.setColor(-1);
        this.mTransparentCirclePaint.setStyle(style);
        this.mTransparentCirclePaint.setAlpha(105);
        TextPaint textPaint = new TextPaint(1);
        this.mCenterTextPaint = textPaint;
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mCenterTextPaint.setTextSize(Utils.convertDpToPixel(12.0f));
        this.mValuePaint.setTextSize(Utils.convertDpToPixel(13.0f));
        this.mValuePaint.setColor(-1);
        Paint paint4 = this.mValuePaint;
        Paint.Align align = Paint.Align.CENTER;
        paint4.setTextAlign(align);
        Paint paint5 = new Paint(1);
        this.mEntryLabelsPaint = paint5;
        paint5.setColor(-1);
        this.mEntryLabelsPaint.setTextAlign(align);
        this.mEntryLabelsPaint.setTextSize(Utils.convertDpToPixel(13.0f));
        Paint paint6 = new Paint(1);
        this.mValueLinePaint = paint6;
        paint6.setStyle(Paint.Style.STROKE);
    }

    public float calculateMinimumRadiusForSpacedSlice(MPPointF mPPointF, float f, float f2, float f3, float f4, float f5, float f6) {
        double d = (f5 + f6) * 0.017453292f;
        float fCos = mPPointF.x + (((float) Math.cos(d)) * f);
        float fSin = mPPointF.y + (((float) Math.sin(d)) * f);
        double d2 = (f5 + (f6 / 2.0f)) * 0.017453292f;
        return (float) ((f - ((float) ((Math.sqrt(Math.pow(fCos - f3, 2.0d) + Math.pow(fSin - f4, 2.0d)) / 2.0d) * Math.tan(((180.0d - f2) / 2.0d) * 0.017453292519943295d)))) - Math.sqrt(Math.pow((mPPointF.x + (((float) Math.cos(d2)) * f)) - ((fCos + f3) / 2.0f), 2.0d) + Math.pow((mPPointF.y + (((float) Math.sin(d2)) * f)) - ((fSin + f4) / 2.0f), 2.0d)));
    }

    public void drawCenterText(Canvas canvas) {
        CharSequence centerText = this.mChart.getCenterText();
        if (!this.mChart.isDrawCenterTextEnabled() || centerText == null) {
            return;
        }
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        MPPointF centerTextOffset = this.mChart.getCenterTextOffset();
        float f = centerCircleBox.x + centerTextOffset.x;
        float f2 = centerCircleBox.y + centerTextOffset.y;
        float radius = (!this.mChart.isDrawHoleEnabled() || this.mChart.isDrawSlicesUnderHoleEnabled()) ? this.mChart.getRadius() : this.mChart.getRadius() * (this.mChart.getHoleRadius() / 100.0f);
        RectF[] rectFArr = this.mRectBuffer;
        RectF rectF = rectFArr[0];
        rectF.left = f - radius;
        rectF.top = f2 - radius;
        rectF.right = f + radius;
        rectF.bottom = f2 + radius;
        RectF rectF2 = rectFArr[1];
        rectF2.set(rectF);
        float centerTextRadiusPercent = this.mChart.getCenterTextRadiusPercent() / 100.0f;
        if (centerTextRadiusPercent > AudioStats.AUDIO_AMPLITUDE_NONE) {
            rectF2.inset((rectF2.width() - (rectF2.width() * centerTextRadiusPercent)) / 2.0f, (rectF2.height() - (rectF2.height() * centerTextRadiusPercent)) / 2.0f);
        }
        if (!centerText.equals(this.mCenterTextLastValue) || !rectF2.equals(this.mCenterTextLastBounds)) {
            this.mCenterTextLastBounds.set(rectF2);
            this.mCenterTextLastValue = centerText;
            this.mCenterTextLayout = new StaticLayout(centerText, 0, centerText.length(), this.mCenterTextPaint, (int) Math.max(Math.ceil(this.mCenterTextLastBounds.width()), 1.0d), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        float height = this.mCenterTextLayout.getHeight();
        canvas.save();
        Path path = this.mDrawCenterTextPathBuffer;
        path.reset();
        path.addOval(rectF, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.translate(rectF2.left, rectF2.top + ((rectF2.height() - height) / 2.0f));
        this.mCenterTextLayout.draw(canvas);
        canvas.restore();
        MPPointF.recycleInstance(centerCircleBox);
        MPPointF.recycleInstance(centerTextOffset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        int chartWidth = (int) this.mViewPortHandler.getChartWidth();
        int chartHeight = (int) this.mViewPortHandler.getChartHeight();
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        Bitmap bitmapCreateBitmap = weakReference == null ? null : weakReference.get();
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != chartWidth || bitmapCreateBitmap.getHeight() != chartHeight) {
            if (chartWidth <= 0 || chartHeight <= 0) {
                return;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(chartWidth, chartHeight, Bitmap.Config.ARGB_4444);
            this.mDrawBitmap = new WeakReference<>(bitmapCreateBitmap);
            this.mBitmapCanvas = new Canvas(bitmapCreateBitmap);
        }
        bitmapCreateBitmap.eraseColor(0);
        for (IPieDataSet iPieDataSet : ((PieData) this.mChart.getData()).getDataSets()) {
            if (iPieDataSet.isVisible() && iPieDataSet.getEntryCount() > 0) {
                drawDataSet(canvas, iPieDataSet);
            }
        }
    }

    public void drawDataSet(Canvas canvas, IPieDataSet iPieDataSet) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        int i2;
        RectF rectF;
        int i3;
        float f6;
        RectF rectF2;
        float f7;
        float f8;
        int i4;
        int i5;
        float fMax;
        PieChartRenderer pieChartRenderer = this;
        IPieDataSet iPieDataSet2 = iPieDataSet;
        float rotationAngle = pieChartRenderer.mChart.getRotationAngle();
        float phaseX = pieChartRenderer.mAnimator.getPhaseX();
        float phaseY = pieChartRenderer.mAnimator.getPhaseY();
        RectF circleBox = pieChartRenderer.mChart.getCircleBox();
        int entryCount = iPieDataSet2.getEntryCount();
        float[] drawAngles = pieChartRenderer.mChart.getDrawAngles();
        MPPointF centerCircleBox = pieChartRenderer.mChart.getCenterCircleBox();
        float radius = pieChartRenderer.mChart.getRadius();
        boolean z = pieChartRenderer.mChart.isDrawHoleEnabled() && !pieChartRenderer.mChart.isDrawSlicesUnderHoleEnabled();
        float holeRadius = z ? (pieChartRenderer.mChart.getHoleRadius() / 100.0f) * radius : 0.0f;
        float holeRadius2 = (radius - ((pieChartRenderer.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        RectF rectF3 = new RectF();
        boolean z2 = z && pieChartRenderer.mChart.isDrawRoundedSlicesEnabled();
        int i6 = 0;
        for (int i7 = 0; i7 < entryCount; i7++) {
            if (Math.abs(iPieDataSet2.getEntryForIndex(i7).getY()) > Utils.FLOAT_EPSILON) {
                i6++;
            }
        }
        float sliceSpace = i6 <= 1 ? 0.0f : pieChartRenderer.getSliceSpace(iPieDataSet2);
        float f9 = 0.0f;
        int i8 = 0;
        while (i8 < entryCount) {
            float f10 = drawAngles[i8];
            float fAbs = Math.abs(iPieDataSet2.getEntryForIndex(i8).getY());
            float f11 = Utils.FLOAT_EPSILON;
            if (fAbs > f11 && (!pieChartRenderer.mChart.needsHighlight(i8) || z2)) {
                boolean z3 = sliceSpace > 0.0f && f10 <= 180.0f;
                f = holeRadius;
                pieChartRenderer.mRenderPaint.setColor(iPieDataSet2.getColor(i8));
                float f12 = i6 == 1 ? 0.0f : sliceSpace / (radius * 0.017453292f);
                float f13 = rotationAngle + ((f9 + (f12 / 2.0f)) * phaseY);
                float f14 = (f10 - f12) * phaseY;
                if (f14 < 0.0f) {
                    f14 = 0.0f;
                }
                int i9 = i8;
                pieChartRenderer.mPathBuffer.reset();
                if (z2) {
                    float f15 = radius - holeRadius2;
                    i = i6;
                    double d = f13 * 0.017453292f;
                    float fCos = centerCircleBox.x + (((float) Math.cos(d)) * f15);
                    float fSin = centerCircleBox.y + (f15 * ((float) Math.sin(d)));
                    f2 = rotationAngle;
                    rectF3.set(fCos - holeRadius2, fSin - holeRadius2, fCos + holeRadius2, fSin + holeRadius2);
                } else {
                    i = i6;
                    f2 = rotationAngle;
                }
                double d2 = f13 * 0.017453292f;
                float fCos2 = (((float) Math.cos(d2)) * radius) + centerCircleBox.x;
                float fSin2 = centerCircleBox.y + (((float) Math.sin(d2)) * radius);
                int i10 = (f14 > 360.0f ? 1 : (f14 == 360.0f ? 0 : -1));
                if (i10 < 0 || f14 % 360.0f > f11) {
                    f3 = fCos2;
                    f4 = fSin2;
                    f5 = 360.0f;
                    i2 = i10;
                    if (z2) {
                        pieChartRenderer.mPathBuffer.arcTo(rectF3, f13 + 180.0f, -180.0f);
                    }
                    pieChartRenderer.mPathBuffer.arcTo(circleBox, f13, f14);
                } else {
                    f5 = 360.0f;
                    f3 = fCos2;
                    f4 = fSin2;
                    i2 = i10;
                    pieChartRenderer.mPathBuffer.addCircle(centerCircleBox.x, centerCircleBox.y, radius, Path.Direction.CW);
                }
                RectF rectF4 = pieChartRenderer.mInnerRectBuffer;
                float f16 = centerCircleBox.x;
                float f17 = centerCircleBox.y;
                rectF4.set(f16 - f, f17 - f, f16 + f, f17 + f);
                if (!z || (f <= 0.0f && !z3)) {
                    pieChartRenderer = this;
                    rectF = rectF3;
                    float f18 = f14;
                    i3 = i9;
                    float f19 = f3;
                    float f20 = f4;
                    f6 = phaseX;
                    if (f18 % f5 > f11) {
                        if (z3) {
                            float fCalculateMinimumRadiusForSpacedSlice = pieChartRenderer.calculateMinimumRadiusForSpacedSlice(centerCircleBox, radius, f10 * phaseY, f19, f20, f13, f18);
                            double d3 = (f13 + (f18 / 2.0f)) * 0.017453292f;
                            pieChartRenderer.mPathBuffer.lineTo(centerCircleBox.x + (((float) Math.cos(d3)) * fCalculateMinimumRadiusForSpacedSlice), centerCircleBox.y + (fCalculateMinimumRadiusForSpacedSlice * ((float) Math.sin(d3))));
                        } else {
                            pieChartRenderer.mPathBuffer.lineTo(centerCircleBox.x, centerCircleBox.y);
                        }
                    }
                } else {
                    if (z3) {
                        i4 = 1;
                        rectF2 = rectF3;
                        f7 = f14;
                        i3 = i9;
                        f8 = f;
                        pieChartRenderer = this;
                        f6 = phaseX;
                        i5 = i;
                        float fCalculateMinimumRadiusForSpacedSlice2 = pieChartRenderer.calculateMinimumRadiusForSpacedSlice(centerCircleBox, radius, f10 * phaseY, f3, f4, f13, f7);
                        if (fCalculateMinimumRadiusForSpacedSlice2 < 0.0f) {
                            fCalculateMinimumRadiusForSpacedSlice2 = -fCalculateMinimumRadiusForSpacedSlice2;
                        }
                        fMax = Math.max(f8, fCalculateMinimumRadiusForSpacedSlice2);
                    } else {
                        pieChartRenderer = this;
                        rectF2 = rectF3;
                        f7 = f14;
                        i3 = i9;
                        f8 = f;
                        i4 = 1;
                        f6 = phaseX;
                        i5 = i;
                        fMax = f8;
                    }
                    float f21 = (i5 == i4 || fMax == 0.0f) ? 0.0f : sliceSpace / (fMax * 0.017453292f);
                    float f22 = f2 + ((f9 + (f21 / 2.0f)) * phaseY);
                    float f23 = (f10 - f21) * phaseY;
                    if (f23 < 0.0f) {
                        f23 = 0.0f;
                    }
                    float f24 = f22 + f23;
                    if (i2 < 0 || f7 % f5 > f11) {
                        if (z2) {
                            float f25 = radius - holeRadius2;
                            i = i5;
                            double d4 = f24 * 0.017453292f;
                            float fCos3 = centerCircleBox.x + (f25 * ((float) Math.cos(d4)));
                            float fSin3 = centerCircleBox.y + (((float) Math.sin(d4)) * f25);
                            rectF2.set(fCos3 - holeRadius2, fSin3 - holeRadius2, fCos3 + holeRadius2, fSin3 + holeRadius2);
                            pieChartRenderer.mPathBuffer.arcTo(rectF2, f24, 180.0f);
                            f = f8;
                        } else {
                            i = i5;
                            double d5 = f24 * 0.017453292f;
                            f = f8;
                            pieChartRenderer.mPathBuffer.lineTo(centerCircleBox.x + (((float) Math.cos(d5)) * fMax), centerCircleBox.y + (fMax * ((float) Math.sin(d5))));
                        }
                        pieChartRenderer.mPathBuffer.arcTo(pieChartRenderer.mInnerRectBuffer, f24, -f23);
                    } else {
                        pieChartRenderer.mPathBuffer.addCircle(centerCircleBox.x, centerCircleBox.y, fMax, Path.Direction.CCW);
                        f = f8;
                        i = i5;
                    }
                    rectF = rectF2;
                }
                pieChartRenderer.mPathBuffer.close();
                pieChartRenderer.mBitmapCanvas.drawPath(pieChartRenderer.mPathBuffer, pieChartRenderer.mRenderPaint);
                f9 += f10 * f6;
            } else {
                f9 += f10 * phaseX;
                rectF = rectF3;
                f = holeRadius;
                i3 = i8;
                i = i6;
                f2 = rotationAngle;
                f6 = phaseX;
            }
            i8 = i3 + 1;
            rectF3 = rectF;
            phaseX = f6;
            holeRadius = f;
            rotationAngle = f2;
            i6 = i;
            iPieDataSet2 = iPieDataSet;
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    public void drawEntryLabel(Canvas canvas, String str, float f, float f2) {
        canvas.drawText(str, f, f2, this.mEntryLabelsPaint);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas canvas) {
        drawHole(canvas);
        canvas.drawBitmap(this.mDrawBitmap.get(), 0.0f, 0.0f, (Paint) null);
        drawCenterText(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        IPieDataSet dataSetByIndex;
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF;
        float fCalculateMinimumRadiusForSpacedSlice;
        float f8;
        float fMax;
        Highlight[] highlightArr2 = highlightArr;
        boolean z = this.mChart.isDrawHoleEnabled() && !this.mChart.isDrawSlicesUnderHoleEnabled();
        if (z && this.mChart.isDrawRoundedSlicesEnabled()) {
            return;
        }
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        float rotationAngle = this.mChart.getRotationAngle();
        float[] drawAngles = this.mChart.getDrawAngles();
        float[] absoluteAngles = this.mChart.getAbsoluteAngles();
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        float radius = this.mChart.getRadius();
        float f9 = 0.0f;
        float holeRadius = z ? (this.mChart.getHoleRadius() / 100.0f) * radius : 0.0f;
        RectF rectF2 = this.mDrawHighlightedRectF;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        int i2 = 0;
        while (i2 < highlightArr2.length) {
            int x = (int) highlightArr2[i2].getX();
            float f10 = f9;
            if (x < drawAngles.length && (dataSetByIndex = ((PieData) this.mChart.getData()).getDataSetByIndex(highlightArr2[i2].getDataSetIndex())) != null && dataSetByIndex.isHighlightEnabled()) {
                int entryCount = dataSetByIndex.getEntryCount();
                int i3 = 0;
                for (int i4 = 0; i4 < entryCount; i4++) {
                    if (Math.abs(dataSetByIndex.getEntryForIndex(i4).getY()) > Utils.FLOAT_EPSILON) {
                        i3++;
                    }
                }
                float f11 = x == 0 ? f10 : absoluteAngles[x - 1] * phaseX;
                float sliceSpace = i3 <= 1 ? f10 : dataSetByIndex.getSliceSpace();
                float f12 = drawAngles[x];
                float f13 = radius;
                float selectionShift = dataSetByIndex.getSelectionShift();
                float f14 = holeRadius;
                float f15 = f13 + selectionShift;
                i = i2;
                rectF2.set(this.mChart.getCircleBox());
                float f16 = -selectionShift;
                rectF2.inset(f16, f16);
                boolean z2 = sliceSpace > f10 && f12 <= 180.0f;
                this.mRenderPaint.setColor(dataSetByIndex.getColor(x));
                float f17 = i3 == 1 ? f10 : sliceSpace / (f13 * 0.017453292f);
                float f18 = i3 == 1 ? f10 : sliceSpace / (f15 * 0.017453292f);
                float f19 = (((f17 / 2.0f) + f11) * phaseY) + rotationAngle;
                float f20 = (f12 - f17) * phaseY;
                float f21 = f20 < f10 ? f10 : f20;
                float f22 = (((f18 / 2.0f) + f11) * phaseY) + rotationAngle;
                float f23 = (f12 - f18) * phaseY;
                if (f23 < f10) {
                    f23 = f10;
                }
                this.mPathBuffer.reset();
                if (f21 < 360.0f || f21 % 360.0f > Utils.FLOAT_EPSILON) {
                    f = f21;
                    f2 = f11;
                    f3 = sliceSpace;
                    double d = f22 * 0.017453292f;
                    this.mPathBuffer.moveTo(centerCircleBox.x + (((float) Math.cos(d)) * f15), centerCircleBox.y + (((float) Math.sin(d)) * f15));
                    this.mPathBuffer.arcTo(rectF2, f22, f23);
                } else {
                    f = f21;
                    this.mPathBuffer.addCircle(centerCircleBox.x, centerCircleBox.y, f15, Path.Direction.CW);
                    f2 = f11;
                    f3 = sliceSpace;
                }
                if (z2) {
                    double d2 = f19 * 0.017453292f;
                    float fCos = (((float) Math.cos(d2)) * f13) + centerCircleBox.x;
                    float fSin = centerCircleBox.y + (((float) Math.sin(d2)) * f13);
                    f5 = f13;
                    rectF = rectF2;
                    f4 = f10;
                    f6 = f14;
                    f7 = f19;
                    fCalculateMinimumRadiusForSpacedSlice = calculateMinimumRadiusForSpacedSlice(centerCircleBox, f5, f12 * phaseY, fCos, fSin, f7, f);
                } else {
                    f4 = f10;
                    f5 = f13;
                    f6 = f14;
                    f7 = f19;
                    rectF = rectF2;
                    fCalculateMinimumRadiusForSpacedSlice = f4;
                }
                RectF rectF3 = this.mInnerRectBuffer;
                float f24 = centerCircleBox.x;
                f10 = f4;
                float f25 = centerCircleBox.y;
                f8 = f5;
                rectF3.set(f24 - f6, f25 - f6, f24 + f6, f25 + f6);
                if (z && (f6 > f10 || z2)) {
                    if (z2) {
                        if (fCalculateMinimumRadiusForSpacedSlice < f10) {
                            fCalculateMinimumRadiusForSpacedSlice = -fCalculateMinimumRadiusForSpacedSlice;
                        }
                        fMax = Math.max(f6, fCalculateMinimumRadiusForSpacedSlice);
                    } else {
                        fMax = f6;
                    }
                    float f26 = (i3 == 1 || fMax == f10) ? f10 : f3 / (fMax * 0.017453292f);
                    float f27 = ((f2 + (f26 / 2.0f)) * phaseY) + rotationAngle;
                    float f28 = (f12 - f26) * phaseY;
                    if (f28 < f10) {
                        f28 = f10;
                    }
                    float f29 = f27 + f28;
                    if (f21 < 360.0f || f % 360.0f > Utils.FLOAT_EPSILON) {
                        double d3 = f29 * 0.017453292f;
                        this.mPathBuffer.lineTo(centerCircleBox.x + (((float) Math.cos(d3)) * fMax), centerCircleBox.y + (fMax * ((float) Math.sin(d3))));
                        this.mPathBuffer.arcTo(this.mInnerRectBuffer, f29, -f28);
                    } else {
                        this.mPathBuffer.addCircle(centerCircleBox.x, centerCircleBox.y, fMax, Path.Direction.CCW);
                    }
                } else if (f % 360.0f > Utils.FLOAT_EPSILON) {
                    if (z2) {
                        double d4 = (f7 + (f / 2.0f)) * 0.017453292f;
                        this.mPathBuffer.lineTo(centerCircleBox.x + (((float) Math.cos(d4)) * fCalculateMinimumRadiusForSpacedSlice), centerCircleBox.y + (fCalculateMinimumRadiusForSpacedSlice * ((float) Math.sin(d4))));
                    } else {
                        this.mPathBuffer.lineTo(centerCircleBox.x, centerCircleBox.y);
                    }
                }
                this.mPathBuffer.close();
                this.mBitmapCanvas.drawPath(this.mPathBuffer, this.mRenderPaint);
            } else {
                f8 = radius;
                f6 = holeRadius;
                rectF = rectF2;
                i = i2;
            }
            i2 = i + 1;
            f9 = f10;
            highlightArr2 = highlightArr;
            holeRadius = f6;
            rectF2 = rectF;
            radius = f8;
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    public void drawHole(Canvas canvas) {
        if (!this.mChart.isDrawHoleEnabled() || this.mBitmapCanvas == null) {
            return;
        }
        float radius = this.mChart.getRadius();
        float holeRadius = (this.mChart.getHoleRadius() / 100.0f) * radius;
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        if (Color.alpha(this.mHolePaint.getColor()) > 0) {
            this.mBitmapCanvas.drawCircle(centerCircleBox.x, centerCircleBox.y, holeRadius, this.mHolePaint);
        }
        if (Color.alpha(this.mTransparentCirclePaint.getColor()) > 0 && this.mChart.getTransparentCircleRadius() > this.mChart.getHoleRadius()) {
            int alpha = this.mTransparentCirclePaint.getAlpha();
            float transparentCircleRadius = radius * (this.mChart.getTransparentCircleRadius() / 100.0f);
            this.mTransparentCirclePaint.setAlpha((int) (alpha * this.mAnimator.getPhaseX() * this.mAnimator.getPhaseY()));
            this.mHoleCirclePath.reset();
            this.mHoleCirclePath.addCircle(centerCircleBox.x, centerCircleBox.y, transparentCircleRadius, Path.Direction.CW);
            this.mHoleCirclePath.addCircle(centerCircleBox.x, centerCircleBox.y, holeRadius, Path.Direction.CCW);
            this.mBitmapCanvas.drawPath(this.mHoleCirclePath, this.mTransparentCirclePaint);
            this.mTransparentCirclePaint.setAlpha(alpha);
        }
        MPPointF.recycleInstance(centerCircleBox);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawRoundedSlices(Canvas canvas) {
        float f;
        float f2;
        if (this.mChart.isDrawRoundedSlicesEnabled()) {
            IPieDataSet dataSet = ((PieData) this.mChart.getData()).getDataSet();
            if (dataSet.isVisible()) {
                float phaseX = this.mAnimator.getPhaseX();
                float phaseY = this.mAnimator.getPhaseY();
                MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
                float radius = this.mChart.getRadius();
                float holeRadius = (radius - ((this.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
                float[] drawAngles = this.mChart.getDrawAngles();
                float rotationAngle = this.mChart.getRotationAngle();
                int i = 0;
                while (i < dataSet.getEntryCount()) {
                    float f3 = drawAngles[i];
                    if (Math.abs(dataSet.getEntryForIndex(i).getY()) > Utils.FLOAT_EPSILON) {
                        double d = radius - holeRadius;
                        double d2 = (rotationAngle + f3) * phaseY;
                        f = phaseX;
                        f2 = phaseY;
                        float fCos = (float) (centerCircleBox.x + (Math.cos(Math.toRadians(d2)) * d));
                        float fSin = (float) ((d * Math.sin(Math.toRadians(d2))) + centerCircleBox.y);
                        this.mRenderPaint.setColor(dataSet.getColor(i));
                        this.mBitmapCanvas.drawCircle(fCos, fSin, holeRadius, this.mRenderPaint);
                    } else {
                        f = phaseX;
                        f2 = phaseY;
                    }
                    rotationAngle += f3 * f;
                    i++;
                    phaseX = f;
                    phaseY = f2;
                }
                MPPointF.recycleInstance(centerCircleBox);
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValue(Canvas canvas, String str, float f, float f2, int i) {
        this.mValuePaint.setColor(i);
        canvas.drawText(str, f, f2, this.mValuePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x007e A[PHI: r3
  0x007e: PHI (r3v5 float) = (r3v4 float), (r3v42 float), (r3v42 float) binds: [B:3:0x0051, B:5:0x005e, B:7:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawValues(Canvas canvas) {
        float f;
        float f2;
        List<IPieDataSet> list;
        int i;
        float f3;
        float[] fArr;
        float[] fArr2;
        float f4;
        float f5;
        PieDataSet.ValuePosition valuePosition;
        PieDataSet.ValuePosition valuePosition2;
        float fAbs;
        PieDataSet.ValuePosition valuePosition3;
        float f6;
        float f7;
        float f8;
        String str;
        float f9;
        boolean z;
        MPPointF mPPointF;
        float f10;
        IPieDataSet iPieDataSet;
        String str2;
        PieChartRenderer pieChartRenderer = this;
        MPPointF centerCircleBox = pieChartRenderer.mChart.getCenterCircleBox();
        float radius = pieChartRenderer.mChart.getRadius();
        float rotationAngle = pieChartRenderer.mChart.getRotationAngle();
        float[] drawAngles = pieChartRenderer.mChart.getDrawAngles();
        float[] absoluteAngles = pieChartRenderer.mChart.getAbsoluteAngles();
        float phaseX = pieChartRenderer.mAnimator.getPhaseX();
        float phaseY = pieChartRenderer.mAnimator.getPhaseY();
        float holeRadius = (radius - ((pieChartRenderer.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        float holeRadius2 = pieChartRenderer.mChart.getHoleRadius() / 100.0f;
        float f11 = (radius / 10.0f) * 3.6f;
        if (pieChartRenderer.mChart.isDrawHoleEnabled()) {
            f11 = (radius - (radius * holeRadius2)) / 2.0f;
            if (pieChartRenderer.mChart.isDrawSlicesUnderHoleEnabled() || !pieChartRenderer.mChart.isDrawRoundedSlicesEnabled()) {
                f = 100.0f;
                f2 = 2.0f;
            } else {
                f = 100.0f;
                f2 = 2.0f;
                rotationAngle = (float) (rotationAngle + ((holeRadius * 360.0f) / (radius * 6.283185307179586d)));
            }
        }
        float f12 = rotationAngle;
        float f13 = radius - f11;
        PieData pieData = (PieData) pieChartRenderer.mChart.getData();
        List<IPieDataSet> dataSets = pieData.getDataSets();
        float yValueSum = pieData.getYValueSum();
        boolean zIsDrawEntryLabelsEnabled = pieChartRenderer.mChart.isDrawEntryLabelsEnabled();
        canvas.save();
        float fConvertDpToPixel = Utils.convertDpToPixel(5.0f);
        int i2 = 0;
        int i3 = 0;
        while (i2 < dataSets.size()) {
            IPieDataSet iPieDataSet2 = dataSets.get(i2);
            boolean zIsDrawValuesEnabled = iPieDataSet2.isDrawValuesEnabled();
            if (zIsDrawValuesEnabled || zIsDrawEntryLabelsEnabled) {
                PieDataSet.ValuePosition xValuePosition = iPieDataSet2.getXValuePosition();
                PieDataSet.ValuePosition yValuePosition = iPieDataSet2.getYValuePosition();
                pieChartRenderer.applyValueTextStyle(iPieDataSet2);
                list = dataSets;
                i = i2;
                float fCalcTextHeight = Utils.calcTextHeight(pieChartRenderer.mValuePaint, "Q") + Utils.convertDpToPixel(4.0f);
                ValueFormatter valueFormatter = iPieDataSet2.getValueFormatter();
                int entryCount = iPieDataSet2.getEntryCount();
                int i4 = i3;
                f3 = radius;
                pieChartRenderer.mValueLinePaint.setColor(iPieDataSet2.getValueLineColor());
                pieChartRenderer.mValueLinePaint.setStrokeWidth(Utils.convertDpToPixel(iPieDataSet2.getValueLineWidth()));
                float sliceSpace = pieChartRenderer.getSliceSpace(iPieDataSet2);
                MPPointF mPPointF2 = MPPointF.getInstance(iPieDataSet2.getIconsOffset());
                mPPointF2.x = Utils.convertDpToPixel(mPPointF2.x);
                mPPointF2.y = Utils.convertDpToPixel(mPPointF2.y);
                int i5 = 0;
                while (i5 < entryCount) {
                    float[] fArr3 = drawAngles;
                    PieEntry entryForIndex = iPieDataSet2.getEntryForIndex(i5);
                    int i6 = entryCount;
                    float f14 = f12 + (((i4 == 0 ? 0.0f : absoluteAngles[i4 - 1] * phaseX) + ((fArr3[i4] - ((sliceSpace / (f13 * 0.017453292f)) / f2)) / f2)) * phaseY);
                    MPPointF mPPointF3 = mPPointF2;
                    String pieLabel = valueFormatter.getPieLabel(pieChartRenderer.mChart.isUsePercentValuesEnabled() ? (entryForIndex.getY() / yValueSum) * f : entryForIndex.getY(), entryForIndex);
                    String label = entryForIndex.getLabel();
                    ValueFormatter valueFormatter2 = valueFormatter;
                    float[] fArr4 = absoluteAngles;
                    double d = f14 * 0.017453292f;
                    float fCos = (float) Math.cos(d);
                    float fSin = (float) Math.sin(d);
                    boolean z2 = zIsDrawEntryLabelsEnabled && xValuePosition == PieDataSet.ValuePosition.OUTSIDE_SLICE;
                    boolean z3 = zIsDrawValuesEnabled && yValuePosition == PieDataSet.ValuePosition.OUTSIDE_SLICE;
                    boolean z4 = zIsDrawEntryLabelsEnabled && xValuePosition == PieDataSet.ValuePosition.INSIDE_SLICE;
                    boolean z5 = zIsDrawValuesEnabled && yValuePosition == PieDataSet.ValuePosition.INSIDE_SLICE;
                    if (z2 || z3) {
                        float valueLinePart1Length = iPieDataSet2.getValueLinePart1Length();
                        float valueLinePart2Length = iPieDataSet2.getValueLinePart2Length();
                        float valueLinePart1OffsetPercentage = iPieDataSet2.getValueLinePart1OffsetPercentage() / f;
                        if (pieChartRenderer.mChart.isDrawHoleEnabled()) {
                            float f15 = f3 * holeRadius2;
                            f5 = ((f3 - f15) * valueLinePart1OffsetPercentage) + f15;
                        } else {
                            f5 = f3 * valueLinePart1OffsetPercentage;
                        }
                        if (iPieDataSet2.isValueLineVariableLength()) {
                            valuePosition = xValuePosition;
                            valuePosition2 = yValuePosition;
                            fAbs = valueLinePart2Length * f13 * ((float) Math.abs(Math.sin(d)));
                        } else {
                            valuePosition = xValuePosition;
                            valuePosition2 = yValuePosition;
                            fAbs = valueLinePart2Length * f13;
                        }
                        float f16 = centerCircleBox.x;
                        float f17 = (f5 * fCos) + f16;
                        valuePosition3 = valuePosition;
                        float f18 = centerCircleBox.y;
                        float f19 = (f5 * fSin) + f18;
                        float f20 = (valueLinePart1Length + 1.0f) * f13;
                        float f21 = (f20 * fCos) + f16;
                        float f22 = (f20 * fSin) + f18;
                        double d2 = f14 % 360.0d;
                        if (d2 < 90.0d || d2 > 270.0d) {
                            f6 = f21 + fAbs;
                            Paint paint = pieChartRenderer.mValuePaint;
                            Paint.Align align = Paint.Align.LEFT;
                            paint.setTextAlign(align);
                            if (z2) {
                                pieChartRenderer.mEntryLabelsPaint.setTextAlign(align);
                            }
                            f7 = f6 + fConvertDpToPixel;
                        } else {
                            f6 = f21 - fAbs;
                            Paint paint2 = pieChartRenderer.mValuePaint;
                            Paint.Align align2 = Paint.Align.RIGHT;
                            paint2.setTextAlign(align2);
                            if (z2) {
                                pieChartRenderer.mEntryLabelsPaint.setTextAlign(align2);
                            }
                            f7 = f6 - fConvertDpToPixel;
                        }
                        float f23 = f6;
                        float f24 = f7;
                        if (iPieDataSet2.getValueLineColor() != 1122867) {
                            if (iPieDataSet2.isUsingSliceColorAsValueLineColor()) {
                                pieChartRenderer.mValueLinePaint.setColor(iPieDataSet2.getColor(i5));
                            }
                            z = z2;
                            mPPointF = mPPointF3;
                            f10 = fSin;
                            iPieDataSet = iPieDataSet2;
                            f8 = phaseX;
                            str = label;
                            canvas.drawLine(f17, f19, f21, f22, pieChartRenderer.mValueLinePaint);
                            f9 = f22;
                            canvas.drawLine(f21, f9, f23, f22, pieChartRenderer.mValueLinePaint);
                        } else {
                            f8 = phaseX;
                            str = label;
                            f9 = f22;
                            z = z2;
                            mPPointF = mPPointF3;
                            f10 = fSin;
                            iPieDataSet = iPieDataSet2;
                        }
                        if (z && z3) {
                            float f25 = f9;
                            str2 = pieLabel;
                            pieChartRenderer.drawValue(canvas, str2, f24, f25, iPieDataSet.getValueTextColor(i5));
                            if (i5 < pieData.getEntryCount() && str != null) {
                                pieChartRenderer.drawEntryLabel(canvas, str, f24, f25 + fCalcTextHeight);
                            }
                        } else {
                            str2 = pieLabel;
                            if (z) {
                                if (i5 < pieData.getEntryCount() && str != null) {
                                    pieChartRenderer.drawEntryLabel(canvas, str, f24, f9 + (fCalcTextHeight / f2));
                                }
                            } else if (z3) {
                                pieChartRenderer.drawValue(canvas, str2, f24, f9 + (fCalcTextHeight / f2), iPieDataSet.getValueTextColor(i5));
                            }
                        }
                    } else {
                        valuePosition3 = xValuePosition;
                        valuePosition2 = yValuePosition;
                        f8 = phaseX;
                        mPPointF = mPPointF3;
                        str2 = pieLabel;
                        str = label;
                        f10 = fSin;
                        iPieDataSet = iPieDataSet2;
                    }
                    if (z4 || z5) {
                        float f26 = centerCircleBox.x + (f13 * fCos);
                        float f27 = centerCircleBox.y + (f13 * f10);
                        pieChartRenderer.mValuePaint.setTextAlign(Paint.Align.CENTER);
                        if (z4 && z5) {
                            pieChartRenderer.drawValue(canvas, str2, f26, f27, iPieDataSet.getValueTextColor(i5));
                            if (i5 < pieData.getEntryCount() && str != null) {
                                pieChartRenderer.drawEntryLabel(canvas, str, f26, f27 + fCalcTextHeight);
                            }
                        } else if (z4) {
                            if (i5 < pieData.getEntryCount() && str != null) {
                                pieChartRenderer.drawEntryLabel(canvas, str, f26, f27 + (fCalcTextHeight / f2));
                            }
                        } else if (z5) {
                            pieChartRenderer.drawValue(canvas, str2, f26, f27 + (fCalcTextHeight / f2), iPieDataSet.getValueTextColor(i5));
                        }
                    }
                    if (entryForIndex.getIcon() != null && iPieDataSet.isDrawIconsEnabled()) {
                        Drawable icon = entryForIndex.getIcon();
                        float f28 = mPPointF.y;
                        Utils.drawImage(canvas, icon, (int) (((f13 + f28) * fCos) + centerCircleBox.x), (int) (((f28 + f13) * f10) + centerCircleBox.y + mPPointF.x), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                    }
                    i4++;
                    i5++;
                    pieChartRenderer = this;
                    iPieDataSet2 = iPieDataSet;
                    mPPointF2 = mPPointF;
                    drawAngles = fArr3;
                    entryCount = i6;
                    absoluteAngles = fArr4;
                    valueFormatter = valueFormatter2;
                    xValuePosition = valuePosition3;
                    yValuePosition = valuePosition2;
                    phaseX = f8;
                }
                fArr = drawAngles;
                fArr2 = absoluteAngles;
                f4 = phaseX;
                MPPointF.recycleInstance(mPPointF2);
                i3 = i4;
            } else {
                list = dataSets;
                i = i2;
                f3 = radius;
                fArr = drawAngles;
                fArr2 = absoluteAngles;
                f4 = phaseX;
            }
            i2 = i + 1;
            pieChartRenderer = this;
            dataSets = list;
            radius = f3;
            drawAngles = fArr;
            absoluteAngles = fArr2;
            phaseX = f4;
        }
        MPPointF.recycleInstance(centerCircleBox);
        canvas.restore();
    }

    public TextPaint getPaintCenterText() {
        return this.mCenterTextPaint;
    }

    public Paint getPaintEntryLabels() {
        return this.mEntryLabelsPaint;
    }

    public Paint getPaintHole() {
        return this.mHolePaint;
    }

    public Paint getPaintTransparentCircle() {
        return this.mTransparentCirclePaint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getSliceSpace(IPieDataSet iPieDataSet) {
        if (iPieDataSet.isAutomaticallyDisableSliceSpacingEnabled() && iPieDataSet.getSliceSpace() / this.mViewPortHandler.getSmallestContentExtension() > (iPieDataSet.getYMin() / ((PieData) this.mChart.getData()).getYValueSum()) * 2.0f) {
            return 0.0f;
        }
        return iPieDataSet.getSliceSpace();
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
    }

    public void releaseBitmap() {
        Canvas canvas = this.mBitmapCanvas;
        if (canvas != null) {
            canvas.setBitmap(null);
            this.mBitmapCanvas = null;
        }
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        if (weakReference != null) {
            Bitmap bitmap = weakReference.get();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.mDrawBitmap.clear();
            this.mDrawBitmap = null;
        }
    }
}
