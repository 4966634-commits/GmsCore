package com.heytap.health.hrv.ui.chart;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class StressLineChartBaseRenderer extends BorderCompatibilityRenderer {
    public float a;
    public Path b;
    public boolean c;
    public float d;
    public float e;
    public DisConnectStyle f;
    public HashMap<IDataSet, a> g;
    public float[] h;
    public Paint i;

    public enum DisConnectStyle {
        DISCONNECT,
        DOTTED
    }

    public class a {
        public Path a;
        public Bitmap[] b;

        public void a(ILineDataSet iLineDataSet, boolean z, boolean z2) {
            int circleColorCount = iLineDataSet.getCircleColorCount();
            float circleRadius = iLineDataSet.getCircleRadius();
            float circleHoleRadius = iLineDataSet.getCircleHoleRadius();
            for (int i = 0; i < circleColorCount; i++) {
                int i2 = (int) (circleRadius * 2.1d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                this.b[i] = bitmapCreateBitmap;
                ((DataRenderer) StressLineChartBaseRenderer.this).mRenderPaint.reset();
                ((DataRenderer) StressLineChartBaseRenderer.this).mRenderPaint.setColor(iLineDataSet.getCircleColor(i));
                ((LineChartRenderer) StressLineChartBaseRenderer.this).mCirclePaintInner.reset();
                ((LineChartRenderer) StressLineChartBaseRenderer.this).mCirclePaintInner.setColor(iLineDataSet.getCircleHoleColor());
                if (z2) {
                    this.a.reset();
                    this.a.addCircle(circleRadius, circleRadius, circleRadius, Path.Direction.CW);
                    this.a.addCircle(circleRadius, circleRadius, circleHoleRadius, Path.Direction.CCW);
                    canvas.drawPath(this.a, ((DataRenderer) StressLineChartBaseRenderer.this).mRenderPaint);
                } else {
                    canvas.drawCircle(circleRadius, circleRadius, circleRadius, ((DataRenderer) StressLineChartBaseRenderer.this).mRenderPaint);
                }
            }
        }

        public Bitmap b(int i) {
            Bitmap[] bitmapArr = this.b;
            return bitmapArr[i % bitmapArr.length];
        }

        public boolean c(ILineDataSet iLineDataSet) {
            int circleColorCount = iLineDataSet.getCircleColorCount();
            Bitmap[] bitmapArr = this.b;
            if (bitmapArr == null) {
                this.b = new Bitmap[circleColorCount];
                return true;
            }
            if (bitmapArr.length == circleColorCount) {
                return false;
            }
            this.b = new Bitmap[circleColorCount];
            return true;
        }

        public a() {
            this.a = new Path();
        }
    }

    public StressLineChartBaseRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.a = 180.0f;
        this.b = new Path();
        this.c = false;
        this.d = 1.0f;
        this.e = 0.0f;
        this.f = DisConnectStyle.DISCONNECT;
        this.g = new HashMap<>();
        this.h = new float[2];
        this.i = new Paint();
    }

    private void initRenderPaintStyle(ILineDataSet iLineDataSet) {
        this.mRenderPaint.setStrokeWidth(iLineDataSet.getLineWidth());
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
    }

    public void disconnectLine(Canvas canvas, Transformer transformer, Entry entry, Entry entry2, float f) {
        float animatedBottom = AnimatorUtil.getAnimatedBottom(this.d, f, entry2.getY());
        float animatedBottom2 = AnimatorUtil.getAnimatedBottom(this.d, f, entry.getY());
        DisConnectStyle disConnectStyle = this.f;
        if (disConnectStyle == DisConnectStyle.DISCONNECT) {
            this.b.lineTo(entry.getX(), f);
            this.b.lineTo(entry2.getX(), f);
            this.b.lineTo(entry2.getX(), animatedBottom);
            this.cubicPath.moveTo(entry2.getX(), animatedBottom);
            return;
        }
        if (disConnectStyle == DisConnectStyle.DOTTED) {
            this.b.lineTo(entry.getX(), animatedBottom2);
            this.b.lineTo(entry2.getX(), animatedBottom);
            this.cubicPath.moveTo(entry2.getX(), animatedBottom);
            initDottedPaintStyle();
            float[] fArr = {entry.getX(), animatedBottom2, entry2.getX(), animatedBottom};
            transformer.pointValuesToPixel(fArr);
            canvas.drawLine(fArr[0], fArr[1], fArr[2], fArr[3], this.i);
        }
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r14v15, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCircles(Canvas canvas) {
        a aVar;
        Bitmap bitmapB;
        float f;
        boolean z;
        a aVar2;
        boolean z2;
        Bitmap bitmapB2;
        float f2 = 0.0f;
        boolean z3 = true;
        boolean z4 = false;
        if (this.c) {
            this.mRenderPaint.setStyle(Paint.Style.FILL);
            float phaseY = this.mAnimator.getPhaseY();
            float[] fArr = this.h;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            List<T> dataSets = this.mChart.getLineData().getDataSets();
            for (int i = 0; i < dataSets.size(); i++) {
                ILineDataSet iLineDataSet = (ILineDataSet) dataSets.get(i);
                if (iLineDataSet.isVisible() && iLineDataSet.isDrawCirclesEnabled() && iLineDataSet.getEntryCount() != 0) {
                    this.mCirclePaintInner.setColor(iLineDataSet.getCircleHoleColor());
                    Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
                    this.mXBounds.set(this.mChart, iLineDataSet);
                    float circleRadius = iLineDataSet.getCircleRadius();
                    float circleHoleRadius = iLineDataSet.getCircleHoleRadius();
                    boolean z5 = iLineDataSet.isDrawCircleHoleEnabled() && circleHoleRadius < circleRadius && circleHoleRadius > 0.0f;
                    boolean z6 = z5 && iLineDataSet.getCircleHoleColor() == 1122867;
                    if (this.g.containsKey(iLineDataSet)) {
                        aVar = this.g.get(iLineDataSet);
                    } else {
                        aVar = new a();
                        this.g.put(iLineDataSet, aVar);
                    }
                    if (aVar.c(iLineDataSet)) {
                        aVar.a(iLineDataSet, z5, z6);
                    }
                    BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                    int i2 = xBounds.range;
                    int i3 = xBounds.min;
                    int i4 = i2 + i3;
                    while (i3 <= i4) {
                        ?? entryForIndex = iLineDataSet.getEntryForIndex(i3);
                        if (entryForIndex != 0) {
                            if (filterSingleData(iLineDataSet, i3)) {
                                this.h[0] = entryForIndex.getX();
                                this.h[1] = entryForIndex.getY() * phaseY;
                                transformer.pointValuesToPixel(this.h);
                                if (!this.mViewPortHandler.isInBoundsRight(this.h[0])) {
                                    break;
                                }
                                if (this.mViewPortHandler.isInBoundsLeft(this.h[0]) && this.mViewPortHandler.isInBoundsY(this.h[1]) && (bitmapB = aVar.b(i3)) != null) {
                                    float[] fArr2 = this.h;
                                    canvas.drawBitmap(bitmapB, fArr2[0] - circleRadius, fArr2[1] - circleRadius, (Paint) null);
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
            return;
        }
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        float phaseY2 = this.mAnimator.getPhaseY();
        float[] fArr3 = this.h;
        fArr3[0] = 0.0f;
        fArr3[1] = 0.0f;
        List<T> dataSets2 = this.mChart.getLineData().getDataSets();
        int i5 = 0;
        while (i5 < dataSets2.size()) {
            ILineDataSet iLineDataSet2 = (ILineDataSet) dataSets2.get(i5);
            if (iLineDataSet2.isVisible() && iLineDataSet2.isDrawCirclesEnabled() && iLineDataSet2.getEntryCount() != 0) {
                this.mCirclePaintInner.setColor(iLineDataSet2.getCircleHoleColor());
                Transformer transformer2 = this.mChart.getTransformer(iLineDataSet2.getAxisDependency());
                this.mXBounds.set(this.mChart, iLineDataSet2);
                float circleRadius2 = iLineDataSet2.getCircleRadius();
                boolean z7 = (!iLineDataSet2.isDrawCircleHoleEnabled() || iLineDataSet2.getCircleHoleRadius() <= f2) ? z4 ? 1 : 0 : z3;
                boolean z8 = (z7 && iLineDataSet2.getCircleHoleColor() == 1122867) ? z3 : z4 ? 1 : 0;
                if (this.g.containsKey(iLineDataSet2)) {
                    aVar2 = this.g.get(iLineDataSet2);
                    f = f2;
                } else {
                    aVar2 = new a();
                    f = f2;
                    this.g.put(iLineDataSet2, aVar2);
                }
                if (aVar2.c(iLineDataSet2)) {
                    aVar2.a(iLineDataSet2, z7, z8);
                }
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                int i6 = xBounds2.range;
                int i7 = xBounds2.min;
                int i8 = i6 + i7;
                z4 = z4;
                while (i7 <= i8) {
                    ?? entryForIndex2 = iLineDataSet2.getEntryForIndex(i7);
                    if (entryForIndex2 == 0) {
                        break;
                    }
                    z = z3;
                    this.h[z4 ? 1 : 0] = entryForIndex2.getX();
                    this.h[z ? 1 : 0] = entryForIndex2.getY() * phaseY2;
                    transformer2.pointValuesToPixel(this.h);
                    if (!this.mViewPortHandler.isInBoundsRight(this.h[z4 ? 1 : 0])) {
                        break;
                    }
                    if (this.mViewPortHandler.isInBoundsLeft(this.h[z4 ? 1 : 0]) && this.mViewPortHandler.isInBoundsY(this.h[z ? 1 : 0]) && (bitmapB2 = aVar2.b(i7)) != null) {
                        float[] fArr4 = this.h;
                        float f3 = fArr4[z4 ? 1 : 0];
                        z2 = z4 ? 1 : 0;
                        canvas.drawBitmap(bitmapB2, f3 - circleRadius2, fArr4[z ? 1 : 0] - circleRadius2, (Paint) null);
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    i7++;
                    z3 = z ? 1 : 0;
                    z4 = z2;
                }
            } else {
                f = f2;
            }
            z = z3;
            i5++;
            f2 = f;
            z3 = z;
            z4 = z4;
        }
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.d = this.mAnimator.getPhaseY();
        this.e = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        initRenderPaintStyle(iLineDataSet);
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        this.cubicPath.reset();
        this.b.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            float animatedBottom = AnimatorUtil.getAnimatedBottom(this.d, this.e, entryForIndex.getY());
            this.cubicPath.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            this.b.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            int i = this.mXBounds.min + 1;
            Entry entry = entryForIndex;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                Entry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
                float animatedBottom2 = AnimatorUtil.getAnimatedBottom(this.d, this.e, entryForIndex2.getY());
                float animatedBottom3 = AnimatorUtil.getAnimatedBottom(this.d, this.e, entry.getY());
                float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / 2.0f);
                if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                    disconnectLine(this.mBitmapCanvas, transformer, entry, entryForIndex2, this.e);
                } else {
                    this.cubicPath.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                    this.b.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                }
                i++;
                entry = entryForIndex2;
            }
            if (iLineDataSet.isDrawFilledEnabled()) {
                this.cubicFillPath.reset();
                this.cubicFillPath.addPath(this.b);
                drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
                transformer = transformer;
            }
            transformer.pathValueToPixel(this.cubicPath);
            this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
            this.mRenderPaint.setPathEffect(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.github.mikephil.charting.data.Entry] */
    public final boolean filterSingleData(ILineDataSet iLineDataSet, int i) {
        int entryCount = iLineDataSet.getEntryCount();
        if (entryCount == 1) {
            return true;
        }
        ?? entryForIndex = iLineDataSet.getEntryForIndex(i);
        if (i == 0) {
            return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + 1).getX()) > this.a;
        }
        if (i == entryCount - 1) {
            return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i - 1).getX()) > this.a;
        }
        return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + (-1)).getX()) > this.a && Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + 1).getX()) > this.a;
    }

    public final void initDottedPaintStyle() {
        this.i.setStrokeWidth(this.mRenderPaint.getStrokeWidth());
        this.i.setColor(this.mRenderPaint.getColor());
        this.i.setStrokeCap(Paint.Cap.ROUND);
        this.i.setPathEffect(new DashPathEffect(new float[]{12.0f, 12.0f}, 0.0f));
    }

    public boolean judgeXCutInterval(float f, float f2) {
        throw null;
    }

    public void setXCutInterval(float f) {
        this.a = f;
    }
}
