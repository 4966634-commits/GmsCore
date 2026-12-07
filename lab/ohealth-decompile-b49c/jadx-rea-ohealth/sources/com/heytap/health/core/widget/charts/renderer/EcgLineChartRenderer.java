package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.EcgLineChart;
import com.heytap.health.core.widget.charts.data.EcgLineDataSet;
import com.heytap.health.core.widget.charts.utils.FixedIntervalUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class EcgLineChartRenderer extends LineChartRenderer {
    private static final float TRANS_RECT_HEIGHT = 10.0f;
    private static final float TRANS_RECT_WIDTH = 30.0f;
    private FixedIntervalUtil fixedIntervalUtil;
    private float[] mLineBuffer;
    private YAxis yAxis;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.EcgLineChartRenderer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode;

        static {
            int[] iArr = new int[LineDataSet.Mode.values().length];
            $SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode = iArr;
            try {
                iArr[LineDataSet.Mode.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode[LineDataSet.Mode.STEPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode[LineDataSet.Mode.CUBIC_BEZIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode[LineDataSet.Mode.HORIZONTAL_BEZIER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public EcgLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.yAxis = ((EcgLineChart) this.mChart).getAxisLeft();
        this.mLineBuffer = new float[4];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCubicBezier(ILineDataSet iLineDataSet) {
        int i;
        boolean z;
        ?? r19;
        ILineDataSet iLineDataSet2 = iLineDataSet;
        int i2 = 1;
        LineDataProvider lineDataProvider = this.mChart;
        float axisMinimum = lineDataProvider instanceof EcgLineChart ? ((EcgLineChart) lineDataProvider).getAxisLeft().getAxisMinimum() : lineDataProvider.getYChartMin();
        float phaseY = this.mAnimator.getPhaseY();
        Transformer transformer = this.mChart.getTransformer(iLineDataSet2.getAxisDependency());
        this.mXBounds.set(this.mChart, iLineDataSet2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (iLineDataSet2.getGradientColor() != null) {
            GradientColor gradientColor = iLineDataSet2.getGradientColor();
            i = -1;
            float[] fArr = {0.0f, iLineDataSet2.getYMax(), 0.0f, iLineDataSet2.getYMin()};
            transformer.pointValuesToPixel(fArr);
            this.mRenderPaint.setShader(new LinearGradient(this.mViewPortHandler.contentLeft(), fArr[1], this.mViewPortHandler.contentLeft(), fArr[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
        } else {
            i = -1;
        }
        int i3 = this.mXBounds.range;
        float[] fArr2 = new float[(i3 + 1) * 2];
        float[] fArr3 = new float[(i3 + 1) * 2];
        this.cubicPath.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            int i4 = xBounds.min;
            iLineDataSet2.getEntryForIndex(Math.max(i4 - 1, 0));
            ?? entryForIndex = iLineDataSet2.getEntryForIndex(Math.max(i4, 0));
            if (entryForIndex == 0) {
                return;
            }
            this.cubicPath.moveTo(entryForIndex.getX(), entryForIndex.getY() * phaseY);
            fArr3[0] = entryForIndex.getX();
            fArr3[1] = entryForIndex.getY() * phaseY;
            fArr2[0] = entryForIndex.getX();
            fArr2[1] = entryForIndex.getY() * phaseY;
            int i5 = 2;
            z = 0;
            int i6 = this.mXBounds.min + 1;
            Entry entry = entryForIndex;
            int i7 = i;
            int i8 = 2;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                r19 = i2;
                Entry entryForIndex2 = entry;
                if (i6 > xBounds2.range + xBounds2.min) {
                    break;
                }
                if (i7 != i6) {
                    entryForIndex2 = iLineDataSet2.getEntryForIndex(i6);
                }
                int i9 = i6 + 1;
                i7 = i9 < iLineDataSet2.getEntryCount() ? i9 : i6;
                ?? entryForIndex3 = iLineDataSet2.getEntryForIndex(i7);
                this.cubicPath.lineTo(entryForIndex2.getX(), entryForIndex2.getY() * phaseY);
                if (entryForIndex2.getY() * phaseY > this.yAxis.getAxisMaximum()) {
                    float[] fArr4 = new float[2];
                    fArr4[0] = entryForIndex2.getX();
                    fArr4[r19] = 0.0f;
                    transformer.pointValuesToPixel(fArr4);
                    arrayList.add(new Entry(fArr4[0], this.mViewPortHandler.contentTop()));
                } else if (entryForIndex2.getY() * phaseY < this.yAxis.getAxisMinimum()) {
                    float x = entryForIndex2.getX();
                    float y = entryForIndex2.getY() * phaseY;
                    float[] fArr5 = new float[2];
                    fArr5[0] = x;
                    fArr5[r19] = y;
                    transformer.pointValuesToPixel(fArr5);
                    arrayList2.add(new Entry(fArr5[0], this.mViewPortHandler.contentBottom()));
                }
                int i10 = i5 + 1;
                fArr3[i5] = entryForIndex2.getX();
                i5 += 2;
                fArr3[i10] = entryForIndex2.getY() * phaseY;
                int i11 = i8 + 1;
                fArr2[i8] = entryForIndex2.getX();
                i8 += 2;
                fArr2[i11] = entryForIndex2.getY() * phaseY;
                iLineDataSet2 = iLineDataSet;
                i6 = i9;
                entry = entryForIndex3;
                i2 = r19;
            }
        } else {
            z = 0;
            r19 = 1;
        }
        transformer.pointValuesToPixel(fArr2);
        this.fixedIntervalUtil.tranYValueToPx(this.mViewPortHandler.contentBottom(), axisMinimum, fArr3, fArr2);
        Path path = new Path();
        path.moveTo(fArr3[z], fArr3[r19]);
        for (int i12 = r19; i12 <= this.mXBounds.range; i12++) {
            int i13 = i12 * 2;
            path.lineTo(fArr3[i13], fArr3[i13 + 1]);
        }
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mRenderPaint.setPathEffect(new CornerPathEffect(5.0f));
        this.mRenderPaint.setStrokeCap(Paint.Cap.ROUND);
        transformer.pathValueToPixel(this.cubicPath);
        this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
        if (iLineDataSet.isDrawFilledEnabled()) {
            this.cubicFillPath.reset();
            this.cubicFillPath.addPath(path);
            drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
        }
        if (((EcgLineChart) this.mChart).getTransparentEnabled()) {
            int i14 = z;
            while (i14 < arrayList.size()) {
                boolean z2 = r19;
                drawTransparent(this.mBitmapCanvas, ((Entry) arrayList.get(i14)).getX(), ((Entry) arrayList.get(i14)).getY(), z2);
                i14 += z2 ? 1 : 0;
            }
            for (int i15 = z; i15 < arrayList2.size(); i15++) {
                drawTransparent(this.mBitmapCanvas, ((Entry) arrayList2.get(i15)).getX(), ((Entry) arrayList2.get(i15)).getY(), z);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCubicFill(Canvas canvas, ILineDataSet iLineDataSet, Path path, Transformer transformer, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
        float fillLinePosition = iLineDataSet.getFillFormatter().getFillLinePosition(iLineDataSet, this.mChart);
        float maxPixel = this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), fillLinePosition, false);
        float[] fArr = {iLineDataSet.getEntryForIndex(xBounds.min + xBounds.range).getX(), fillLinePosition, iLineDataSet.getEntryForIndex(xBounds.min).getX(), fillLinePosition};
        transformer.pointValuesToPixel(fArr);
        path.lineTo(fArr[0], this.mViewPortHandler.contentBottom() - maxPixel);
        path.lineTo(fArr[2], this.mViewPortHandler.contentBottom() - maxPixel);
        path.close();
        Drawable fillDrawable = iLineDataSet.getFillDrawable();
        if (fillDrawable != null) {
            drawFilledPath(canvas, path, fillDrawable);
        } else {
            drawFilledPath(canvas, path, iLineDataSet.getFillColor(), iLineDataSet.getFillAlpha());
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        int chartWidth = (int) this.mViewPortHandler.getChartWidth();
        int chartHeight = (int) this.mViewPortHandler.getChartHeight();
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        Bitmap bitmapCreateBitmap = weakReference == null ? null : weakReference.get();
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != chartWidth || bitmapCreateBitmap.getHeight() != chartHeight) {
            if (chartWidth <= 0 || chartHeight <= 0) {
                return;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(chartWidth, chartHeight, this.mBitmapConfig);
            this.mDrawBitmap = new WeakReference<>(bitmapCreateBitmap);
            this.mBitmapCanvas = new Canvas(bitmapCreateBitmap);
        }
        bitmapCreateBitmap.eraseColor(0);
        for (T t : this.mChart.getLineData().getDataSets()) {
            if (t.isVisible()) {
                drawDataSet(canvas, t);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.mRenderPaint);
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(Canvas canvas, ILineDataSet iLineDataSet) {
        if (iLineDataSet.getEntryCount() >= 1) {
            this.mRenderPaint.setStrokeWidth(iLineDataSet instanceof EcgLineDataSet ? ((EcgLineDataSet) iLineDataSet).getLineWidth() : iLineDataSet.getLineWidth());
            this.mRenderPaint.setPathEffect(iLineDataSet.getDashPathEffect());
            int i = AnonymousClass1.$SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode[iLineDataSet.getMode().ordinal()];
            if (i == 3) {
                drawCubicBezier(iLineDataSet);
            } else if (i != 4) {
                drawLinear(canvas, iLineDataSet);
            } else {
                drawHorizontalBezier(iLineDataSet);
            }
            this.mRenderPaint.setPathEffect(null);
        }
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        LineDataProvider lineDataProvider = this.mChart;
        float axisMinimum = lineDataProvider instanceof EcgLineChart ? ((EcgLineChart) lineDataProvider).getAxisLeft().getAxisMinimum() : lineDataProvider.getYChartMin();
        float phaseY = this.mAnimator.getPhaseY();
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.mXBounds.set(this.mChart, iLineDataSet);
        this.cubicPath.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        int i = xBounds.range;
        float[] fArr = new float[(i + 1) * 2];
        float[] fArr2 = new float[(i + 1) * 2];
        char c = 4;
        float[] fArr3 = new float[(i + 1) * 4];
        if (i >= 1) {
            ?? entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            this.cubicPath.moveTo(entryForIndex.getX(), entryForIndex.getY() * phaseY);
            fArr2[0] = entryForIndex.getX();
            fArr2[1] = entryForIndex.getY() * phaseY;
            fArr[0] = entryForIndex.getX();
            fArr[1] = entryForIndex.getY() * phaseY;
            this.mViewPortHandler.contentBottom();
            int i2 = this.mXBounds.min + 1;
            int i3 = 2;
            int i4 = 2;
            int i5 = 4;
            Entry entry = entryForIndex;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                char c2 = c;
                if (i2 > xBounds2.range + xBounds2.min) {
                    break;
                }
                ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i2);
                float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / 2.0f);
                this.cubicPath.cubicTo(x, entry.getY() * phaseY, x, entryForIndex2.getY() * phaseY, entryForIndex2.getX(), entryForIndex2.getY() * phaseY);
                fArr3[i5] = x;
                fArr3[i5 + 1] = entry.getY() * phaseY;
                int i6 = i5 + 3;
                fArr3[i5 + 2] = x;
                i5 += 4;
                fArr3[i6] = entryForIndex2.getY() * phaseY;
                if (i3 < iLineDataSet.getEntryCount() * 2) {
                    int i7 = i3 + 1;
                    fArr2[i3] = entryForIndex2.getX();
                    i3 += 2;
                    fArr2[i7] = entryForIndex2.getY();
                    int i8 = i4 + 1;
                    fArr[i4] = entryForIndex2.getX();
                    i4 += 2;
                    fArr[i8] = entryForIndex2.getY();
                }
                i2++;
                entry = entryForIndex2;
                c = c2;
            }
        }
        if (iLineDataSet.isDrawFilledEnabled()) {
            this.cubicFillPath.reset();
            this.cubicFillPath.addPath(this.cubicPath);
            drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
        }
        transformer.pointValuesToPixel(fArr);
        transformer.pointValuesToPixel(fArr3);
        this.fixedIntervalUtil.tranYValueToPx(this.mViewPortHandler.contentBottom(), axisMinimum, fArr2, fArr);
        Path path = new Path();
        path.moveTo(fArr2[0], fArr2[1]);
        for (int i9 = 1; i9 <= this.mXBounds.range; i9++) {
            int i10 = i9 * 4;
            float f = fArr3[i10];
            float f2 = fArr3[i10 + 1];
            float f3 = fArr3[i10 + 2];
            float f4 = fArr3[i10 + 3];
            int i11 = i9 * 2;
            path.cubicTo(f, f2, f3, f4, fArr2[i11], fArr2[i11 + 1]);
        }
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        transformer.pathValueToPixel(this.cubicPath);
        this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Type inference failed for: r14v4, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v22, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinear(Canvas canvas, ILineDataSet iLineDataSet) {
        boolean z;
        int entryCount = iLineDataSet.getEntryCount();
        boolean z2 = true;
        boolean z3 = iLineDataSet.getMode() == LineDataSet.Mode.STEPPED;
        int i = z3 ? 4 : 2;
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        float phaseY = this.mAnimator.getPhaseY();
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        Canvas canvas2 = iLineDataSet.isDashedLineEnabled() ? this.mBitmapCanvas : canvas;
        this.mXBounds.set(this.mChart, iLineDataSet);
        if (iLineDataSet.isDrawFilledEnabled() && entryCount > 0) {
            drawLinearFill(canvas, iLineDataSet, transformer, this.mXBounds);
        }
        if (iLineDataSet.getColors().size() > 1) {
            int i2 = i * 2;
            if (this.mLineBuffer.length <= i2) {
                this.mLineBuffer = new float[i * 4];
            }
            int i3 = this.mXBounds.min;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                if (i3 > xBounds.range + xBounds.min) {
                    break;
                }
                ?? entryForIndex = iLineDataSet.getEntryForIndex(i3);
                if (entryForIndex != 0) {
                    this.mLineBuffer[0] = entryForIndex.getX();
                    this.mLineBuffer[1] = entryForIndex.getY() * phaseY;
                    if (i3 < this.mXBounds.max) {
                        ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i3 + 1);
                        if (entryForIndex2 == 0) {
                            break;
                        }
                        if (z3) {
                            this.mLineBuffer[2] = entryForIndex2.getX();
                            float[] fArr = this.mLineBuffer;
                            float f = fArr[1];
                            fArr[3] = f;
                            fArr[4] = fArr[2];
                            fArr[5] = f;
                            fArr[6] = entryForIndex2.getX();
                            this.mLineBuffer[7] = entryForIndex2.getY() * phaseY;
                        } else {
                            this.mLineBuffer[2] = entryForIndex2.getX();
                            this.mLineBuffer[3] = entryForIndex2.getY() * phaseY;
                        }
                    } else {
                        float[] fArr2 = this.mLineBuffer;
                        fArr2[2] = fArr2[0];
                        fArr2[3] = fArr2[1];
                    }
                    transformer.pointValuesToPixel(this.mLineBuffer);
                    if (!this.mViewPortHandler.isInBoundsRight(this.mLineBuffer[0])) {
                        break;
                    }
                    if (this.mViewPortHandler.isInBoundsLeft(this.mLineBuffer[2]) && (this.mViewPortHandler.isInBoundsTop(this.mLineBuffer[1]) || this.mViewPortHandler.isInBoundsBottom(this.mLineBuffer[3]))) {
                        this.mRenderPaint.setColor(iLineDataSet.getColor(i3));
                        canvas2.drawLines(this.mLineBuffer, 0, i2, this.mRenderPaint);
                    }
                }
                i3++;
            }
        } else {
            int i4 = entryCount * i;
            if (this.mLineBuffer.length < Math.max(i4, i) * 2) {
                this.mLineBuffer = new float[Math.max(i4, i) * 4];
            }
            float[] fArr3 = new float[this.mLineBuffer.length];
            if (iLineDataSet.getEntryForIndex(this.mXBounds.min) != 0) {
                int i5 = this.mXBounds.min;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                    if (i5 > xBounds2.range + xBounds2.min) {
                        break;
                    }
                    ?? entryForIndex3 = iLineDataSet.getEntryForIndex(i5 == 0 ? 0 : i5 - 1);
                    ?? entryForIndex4 = iLineDataSet.getEntryForIndex(i5);
                    if (entryForIndex3 == 0 || entryForIndex4 == 0) {
                        z = z2;
                    } else {
                        z = z2;
                        this.mLineBuffer[i6] = entryForIndex3.getX();
                        int i8 = i6 + 2;
                        this.mLineBuffer[i6 + 1] = entryForIndex3.getY() * phaseY;
                        fArr3[i7] = entryForIndex3.getX();
                        int i9 = i7 + 2;
                        fArr3[i7 + 1] = entryForIndex3.getY() * phaseY;
                        if (z3) {
                            this.mLineBuffer[i8] = entryForIndex4.getX();
                            this.mLineBuffer[i6 + 3] = entryForIndex3.getY() * phaseY;
                            this.mLineBuffer[i6 + 4] = entryForIndex4.getX();
                            i8 = i6 + 6;
                            this.mLineBuffer[i6 + 5] = entryForIndex3.getY() * phaseY;
                            fArr3[i9] = entryForIndex4.getX();
                            fArr3[i7 + 3] = entryForIndex3.getY() * phaseY;
                            fArr3[i7 + 4] = entryForIndex4.getX();
                            i9 = i7 + 6;
                            fArr3[i7 + 5] = entryForIndex3.getY() * phaseY;
                        }
                        this.mLineBuffer[i8] = entryForIndex4.getX();
                        this.mLineBuffer[i8 + 1] = entryForIndex4.getY() * phaseY;
                        fArr3[i9] = entryForIndex4.getX();
                        fArr3[i9 + 1] = entryForIndex4.getY() * phaseY;
                        i7 = i9 + 2;
                        i6 = i8 + 2;
                    }
                    i5++;
                    z2 = z;
                }
                if (i6 > 0) {
                    transformer.pointValuesToPixel(this.mLineBuffer);
                    LineDataProvider lineDataProvider = this.mChart;
                    this.fixedIntervalUtil.tranYValueToPx(this.mViewPortHandler.contentBottom(), lineDataProvider instanceof EcgLineChart ? ((EcgLineChart) lineDataProvider).getAxisLeft().getAxisMinimum() : lineDataProvider.getYChartMin(), fArr3, this.mLineBuffer);
                    int iMax = Math.max((this.mXBounds.range + 1) * i, i) * 2;
                    this.mRenderPaint.setColor(iLineDataSet.getColor());
                    canvas2.drawLines(fArr3, 0, iMax, this.mRenderPaint);
                }
            }
        }
        this.mRenderPaint.setPathEffect(null);
    }

    public void drawTransparent(Canvas canvas, float f, float f2, boolean z) {
        GradientColor transparentColor = ((EcgLineChart) this.mChart).getTransparentColor();
        int iArgb = Color.argb(125, 255, 255, 255);
        int iArgb2 = Color.argb(255, 255, 255, 255);
        if (transparentColor != null) {
            iArgb = transparentColor.getStartColor();
            iArgb2 = transparentColor.getEndColor();
        }
        int i = iArgb;
        int i2 = iArgb2;
        float transparentWidth = ((EcgLineChart) this.mChart).getTransparentWidth() != 0.0f ? ((EcgLineChart) this.mChart).getTransparentWidth() : 30.0f;
        float transparentHeight = ((EcgLineChart) this.mChart).getTransparentHeight() != 0.0f ? ((EcgLineChart) this.mChart).getTransparentHeight() : 10.0f;
        Paint paint = new Paint();
        if (z) {
            float f3 = transparentWidth / 2.0f;
            float f4 = f - f3;
            float f5 = f + f3;
            paint.setShader(new LinearGradient(f4, f2, f5, f2 + transparentHeight, i, i2, Shader.TileMode.MIRROR));
            canvas.drawRect(f4, (this.mViewPortHandler.contentBottom() - this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), false)) - 10.0f, f5, (this.mViewPortHandler.contentBottom() - this.fixedIntervalUtil.getMaxPixel(this.yAxis.getAxisMinimum(), this.yAxis.getAxisMaximum(), false)) + transparentHeight, paint);
            return;
        }
        float f6 = transparentWidth / 2.0f;
        float f7 = f - f6;
        float f8 = f + f6;
        paint.setShader(new LinearGradient(f7, f2, f8, f2 - transparentHeight, i2, i, Shader.TileMode.MIRROR));
        canvas.drawRect(f7, this.mViewPortHandler.contentBottom() - transparentHeight, f8, f2, paint);
    }

    public boolean isInBounds(float f, float f2) {
        return ((double) Math.abs(f - f2)) < 0.1d;
    }

    public EcgLineChartRenderer(FixedIntervalUtil fixedIntervalUtil, LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.yAxis = ((EcgLineChart) this.mChart).getAxisLeft();
        this.mLineBuffer = new float[4];
        this.fixedIntervalUtil = fixedIntervalUtil;
    }
}
