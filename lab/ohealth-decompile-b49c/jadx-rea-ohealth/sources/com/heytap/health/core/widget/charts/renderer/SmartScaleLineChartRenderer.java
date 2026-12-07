package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BaseEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.SmartScaleCircleFlagEntry;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class SmartScaleLineChartRenderer extends BorderCompatibilityRenderer {
    private boolean circlesMode;
    private DashPathEffect disConnDashEffect;
    private boolean drawIndicatorLine;
    private float filledCircleRadius;
    private boolean isDrawNewCircle;
    private int lastIndex;
    protected Paint mCenteredPaint;
    private float[] mCirclesBuffer;
    private HashMap<ILineDataSet, DataSetImageCache> mImageCaches;
    private float[] mLastCirclesAxis;
    private float[] mLineBuffer;
    private boolean systemCirclesMode;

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
                ((DataRenderer) SmartScaleLineChartRenderer.this).mRenderPaint.setColor(iLineDataSet.getCircleColor(i));
                if (z2) {
                    this.mCirclePathBuffer.reset();
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleRadius, Path.Direction.CW);
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleHoleRadius, Path.Direction.CCW);
                    canvas.drawPath(this.mCirclePathBuffer, ((DataRenderer) SmartScaleLineChartRenderer.this).mRenderPaint);
                } else {
                    canvas.drawCircle(circleRadius, circleRadius, circleRadius, ((DataRenderer) SmartScaleLineChartRenderer.this).mRenderPaint);
                    if (z) {
                        canvas.drawCircle(circleRadius, circleRadius, circleHoleRadius, ((LineChartRenderer) SmartScaleLineChartRenderer.this).mCirclePaintInner);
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

    public SmartScaleLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.isDrawNewCircle = false;
        this.filledCircleRadius = Utils.convertDpToPixel(2.335f);
        this.disConnDashEffect = new DashPathEffect(new float[]{Utils.convertDpToPixel(4.33f), Utils.convertDpToPixel(4.33f)}, 0.0f);
        this.drawIndicatorLine = false;
        this.circlesMode = true;
        this.systemCirclesMode = false;
        this.mCirclesBuffer = new float[2];
        this.mLastCirclesAxis = new float[4];
        this.mImageCaches = new HashMap<>();
        this.mLineBuffer = new float[4];
        Paint paint = new Paint(1);
        this.mCenteredPaint = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    private void drawIndicatorLine(Canvas canvas) {
        Canvas canvas2;
        List<T> dataSets = this.mChart.getLineData().getDataSets();
        LineDataSet lineDataSet = (LineDataSet) dataSets.get(0);
        float yMax = lineDataSet.getYMax();
        for (T t : dataSets) {
            if (t.getYMax() > yMax) {
                lineDataSet = (LineDataSet) t;
            }
        }
        if (lineDataSet.getEntryCount() <= 0) {
            return;
        }
        this.mXBounds.set(this.mChart, lineDataSet);
        Transformer transformer = this.mChart.getTransformer(lineDataSet.getAxisDependency());
        int i = this.mXBounds.min;
        while (true) {
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            if (i > xBounds.min + xBounds.range) {
                return;
            }
            Entry entryForIndex = lineDataSet.getEntryForIndex(i);
            if (entryForIndex != null && getCircleVisibleFromEntry(entryForIndex)) {
                float[] fArr = {entryForIndex.getX(), entryForIndex.getY()};
                transformer.pointValuesToPixel(fArr);
                this.mCenteredPaint.setColor(lineDataSet.getColor());
                this.mCenteredPaint.setStrokeWidth(((BarLineChartBase) this.mChart).getXAxis().getGridLineWidth());
                canvas2 = canvas;
                canvas2.drawLine(fArr[0], this.mViewPortHandler.contentBottom(), fArr[0], this.mViewPortHandler.contentTop(), this.mCenteredPaint);
            } else {
                canvas2 = canvas;
            }
            i++;
            canvas = canvas2;
        }
    }

    private boolean getCircleVisibleFromEntry(Entry entry) {
        if (!(entry instanceof SmartScaleCircleFlagEntry)) {
            return false;
        }
        SmartScaleCircleFlagEntry smartScaleCircleFlagEntry = (SmartScaleCircleFlagEntry) entry;
        return smartScaleCircleFlagEntry.getCircleVisible() && smartScaleCircleFlagEntry.getY() >= 0.0f;
    }

    private int getValidIndex(IDataSet iDataSet, int i) {
        if (i < 0) {
            return 0;
        }
        return i >= iDataSet.getEntryCount() + (-1) ? iDataSet.getEntryCount() - 1 : i;
    }

    private boolean judgeDisconnDashLine(IDataSet iDataSet, int i) {
        return iDataSet.getEntryForIndex(i).getY() == 0.0f || iDataSet.getEntryForIndex(getValidIndex(iDataSet, i + 1)).getY() == 0.0f;
    }

    private boolean judgeNotDraw(IDataSet iDataSet, int i) {
        return iDataSet.getEntryForIndex(getValidIndex(iDataSet, i)).getY() < 0.0f || iDataSet.getEntryForIndex(getValidIndex(iDataSet, i + 1)).getY() < 0.0f;
    }

    private boolean judgeNotDrawFillPath(IDataSet iDataSet, int i) {
        return iDataSet.getEntryForIndex(getValidIndex(iDataSet, i)).getY() < 0.0f;
    }

    public void clearCacheData() {
        Arrays.fill(this.mLastCirclesAxis, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawCircles(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        DataSetImageCache dataSetImageCache;
        Bitmap bitmap;
        boolean z3;
        float f3;
        if (this.systemCirclesMode) {
            super.drawCircles(canvas);
            return;
        }
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        float phaseY = this.mAnimator.getPhaseY();
        float fAbs = (Math.abs(this.mChart.getHighestVisibleX() - this.mChart.getLowestVisibleX()) / 2.0f) + this.mChart.getLowestVisibleX();
        float f4 = 0.0f;
        boolean z4 = false;
        if (this.circlesMode) {
            this.mCirclesBuffer[0] = fAbs;
        } else {
            this.mCirclesBuffer[0] = 0.0f;
        }
        boolean z5 = true;
        this.mCirclesBuffer[1] = 0.0f;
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
                boolean z6 = (!iLineDataSet.isDrawCircleHoleEnabled() || circleHoleRadius >= circleRadius || circleHoleRadius <= f4) ? z4 : z5 ? 1 : 0;
                boolean z7 = (z6 && iLineDataSet.getCircleHoleColor() == 1122867) ? z5 ? 1 : 0 : z4;
                if (this.mImageCaches.containsKey(iLineDataSet)) {
                    dataSetImageCache = this.mImageCaches.get(iLineDataSet);
                    f2 = f4;
                } else {
                    dataSetImageCache = new DataSetImageCache();
                    f2 = f4;
                    this.mImageCaches.put(iLineDataSet, dataSetImageCache);
                }
                if (dataSetImageCache.init(iLineDataSet)) {
                    dataSetImageCache.fill(iLineDataSet, z6, z7);
                }
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                int i2 = xBounds.range;
                int i3 = xBounds.min;
                int i4 = i2 + i3;
                this.isDrawNewCircle = z4;
                boolean z8 = z5 ? 1 : 0;
                ?? r7 = z5;
                while (i3 <= i4) {
                    z = z4;
                    ?? entryForIndex = iLineDataSet.getEntryForIndex(i3);
                    if (entryForIndex != 0) {
                        boolean z9 = z8;
                        if (entryForIndex instanceof SmartScaleCircleFlagEntry) {
                            z9 = ((SmartScaleCircleFlagEntry) entryForIndex).getCircleVisible() ? z ? 1 : 0 : r7;
                        }
                        if (this.circlesMode) {
                            this.mCirclesBuffer[z ? 1 : 0] = fAbs;
                        } else {
                            this.mCirclesBuffer[z ? 1 : 0] = entryForIndex.getX();
                        }
                        this.mCirclesBuffer[r7] = entryForIndex.getY() * phaseY;
                        if (entryForIndex.getY() < f2) {
                            f3 = phaseY;
                            z3 = r7;
                        } else {
                            transformer.pointValuesToPixel(this.mCirclesBuffer);
                            if (this.mViewPortHandler.isInBoundsRight(this.mCirclesBuffer[z ? 1 : 0])) {
                                if (this.mViewPortHandler.isInBoundsLeft(this.mCirclesBuffer[z ? 1 : 0]) && this.mViewPortHandler.isInBoundsY(this.mCirclesBuffer[r7])) {
                                    Bitmap bitmap2 = dataSetImageCache.getBitmap(i3);
                                    this.mRenderPaint.setColor(iLineDataSet.getColor());
                                    if (z9 || bitmap2 == null) {
                                        f3 = phaseY;
                                        z3 = true;
                                    } else {
                                        this.isDrawNewCircle = true;
                                        this.lastIndex = i3;
                                        float[] fArr = this.mLastCirclesAxis;
                                        int i5 = i * 2;
                                        z3 = true;
                                        float[] fArr2 = this.mCirclesBuffer;
                                        fArr[i5] = fArr2[z ? 1 : 0] - circleRadius;
                                        fArr[i5 + 1] = fArr2[1] - circleRadius;
                                        f3 = phaseY;
                                        canvas.drawBitmap(bitmap2, fArr2[z ? 1 : 0] - circleRadius, fArr2[1] - circleRadius, (Paint) null);
                                    }
                                }
                            }
                        }
                        i3++;
                        z4 = z ? 1 : 0;
                        phaseY = f3;
                        r7 = z3;
                        z8 = z9;
                    }
                    f = phaseY;
                    break;
                }
                f = phaseY;
                z = z4;
                z2 = r7;
                if (!this.isDrawNewCircle) {
                    int i6 = i * 2;
                    int i7 = i6 + 1;
                    if (this.mLastCirclesAxis[i7] > f2 && (bitmap = dataSetImageCache.getBitmap(this.lastIndex)) != null) {
                        float[] fArr3 = this.mLastCirclesAxis;
                        canvas.drawBitmap(bitmap, fArr3[i6], fArr3[i7], (Paint) null);
                    }
                }
            } else {
                f = phaseY;
                f2 = f4;
                z = z4;
                z2 = z5 ? 1 : 0;
            }
            i++;
            f4 = f2;
            z4 = z;
            phaseY = f;
            z5 = z2;
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas canvas) {
        if (this.drawIndicatorLine) {
            drawIndicatorLine(canvas);
        }
        super.drawExtras(canvas);
    }

    /* JADX WARN: Type inference failed for: r13v22, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinear(Canvas canvas, ILineDataSet iLineDataSet) {
        char c;
        DashPathEffect dashPathEffect;
        int entryCount = iLineDataSet.getEntryCount();
        boolean z = iLineDataSet.getMode() == LineDataSet.Mode.STEPPED;
        char c2 = 4;
        int i = z ? 4 : 2;
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        float phaseY = this.mAnimator.getPhaseY();
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        Canvas canvas2 = iLineDataSet.isDashedLineEnabled() ? this.mBitmapCanvas : canvas;
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        if (iLineDataSet.isDrawFilledEnabled() && entryCount > 0) {
            drawLinearFill(canvas, iLineDataSet, transformer, this.mXBounds);
        }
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
                this.mLineBuffer[0] = isBoundary(entryForIndex.getX(), true);
                this.mLineBuffer[1] = isBoundary(entryForIndex.getY() * phaseY, false);
                if (i3 < this.mXBounds.max) {
                    ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i3 + 1);
                    if (entryForIndex2 == 0) {
                        break;
                    }
                    if (z) {
                        c = c2;
                        this.mLineBuffer[2] = isBoundary(entryForIndex2.getX(), true);
                        float[] fArr = this.mLineBuffer;
                        float f = fArr[1];
                        fArr[3] = f;
                        fArr[c] = fArr[2];
                        fArr[5] = f;
                        fArr[6] = isBoundary(entryForIndex2.getX(), true);
                        this.mLineBuffer[7] = isBoundary(entryForIndex2.getY() * phaseY, false);
                    } else {
                        c = c2;
                        this.mLineBuffer[2] = isBoundary(entryForIndex2.getX(), true);
                        this.mLineBuffer[3] = isBoundary(entryForIndex2.getY() * phaseY, false);
                    }
                } else {
                    c = c2;
                    float[] fArr2 = this.mLineBuffer;
                    fArr2[2] = fArr2[0];
                    fArr2[3] = fArr2[1];
                }
                transformer.pointValuesToPixel(this.mLineBuffer);
                if (!this.mViewPortHandler.isInBoundsRight(this.mLineBuffer[0])) {
                    break;
                }
                if (this.mViewPortHandler.isInBoundsLeft(this.mLineBuffer[2]) && (this.mViewPortHandler.isInBoundsTop(this.mLineBuffer[1]) || this.mViewPortHandler.isInBoundsBottom(this.mLineBuffer[3]))) {
                    if (iLineDataSet.getColors().size() > 1) {
                        this.mRenderPaint.setColor(iLineDataSet.getColor(i3));
                    } else {
                        this.mRenderPaint.setColor(iLineDataSet.getColor());
                    }
                    if (!judgeDisconnDashLine(iLineDataSet, i3) || (dashPathEffect = this.disConnDashEffect) == null) {
                        this.mRenderPaint.setPathEffect(null);
                    } else {
                        this.mRenderPaint.setPathEffect(dashPathEffect);
                    }
                    if (!judgeNotDraw(iLineDataSet, i3)) {
                        canvas2.drawLines(this.mLineBuffer, 0, i2, this.mRenderPaint);
                    }
                }
            } else {
                c = c2;
            }
            i3++;
            c2 = c;
        }
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.heytap.health.core.widget.charts.renderer.FilledLineChartRenderer
    public void generateFilledPath(ILineDataSet iLineDataSet, int i, int i2, Path path) {
        float fillLinePosition = iLineDataSet.getFillFormatter().getFillLinePosition(iLineDataSet, this.mChart);
        float phaseY = this.mAnimator.getPhaseY();
        boolean z = false;
        boolean z2 = iLineDataSet.getMode() == LineDataSet.Mode.STEPPED;
        path.reset();
        ?? entryForIndex = 0;
        BaseEntry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
        while (true) {
            if (i > i2) {
                break;
            }
            ?? entryForIndex3 = iLineDataSet.getEntryForIndex(i);
            if (entryForIndex3.getY() >= 0.0f || z) {
                if (!z) {
                    path.moveTo(entryForIndex3.getX(), fillLinePosition < 0.0f ? 0.0f : fillLinePosition);
                    path.lineTo(entryForIndex3.getX(), entryForIndex3.getY() * phaseY >= 0.0f ? entryForIndex3.getY() * phaseY : 0.0f);
                    z = true;
                }
                if (z2) {
                    path.lineTo(entryForIndex3.getX(), entryForIndex2.getY() * phaseY);
                }
                if (judgeNotDrawFillPath(iLineDataSet, i)) {
                    entryForIndex = iLineDataSet.getEntryForIndex(i - 1);
                    break;
                } else {
                    path.lineTo(entryForIndex3.getX(), entryForIndex3.getY() * phaseY);
                    entryForIndex2 = entryForIndex3;
                }
            }
            i++;
            entryForIndex2 = entryForIndex2;
            entryForIndex = entryForIndex3;
        }
        if (entryForIndex != 0) {
            path.lineTo(entryForIndex.getX(), fillLinePosition);
        }
        path.close();
    }

    public void setCirclesMode(boolean z) {
        this.circlesMode = z;
    }

    public void setDisConnDashEffect(DashPathEffect dashPathEffect) {
        this.disConnDashEffect = dashPathEffect;
    }

    public void setDrawIndicatorLine(boolean z) {
        this.drawIndicatorLine = z;
    }

    public void setFilledCircleRadius(float f) {
        this.filledCircleRadius = f;
    }

    public void setSystemCirclesMode(boolean z) {
        this.systemCirclesMode = z;
    }
}
