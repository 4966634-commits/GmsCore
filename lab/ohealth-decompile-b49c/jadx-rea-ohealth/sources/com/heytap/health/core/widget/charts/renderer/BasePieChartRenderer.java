package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.github.mikephil.charting.renderer.PieChartRenderer;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b&\u0018\u0000 U2\u00020\u0001:\u0001UB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:H\u0014J8\u0010;\u001a\u0002062\u0006\u00109\u001a\u00020:2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@H&J \u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010E\u001a\u00020@H\u0016J0\u0010F\u001a\u0002062\u0006\u0010G\u001a\u0002082\u0006\u0010H\u001a\u0002002\u0006\u0010=\u001a\u00020\f2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0016J`\u0010I\u001a\u0002062\u0006\u0010G\u001a\u0002082\u0006\u0010H\u001a\u0002002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020@2\u0006\u0010M\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010N\u001a\u00020@2\u0006\u0010O\u001a\u00020@2\u0006\u0010P\u001a\u00020@2\u0006\u0010Q\u001a\u00020K2\u0006\u0010R\u001a\u00020KH\u0016J\b\u0010S\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010T\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016R\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aR\u001a\u0010/\u001a\u000200X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006V"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/BasePieChartRenderer;", "Lcom/github/mikephil/charting/renderer/PieChartRenderer;", "chart", "Lcom/github/mikephil/charting/charts/PieChart;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/charts/PieChart;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "mRectBuffer", "", "Landroid/graphics/RectF;", "getMRectBuffer", "()[Landroid/graphics/RectF;", "setMRectBuffer", "([Landroid/graphics/RectF;)V", "[Landroid/graphics/RectF;", "mCenterTextLastValue", "", "getMCenterTextLastValue", "()Ljava/lang/CharSequence;", "setMCenterTextLastValue", "(Ljava/lang/CharSequence;)V", "mCenterTextLastBounds", "getMCenterTextLastBounds", "()Landroid/graphics/RectF;", "setMCenterTextLastBounds", "(Landroid/graphics/RectF;)V", "mCenterTextLayout", "Landroid/text/StaticLayout;", "getMCenterTextLayout", "()Landroid/text/StaticLayout;", "setMCenterTextLayout", "(Landroid/text/StaticLayout;)V", "mCenterTextPaint", "Landroid/text/TextPaint;", "getMCenterTextPaint", "()Landroid/text/TextPaint;", "setMCenterTextPaint", "(Landroid/text/TextPaint;)V", "mPathBuffer", "Landroid/graphics/Path;", "getMPathBuffer", "()Landroid/graphics/Path;", "mInnerRectBuffer", "getMInnerRectBuffer", "mEntryLabelsPaint", "Landroid/graphics/Paint;", "getMEntryLabelsPaint", "()Landroid/graphics/Paint;", "setMEntryLabelsPaint", "(Landroid/graphics/Paint;)V", "drawDataSet", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/IPieDataSet;", "drawRealDataSet", "circleBox", TtmlNode.CENTER, "Lcom/github/mikephil/charting/utils/MPPointF;", "radius", "", "innerRadius", "rotationAngle", "getSliceAngle", "sliceSpace", "angle", "drawRingBg", "canvas", "paint", "drawSliceAngle", "isDrawRoundSlices", "", "circlePosX", "circlePosY", "littleRadius", "startAngle", "swipeAngle", "topOut", "bottomOut", "getCenterTextLayout", "drawValues", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class BasePieChartRenderer extends PieChartRenderer {

    @NotNull
    public static final String TAG = "BasePieChartRenderer";

    @NotNull
    private RectF mCenterTextLastBounds;

    @Nullable
    private CharSequence mCenterTextLastValue;

    @Nullable
    private StaticLayout mCenterTextLayout;

    @NotNull
    private TextPaint mCenterTextPaint;

    @NotNull
    private Paint mEntryLabelsPaint;

    @NotNull
    private final RectF mInnerRectBuffer;

    @NotNull
    private final Path mPathBuffer;

    @NotNull
    private RectF[] mRectBuffer;

    public BasePieChartRenderer(@Nullable PieChart pieChart, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(pieChart, chartAnimator, viewPortHandler);
        this.mRectBuffer = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.mCenterTextLastBounds = new RectF();
        this.mCenterTextPaint = new TextPaint(1);
        this.mPathBuffer = new Path();
        this.mInnerRectBuffer = new RectF();
        this.mEntryLabelsPaint = new Paint(1);
        this.mCenterTextPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mCenterTextPaint.setTextSize(Utils.convertDpToPixel(12.0f));
        getMEntryLabelsPaint().setColor(-1);
        getMEntryLabelsPaint().setTextAlign(Paint.Align.CENTER);
        getMEntryLabelsPaint().setTextSize(Utils.convertDpToPixel(13.0f));
    }

    @Override // com.github.mikephil.charting.renderer.PieChartRenderer
    public void drawDataSet(@Nullable Canvas c, @NotNull IPieDataSet dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        float rotationAngle = this.mChart.getRotationAngle();
        RectF circleBox = this.mChart.getCircleBox();
        MPPointF centerCircleBox = this.mChart.getCenterCircleBox();
        float radius = this.mChart.getRadius();
        float holeRadius = (!this.mChart.isDrawHoleEnabled() || this.mChart.isDrawSlicesUnderHoleEnabled()) ? 0.0f : (this.mChart.getHoleRadius() / 100.0f) * radius;
        Intrinsics.checkNotNull(circleBox);
        Intrinsics.checkNotNull(centerCircleBox);
        drawRealDataSet(dataSet, circleBox, centerCircleBox, radius, holeRadius, rotationAngle);
        MPPointF.recycleInstance(centerCircleBox);
    }

    public abstract void drawRealDataSet(@NotNull IPieDataSet dataSet, @NotNull RectF circleBox, @NotNull MPPointF center, float radius, float innerRadius, float rotationAngle);

    public void drawRingBg(@NotNull Canvas canvas, @NotNull Paint paint, @NotNull RectF center, float radius, float innerRadius) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(center, "center");
        paint.setStyle(Paint.Style.STROKE);
        float f = radius - innerRadius;
        paint.setStrokeWidth(f);
        canvas.drawCircle(center.centerX(), center.centerY(), innerRadius + (f / 2), paint);
    }

    public void drawSliceAngle(@NotNull Canvas canvas, @NotNull Paint paint, boolean isDrawRoundSlices, float circlePosX, float circlePosY, float radius, float littleRadius, float startAngle, float swipeAngle, boolean topOut, boolean bottomOut) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        this.mPathBuffer.reset();
        f2b.c(TAG, "drawSliceAngle startAngle:" + startAngle + ",swipeAngle:" + swipeAngle + ",topOut:" + topOut + ",bottomOut:" + bottomOut);
        paint.setStyle(Paint.Style.FILL);
        this.mPathBuffer.addArc(new RectF(circlePosX - radius, circlePosY - radius, circlePosX + radius, circlePosY + radius), startAngle, swipeAngle);
        float f = (radius - littleRadius) / ((float) 2);
        float f2 = startAngle + swipeAngle;
        double d = (double) (f2 * 0.017453292f);
        double d2 = (double) (littleRadius + f);
        float fCos = circlePosX + ((float) (Math.cos(d) * d2));
        float fSin = circlePosY + ((float) (Math.sin(d) * d2));
        float f3 = bottomOut ? 180.0f : -180.0f;
        float f4 = topOut ? 180.0f : -180.0f;
        this.mPathBuffer.arcTo(new RectF(fCos - f, fSin - f, fCos + f, fSin + f), f2, f3);
        this.mPathBuffer.arcTo(new RectF(circlePosX - littleRadius, circlePosY - littleRadius, circlePosX + littleRadius, circlePosY + littleRadius), f2, -swipeAngle);
        double d3 = startAngle * 0.017453292f;
        float fCos2 = circlePosX + ((float) (Math.cos(d3) * d2));
        float fSin2 = circlePosY + ((float) (Math.sin(d3) * d2));
        this.mPathBuffer.arcTo(new RectF(fCos2 - f, fSin2 - f, fCos2 + f, fSin2 + f), startAngle + 180, f4);
        canvas.drawPath(this.mPathBuffer, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0085 A[PHI: r4
  0x0085: PHI (r4v5 float) = (r4v4 float), (r4v34 float), (r4v34 float) binds: [B:3:0x0058, B:5:0x0065, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.github.mikephil.charting.renderer.PieChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawValues(@NotNull Canvas c) {
        float f;
        float f2;
        float f3;
        float[] fArr;
        List<IPieDataSet> list;
        int i;
        int i2;
        float[] fArr2;
        float f4;
        float f5;
        PieDataSet.ValuePosition valuePosition;
        PieDataSet.ValuePosition valuePosition2;
        float fAbs;
        float f6;
        float f7;
        IPieDataSet iPieDataSet;
        float f8;
        float f9;
        boolean z;
        MPPointF mPPointF;
        String str;
        int i3;
        float f10;
        PieEntry pieEntry;
        String str2;
        BasePieChartRenderer basePieChartRenderer = this;
        Intrinsics.checkNotNullParameter(c, "c");
        MPPointF centerCircleBox = basePieChartRenderer.mChart.getCenterCircleBox();
        float radius = basePieChartRenderer.mChart.getRadius();
        float rotationAngle = basePieChartRenderer.mChart.getRotationAngle();
        float[] drawAngles = basePieChartRenderer.mChart.getDrawAngles();
        float[] absoluteAngles = basePieChartRenderer.mChart.getAbsoluteAngles();
        float phaseX = basePieChartRenderer.mAnimator.getPhaseX();
        float phaseY = basePieChartRenderer.mAnimator.getPhaseY();
        float holeRadius = (radius - ((basePieChartRenderer.mChart.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        float holeRadius2 = basePieChartRenderer.mChart.getHoleRadius() / 100.0f;
        float f11 = (radius / 10.0f) * 3.6f;
        if (basePieChartRenderer.mChart.isDrawHoleEnabled()) {
            f11 = (radius - (radius * holeRadius2)) / 2.0f;
            if (basePieChartRenderer.mChart.isDrawSlicesUnderHoleEnabled() || !basePieChartRenderer.mChart.isDrawRoundedSlicesEnabled()) {
                f = 100.0f;
                f2 = 2.0f;
            } else {
                f = 100.0f;
                f2 = 2.0f;
                rotationAngle += (float) ((holeRadius * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) / (radius * 6.283185307179586d));
            }
        }
        float f12 = rotationAngle;
        float f13 = radius - f11;
        PieData pieData = (PieData) basePieChartRenderer.mChart.getData();
        List<IPieDataSet> dataSets = pieData.getDataSets();
        float yValueSum = pieData.getYValueSum();
        boolean zIsDrawEntryLabelsEnabled = basePieChartRenderer.mChart.isDrawEntryLabelsEnabled();
        c.save();
        float fConvertDpToPixel = Utils.convertDpToPixel(5.0f);
        int size = dataSets.size();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            IPieDataSet iPieDataSet2 = dataSets.get(i4);
            boolean zIsDrawValuesEnabled = iPieDataSet2.isDrawValuesEnabled();
            if (zIsDrawValuesEnabled || zIsDrawEntryLabelsEnabled) {
                f3 = radius;
                PieDataSet.ValuePosition xValuePosition = iPieDataSet2.getXValuePosition();
                fArr = drawAngles;
                PieDataSet.ValuePosition yValuePosition = iPieDataSet2.getYValuePosition();
                basePieChartRenderer.applyValueTextStyle(iPieDataSet2);
                list = dataSets;
                float fCalcTextHeight = Utils.calcTextHeight(basePieChartRenderer.mValuePaint, "Q") + Utils.convertDpToPixel(4.0f);
                ValueFormatter valueFormatter = iPieDataSet2.getValueFormatter();
                int entryCount = iPieDataSet2.getEntryCount();
                i = size;
                i2 = i4;
                basePieChartRenderer.mValueLinePaint.setColor(iPieDataSet2.getValueLineColor());
                basePieChartRenderer.mValueLinePaint.setStrokeWidth(Utils.convertDpToPixel(iPieDataSet2.getValueLineWidth()));
                float sliceSpace = basePieChartRenderer.getSliceSpace(iPieDataSet2);
                MPPointF mPPointF2 = MPPointF.getInstance(iPieDataSet2.getIconsOffset());
                mPPointF2.x = Utils.convertDpToPixel(mPPointF2.x);
                mPPointF2.y = Utils.convertDpToPixel(mPPointF2.y);
                int i6 = i5;
                int i7 = 0;
                while (i7 < entryCount) {
                    PieEntry entryForIndex = iPieDataSet2.getEntryForIndex(i7);
                    int i8 = entryCount;
                    float f14 = f12 + (((i6 == 0 ? 0.0f : absoluteAngles[i6 - 1] * phaseX) + ((fArr[i6] - ((sliceSpace / (f13 * 0.017453292f)) / f2)) / f2)) * phaseY);
                    MPPointF mPPointF3 = mPPointF2;
                    String pieLabel = valueFormatter.getPieLabel(basePieChartRenderer.mChart.isUsePercentValuesEnabled() ? (entryForIndex.getY() / yValueSum) * f : entryForIndex.getY(), entryForIndex);
                    String label = entryForIndex.getLabel();
                    ValueFormatter valueFormatter2 = valueFormatter;
                    float[] fArr3 = absoluteAngles;
                    float f15 = phaseX;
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
                        if (basePieChartRenderer.mChart.isDrawHoleEnabled()) {
                            float f16 = f3 * holeRadius2;
                            f5 = ((f3 - f16) * valueLinePart1OffsetPercentage) + f16;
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
                        float f17 = centerCircleBox.x;
                        float f18 = (f5 * fCos) + f17;
                        float f19 = centerCircleBox.y;
                        float f20 = (f5 * fSin) + f19;
                        float f21 = (1 + valueLinePart1Length) * f13;
                        float f22 = (f21 * fCos) + f17;
                        float f23 = (f21 * fSin) + f19;
                        double d2 = f14 % 360.0d;
                        if (d2 < 90.0d || d2 > 270.0d) {
                            f6 = f22 + fAbs;
                            Paint paint = basePieChartRenderer.mValuePaint;
                            Paint.Align align = Paint.Align.LEFT;
                            paint.setTextAlign(align);
                            if (z2) {
                                basePieChartRenderer.getMEntryLabelsPaint().setTextAlign(align);
                            }
                            f7 = f6 + fConvertDpToPixel;
                        } else {
                            f6 = f22 - fAbs;
                            Paint paint2 = basePieChartRenderer.mValuePaint;
                            Paint.Align align2 = Paint.Align.RIGHT;
                            paint2.setTextAlign(align2);
                            if (z2) {
                                basePieChartRenderer.getMEntryLabelsPaint().setTextAlign(align2);
                            }
                            f7 = f6 - fConvertDpToPixel;
                        }
                        float f24 = f7;
                        float f25 = f6;
                        if (iPieDataSet2.getValueLineColor() != 1122867) {
                            if (iPieDataSet2.isUsingSliceColorAsValueLineColor()) {
                                basePieChartRenderer.mValueLinePaint.setColor(iPieDataSet2.getColor(i7));
                            }
                            i3 = i7;
                            f9 = fSin;
                            pieEntry = entryForIndex;
                            z = z2;
                            str = label;
                            f8 = f24;
                            mPPointF = mPPointF3;
                            iPieDataSet = iPieDataSet2;
                            c.drawLine(f18, f20, f22, f23, basePieChartRenderer.mValueLinePaint);
                            f10 = f23;
                            c.drawLine(f22, f10, f25, f23, basePieChartRenderer.mValueLinePaint);
                        } else {
                            iPieDataSet = iPieDataSet2;
                            f8 = f24;
                            f9 = fSin;
                            z = z2;
                            mPPointF = mPPointF3;
                            str = label;
                            i3 = i7;
                            f10 = f23;
                            pieEntry = entryForIndex;
                        }
                        if (z && z3) {
                            float f26 = f10;
                            str2 = pieLabel;
                            float f27 = f8;
                            basePieChartRenderer.drawValue(c, str2, f27, f26, iPieDataSet.getValueTextColor(i3));
                            if (i3 < pieData.getEntryCount() && str != null) {
                                basePieChartRenderer.drawEntryLabel(c, str, f27, f26 + fCalcTextHeight);
                            }
                        } else {
                            str2 = pieLabel;
                            float f28 = f8;
                            if (z) {
                                if (i3 < pieData.getEntryCount() && str != null) {
                                    basePieChartRenderer.drawEntryLabel(c, str, f28, f10 + (fCalcTextHeight / f2));
                                }
                            } else if (z3) {
                                basePieChartRenderer.drawValue(c, str2, f28, f10 + (fCalcTextHeight / f2), iPieDataSet.getValueTextColor(i3));
                            }
                        }
                    } else {
                        str = label;
                        pieEntry = entryForIndex;
                        valuePosition = xValuePosition;
                        valuePosition2 = yValuePosition;
                        f9 = fSin;
                        mPPointF = mPPointF3;
                        str2 = pieLabel;
                        i3 = i7;
                        iPieDataSet = iPieDataSet2;
                    }
                    if (z4 || z5) {
                        float f29 = centerCircleBox.x + (f13 * fCos);
                        float f30 = centerCircleBox.y + (f13 * f9);
                        basePieChartRenderer.mValuePaint.setTextAlign(Paint.Align.CENTER);
                        if (z4 && z5) {
                            basePieChartRenderer.drawValue(c, str2, f29, f30, iPieDataSet.getValueTextColor(i3));
                            if (i3 < pieData.getEntryCount() && str != null) {
                                basePieChartRenderer.drawEntryLabel(c, str, f29, f30 + fCalcTextHeight);
                            }
                        } else if (z4) {
                            if (i3 < pieData.getEntryCount() && str != null) {
                                basePieChartRenderer.drawEntryLabel(c, str, f29, f30 + (fCalcTextHeight / f2));
                            }
                        } else if (z5) {
                            basePieChartRenderer.drawValue(c, str2, f29, f30 + (fCalcTextHeight / f2), iPieDataSet.getValueTextColor(i3));
                        }
                    }
                    if (pieEntry.getIcon() != null && iPieDataSet.isDrawIconsEnabled()) {
                        Drawable icon = pieEntry.getIcon();
                        float f31 = mPPointF.y;
                        Utils.drawImage(c, icon, (int) (((f13 + f31) * fCos) + centerCircleBox.x), (int) (((f31 + f13) * f9) + centerCircleBox.y + mPPointF.x), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                    }
                    i6++;
                    i7 = i3 + 1;
                    basePieChartRenderer = this;
                    iPieDataSet2 = iPieDataSet;
                    mPPointF2 = mPPointF;
                    entryCount = i8;
                    absoluteAngles = fArr3;
                    valueFormatter = valueFormatter2;
                    phaseX = f15;
                    xValuePosition = valuePosition;
                    yValuePosition = valuePosition2;
                }
                fArr2 = absoluteAngles;
                f4 = phaseX;
                MPPointF.recycleInstance(mPPointF2);
                i5 = i6;
            } else {
                list = dataSets;
                i = size;
                i2 = i4;
                f3 = radius;
                fArr = drawAngles;
                fArr2 = absoluteAngles;
                f4 = phaseX;
            }
            i4 = i2 + 1;
            basePieChartRenderer = this;
            radius = f3;
            drawAngles = fArr;
            dataSets = list;
            size = i;
            absoluteAngles = fArr2;
            phaseX = f4;
        }
        MPPointF.recycleInstance(centerCircleBox);
        c.restore();
    }

    @Nullable
    /* renamed from: getCenterTextLayout, reason: from getter */
    public final StaticLayout getMCenterTextLayout() {
        return this.mCenterTextLayout;
    }

    @NotNull
    public RectF getMCenterTextLastBounds() {
        return this.mCenterTextLastBounds;
    }

    @Nullable
    public CharSequence getMCenterTextLastValue() {
        return this.mCenterTextLastValue;
    }

    @Nullable
    public final StaticLayout getMCenterTextLayout() {
        return this.mCenterTextLayout;
    }

    @NotNull
    public final TextPaint getMCenterTextPaint() {
        return this.mCenterTextPaint;
    }

    @NotNull
    public Paint getMEntryLabelsPaint() {
        return this.mEntryLabelsPaint;
    }

    @NotNull
    public RectF getMInnerRectBuffer() {
        return this.mInnerRectBuffer;
    }

    @NotNull
    public final Path getMPathBuffer() {
        return this.mPathBuffer;
    }

    @NotNull
    public RectF[] getMRectBuffer() {
        return this.mRectBuffer;
    }

    public float getSliceAngle(float sliceSpace, float radius, float angle) {
        return sliceSpace / (radius * 0.017453292f);
    }

    public void setMCenterTextLastBounds(@NotNull RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.mCenterTextLastBounds = rectF;
    }

    public void setMCenterTextLastValue(@Nullable CharSequence charSequence) {
        this.mCenterTextLastValue = charSequence;
    }

    public final void setMCenterTextLayout(@Nullable StaticLayout staticLayout) {
        this.mCenterTextLayout = staticLayout;
    }

    public final void setMCenterTextPaint(@NotNull TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "<set-?>");
        this.mCenterTextPaint = textPaint;
    }

    public void setMEntryLabelsPaint(@NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.mEntryLabelsPaint = paint;
    }

    public void setMRectBuffer(@NotNull RectF[] rectFArr) {
        Intrinsics.checkNotNullParameter(rectFArr, "<set-?>");
        this.mRectBuffer = rectFArr;
    }
}
