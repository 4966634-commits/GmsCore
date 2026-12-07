package com.heytap.health.core.widget.charts.renderer;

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
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthLineChartRenderer extends BorderCompatibilityRenderer {
    protected Path cubicPathForFill;
    protected DisConnectStyle disConnectStyle;
    private Paint dottedPaint;
    protected boolean drawSingleDataCircle;
    private float[] mCirclesBuffer;
    private HashMap<IDataSet, DataSetImageCache> mImageCaches;
    protected float phaseY;
    protected float xCutInterval;
    protected float yAxisMin;

    public class DataSetImageCache {
        private Bitmap[] circleBitmaps;
        private Path mCirclePathBuffer;

        public void fill(ILineDataSet iLineDataSet, boolean z, boolean z2) {
            int circleColorCount = iLineDataSet.getCircleColorCount();
            float circleRadius = iLineDataSet.getCircleRadius();
            float circleHoleRadius = iLineDataSet.getCircleHoleRadius();
            for (int i = 0; i < circleColorCount; i++) {
                int i2 = (int) (circleRadius * 2.1d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                this.circleBitmaps[i] = bitmapCreateBitmap;
                ((DataRenderer) HealthLineChartRenderer.this).mRenderPaint.setColor(iLineDataSet.getCircleColor(i));
                if (z2) {
                    this.mCirclePathBuffer.reset();
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleRadius, Path.Direction.CW);
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleHoleRadius, Path.Direction.CCW);
                    canvas.drawPath(this.mCirclePathBuffer, ((DataRenderer) HealthLineChartRenderer.this).mRenderPaint);
                } else {
                    canvas.drawCircle(circleRadius, circleRadius, circleRadius, ((DataRenderer) HealthLineChartRenderer.this).mRenderPaint);
                    if (z) {
                        canvas.drawCircle(circleRadius, circleRadius, circleHoleRadius, ((LineChartRenderer) HealthLineChartRenderer.this).mCirclePaintInner);
                    }
                }
            }
        }

        public Bitmap getBitmap(int i) {
            Bitmap[] bitmapArr = this.circleBitmaps;
            return bitmapArr[i % bitmapArr.length];
        }

        public boolean init(ILineDataSet iLineDataSet) {
            int circleColorCount = iLineDataSet.getCircleColorCount();
            Bitmap[] bitmapArr = this.circleBitmaps;
            if (bitmapArr == null) {
                this.circleBitmaps = new Bitmap[circleColorCount];
                return true;
            }
            if (bitmapArr.length == circleColorCount) {
                return false;
            }
            this.circleBitmaps = new Bitmap[circleColorCount];
            return true;
        }

        private DataSetImageCache() {
            this.mCirclePathBuffer = new Path();
        }
    }

    public enum DisConnectStyle {
        DISCONNECT,
        DOTTED
    }

    public HealthLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.xCutInterval = 180.0f;
        this.cubicPathForFill = new Path();
        this.drawSingleDataCircle = false;
        this.phaseY = 1.0f;
        this.yAxisMin = 0.0f;
        this.disConnectStyle = DisConnectStyle.DISCONNECT;
        this.mImageCaches = new HashMap<>();
        this.mCirclesBuffer = new float[2];
        this.dottedPaint = new Paint();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.github.mikephil.charting.data.Entry] */
    private boolean filterSingleData(ILineDataSet iLineDataSet, int i) {
        int entryCount = iLineDataSet.getEntryCount();
        if (entryCount == 1) {
            return true;
        }
        ?? entryForIndex = iLineDataSet.getEntryForIndex(i);
        if (i == 0) {
            return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + 1).getX()) > this.xCutInterval;
        }
        if (i == entryCount - 1) {
            return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i - 1).getX()) > this.xCutInterval;
        }
        return Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + (-1)).getX()) > this.xCutInterval && Math.abs(entryForIndex.getX() - iLineDataSet.getEntryForIndex(i + 1).getX()) > this.xCutInterval;
    }

    private void initDottedPaintStyle() {
        this.dottedPaint.setStrokeWidth(this.mRenderPaint.getStrokeWidth());
        this.dottedPaint.setColor(this.mRenderPaint.getColor());
        this.dottedPaint.setStrokeCap(Paint.Cap.ROUND);
        this.dottedPaint.setPathEffect(new DashPathEffect(new float[]{12.0f, 12.0f}, 0.0f));
    }

    private void initRenderPaintStyle(ILineDataSet iLineDataSet) {
        this.mRenderPaint.setStrokeWidth(iLineDataSet.getLineWidth());
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
    }

    public void disconnectLine(Canvas canvas, Transformer transformer, Entry entry, Entry entry2, float f) {
        float animatedBottom = AnimatorUtil.getAnimatedBottom(this.phaseY, f, entry2.getY());
        float animatedBottom2 = AnimatorUtil.getAnimatedBottom(this.phaseY, f, entry.getY());
        DisConnectStyle disConnectStyle = this.disConnectStyle;
        if (disConnectStyle == DisConnectStyle.DISCONNECT) {
            this.cubicPathForFill.lineTo(entry.getX(), f);
            this.cubicPathForFill.lineTo(entry2.getX(), f);
            this.cubicPathForFill.lineTo(entry2.getX(), animatedBottom);
            this.cubicPath.moveTo(entry2.getX(), animatedBottom);
            return;
        }
        if (disConnectStyle == DisConnectStyle.DOTTED) {
            this.cubicPathForFill.lineTo(entry.getX(), animatedBottom2);
            this.cubicPathForFill.lineTo(entry2.getX(), animatedBottom);
            this.cubicPath.moveTo(entry2.getX(), animatedBottom);
            initDottedPaintStyle();
            float[] fArr = {entry.getX(), animatedBottom2, entry2.getX(), animatedBottom};
            transformer.pointValuesToPixel(fArr);
            canvas.drawLine(fArr[0], fArr[1], fArr[2], fArr[3], this.dottedPaint);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawCircles(Canvas canvas) {
        DataSetImageCache dataSetImageCache;
        Bitmap bitmap;
        if (!this.drawSingleDataCircle) {
            super.drawCircles(canvas);
            return;
        }
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        float phaseY = this.mAnimator.getPhaseY();
        float[] fArr = this.mCirclesBuffer;
        boolean z = false;
        float f = 0.0f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        List dataSets = this.mChart.getLineData().getDataSets();
        int i = 0;
        while (i < dataSets.size()) {
            ILineDataSet iLineDataSet = (ILineDataSet) dataSets.get(i);
            if (iLineDataSet.isVisible() && iLineDataSet.isDrawCirclesEnabled() && iLineDataSet.getEntryCount() != 0) {
                this.mCirclePaintInner.setColor(iLineDataSet.getCircleHoleColor());
                Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
                this.mXBounds.set(this.mChart, iLineDataSet);
                float circleRadius = iLineDataSet.getCircleRadius();
                float circleHoleRadius = iLineDataSet.getCircleHoleRadius();
                boolean z2 = (!iLineDataSet.isDrawCircleHoleEnabled() || circleHoleRadius >= circleRadius || circleHoleRadius <= f) ? z ? 1 : 0 : true;
                boolean z3 = (z2 && iLineDataSet.getCircleHoleColor() == 1122867) ? true : z ? 1 : 0;
                if (this.mImageCaches.containsKey(iLineDataSet)) {
                    dataSetImageCache = this.mImageCaches.get(iLineDataSet);
                } else {
                    dataSetImageCache = new DataSetImageCache();
                    this.mImageCaches.put(iLineDataSet, dataSetImageCache);
                }
                if (dataSetImageCache.init(iLineDataSet)) {
                    dataSetImageCache.fill(iLineDataSet, z2, z3);
                }
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                int i2 = xBounds.range;
                int i3 = xBounds.min;
                int i4 = i2 + i3;
                ?? r3 = z;
                while (i3 <= i4) {
                    ?? entryForIndex = iLineDataSet.getEntryForIndex(i3);
                    if (entryForIndex == 0) {
                        break;
                    }
                    if (filterSingleData(iLineDataSet, i3)) {
                        this.mCirclesBuffer[r3] = entryForIndex.getX();
                        this.mCirclesBuffer[1] = entryForIndex.getY() * phaseY;
                        transformer.pointValuesToPixel(this.mCirclesBuffer);
                        if (!this.mViewPortHandler.isInBoundsRight(this.mCirclesBuffer[r3])) {
                            break;
                        }
                        if (this.mViewPortHandler.isInBoundsLeft(this.mCirclesBuffer[r3]) && this.mViewPortHandler.isInBoundsY(this.mCirclesBuffer[1]) && (bitmap = dataSetImageCache.getBitmap(i3)) != null) {
                            float[] fArr2 = this.mCirclesBuffer;
                            canvas.drawBitmap(bitmap, fArr2[r3] - circleRadius, fArr2[1] - circleRadius, (Paint) null);
                        }
                    }
                    i3++;
                    r3 = 0;
                }
            }
            i++;
            z = false;
            f = 0.0f;
        }
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.phaseY = this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        initRenderPaintStyle(iLineDataSet);
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            float animatedBottom = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex.getY());
            this.cubicPath.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            this.cubicPathForFill.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            int i = this.mXBounds.min + 1;
            Entry entry = entryForIndex;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                Entry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
                float animatedBottom2 = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex2.getY());
                float animatedBottom3 = AnimatorUtil.getAnimatedBottom(this.phaseY, this.yAxisMin, entry.getY());
                float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / 2.0f);
                if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                    disconnectLine(this.mBitmapCanvas, transformer, entry, entryForIndex2, this.yAxisMin);
                } else {
                    this.cubicPath.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                    this.cubicPathForFill.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                }
                i++;
                entry = entryForIndex2;
            }
            if (iLineDataSet.isDrawFilledEnabled()) {
                this.cubicFillPath.reset();
                this.cubicFillPath.addPath(this.cubicPathForFill);
                drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
                transformer = transformer;
            }
            transformer.pathValueToPixel(this.cubicPath);
            this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
            this.mRenderPaint.setPathEffect(null);
        }
    }

    public boolean judgeXCutInterval(float f, float f2) {
        return Math.abs(f2 - f) > this.xCutInterval;
    }

    public void setDisConnectStyle(DisConnectStyle disConnectStyle) {
        this.disConnectStyle = disConnectStyle;
    }

    public void setDrawSingleDataCircle(boolean z) {
        this.drawSingleDataCircle = z;
    }

    public void setPhaseY(float f) {
        this.phaseY = f;
    }

    public void setXCutInterval(float f) {
        this.xCutInterval = f;
    }
}
