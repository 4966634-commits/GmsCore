package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.components.counter.VisibleHighestCounter;
import com.heytap.health.core.widget.charts.components.counter.VisibleHighestYCounter;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthRateChartRenderer extends FilledLineChartRenderer {
    private final String TAG;
    private final VisibleHighestYCounter counter;
    protected Path cubicPath2;
    private boolean drawLineMode;
    private float[] mCirclesBuffer;
    private HashMap<IDataSet, DataSetImageCache> mImageCaches;
    private float[] mLineBuffer;
    private final ArrayList<Entry> pathList;
    private float phaseY;
    private float upX;
    private float xCutInterval;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.HealthRateChartRenderer$1, reason: invalid class name */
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
                ((DataRenderer) HealthRateChartRenderer.this).mRenderPaint.setColor(iLineDataSet.getCircleColor(i));
                if (z2) {
                    this.mCirclePathBuffer.reset();
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleRadius, Path.Direction.CW);
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleHoleRadius, Path.Direction.CCW);
                    canvas.drawPath(this.mCirclePathBuffer, ((DataRenderer) HealthRateChartRenderer.this).mRenderPaint);
                } else {
                    canvas.drawCircle(circleRadius, circleRadius, circleRadius, ((DataRenderer) HealthRateChartRenderer.this).mRenderPaint);
                    if (z) {
                        canvas.drawCircle(circleRadius, circleRadius, circleHoleRadius, ((LineChartRenderer) HealthRateChartRenderer.this).mCirclePaintInner);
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

    public HealthRateChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.TAG = "HealthRateChartRenderer";
        this.drawLineMode = true;
        this.counter = new VisibleHighestYCounter();
        this.xCutInterval = 0.0f;
        this.cubicPath2 = new Path();
        this.pathList = new ArrayList<>();
        this.upX = 0.0f;
        this.phaseY = 1.0f;
        this.mLineBuffer = new float[4];
        this.mCirclesBuffer = new float[2];
        this.mImageCaches = new HashMap<>();
    }

    private void disconnectLine(Entry entry, Entry entry2, Path path) {
        path.moveTo(entry2.getX(), entry2.getY() * this.phaseY);
    }

    private float getDrawY(float f, float f2) {
        return f - ((f - f2) * this.phaseY);
    }

    private boolean judgeXCutInterval(Entry entry, Entry entry2) {
        return entry2.getX() - entry.getX() > this.xCutInterval;
    }

    /* JADX WARN: Type inference failed for: r12v13, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v22, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    private void originDrawLinear(Canvas canvas, ILineDataSet iLineDataSet) {
        int entryCount = iLineDataSet.getEntryCount();
        boolean z = iLineDataSet.getMode() == LineDataSet.Mode.STEPPED;
        int i = z ? 4 : 2;
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        float phaseY = this.mAnimator.getPhaseY();
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        Canvas canvas2 = iLineDataSet.isDashedLineEnabled() ? this.mBitmapCanvas : canvas;
        this.mXBounds.set(this.mChart, iLineDataSet);
        if (iLineDataSet.isDrawFilledEnabled() && entryCount > 0) {
            drawLinearFill(canvas, iLineDataSet, transformer, this.mXBounds);
        }
        float height = this.mChart.getHeight() / 2.0f;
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
                        if (z) {
                            this.mLineBuffer[2] = entryForIndex2.getX();
                            float[] fArr = this.mLineBuffer;
                            float f = fArr[1];
                            fArr[3] = f;
                            fArr[4] = fArr[2];
                            fArr[5] = f;
                            fArr[6] = entryForIndex2.getX();
                            this.mLineBuffer[7] = ((entryForIndex2.getY() - height) * phaseY) + height;
                        } else {
                            this.mLineBuffer[2] = entryForIndex2.getX();
                            this.mLineBuffer[3] = ((entryForIndex2.getY() - height) * phaseY) + height;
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
                    if (entryForIndex3 != 0 && entryForIndex4 != 0 && entryForIndex4.getY() > 0.0f && entryForIndex3.getY() > 0.0f && Math.abs(entryForIndex4.getX() - entryForIndex3.getX()) <= 1.0f) {
                        i7++;
                        this.mLineBuffer[i6] = entryForIndex3.getX();
                        int i8 = i6 + 2;
                        this.mLineBuffer[i6 + 1] = entryForIndex3.getY() * phaseY;
                        if (z) {
                            this.mLineBuffer[i8] = entryForIndex4.getX();
                            this.mLineBuffer[i6 + 3] = entryForIndex3.getY() * phaseY;
                            this.mLineBuffer[i6 + 4] = entryForIndex4.getX();
                            i8 = i6 + 6;
                            this.mLineBuffer[i6 + 5] = entryForIndex3.getY() * phaseY;
                        }
                        this.mLineBuffer[i8] = entryForIndex4.getX();
                        this.mLineBuffer[i8 + 1] = entryForIndex4.getY() * phaseY;
                        i6 = i8 + 2;
                    }
                    i5++;
                }
                if (i6 > 0) {
                    transformer.pointValuesToPixel(this.mLineBuffer);
                    int iMax = Math.max(i7 * i, i) * 2;
                    this.mRenderPaint.setColor(iLineDataSet.getColor());
                    canvas2.drawLines(this.mLineBuffer, 0, iMax, this.mRenderPaint);
                }
            }
        }
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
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
        if (this.drawLineMode) {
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
                        if (entryForIndex.getY() > f) {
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
                        f = 0.0f;
                    }
                }
                i++;
                z = false;
                f = 0.0f;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(Canvas canvas, ILineDataSet iLineDataSet) {
        if (iLineDataSet.getEntryCount() >= 1) {
            this.mRenderPaint.setStrokeWidth(iLineDataSet.getLineWidth());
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        if (this.drawLineMode) {
            Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
            this.mXBounds.set(this.mChart, iLineDataSet);
            this.cubicPath.reset();
            this.cubicPath2.reset();
            this.pathList.clear();
            float yMax = (iLineDataSet.getYMax() + iLineDataSet.getYMin()) / 2.0f;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            if (xBounds.range >= 1) {
                Entry entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
                float drawY = getDrawY(yMax, entryForIndex.getY());
                this.cubicPath.moveTo(entryForIndex.getX(), drawY);
                this.cubicPath2.moveTo(entryForIndex.getX(), drawY);
                int i = this.mXBounds.min + 1;
                while (true) {
                    BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                    if (i > xBounds2.range + xBounds2.min) {
                        break;
                    }
                    Entry entryForIndex2 = iLineDataSet.getEntryForIndex(i);
                    TimeStampedData timeStampedData = (entryForIndex2.getData() == null || !(entryForIndex2.getData() instanceof TimeStampedData)) ? null : (TimeStampedData) entryForIndex2.getData();
                    float x = entryForIndex.getX() + ((entryForIndex2.getX() - entryForIndex.getX()) / 2.0f);
                    if (timeStampedData == null || !timeStampedData.isDisconnect()) {
                        float drawY2 = getDrawY(yMax, entryForIndex.getY());
                        float drawY3 = getDrawY(yMax, entryForIndex2.getY());
                        this.cubicPath.cubicTo(x, drawY2, x, drawY3, entryForIndex2.getX(), drawY3);
                        this.cubicPath2.cubicTo(x, drawY2, x, drawY3, entryForIndex2.getX(), drawY3);
                        if (drawY2 <= 0.0f || drawY3 <= 0.0f) {
                            f2b.g("HealthRateChartRenderer", "error data:" + drawY2 + "/" + drawY3 + "/prev.getY():" + entryForIndex.getY() + "/cur.getY():" + entryForIndex2.getY() + "/phaseY:" + this.phaseY);
                            StringBuilder sb = new StringBuilder();
                            sb.append("curX:");
                            sb.append(entryForIndex2.getX());
                            sb.append("/");
                            sb.append(entryForIndex.getX());
                            f2b.g("HealthRateChartRenderer", sb.toString());
                        }
                    } else {
                        disconnectLine(entryForIndex, entryForIndex2, i, yMax);
                    }
                    i++;
                    entryForIndex = entryForIndex2;
                }
            } else if (iLineDataSet.getEntryCount() > 0) {
                float lowestVisibleX = this.mChart.getLowestVisibleX();
                float highestVisibleX = this.mChart.getHighestVisibleX();
                ?? entryForXValue = iLineDataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
                ?? entryForXValue2 = iLineDataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
                if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                    this.pathList.add(entryForXValue);
                }
            }
            if (iLineDataSet.isDrawFilledEnabled()) {
                this.cubicFillPath.reset();
                this.cubicFillPath.addPath(this.cubicPath);
                drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
            }
            this.mRenderPaint.setColor(iLineDataSet.getColor());
            this.mRenderPaint.setAlpha((int) (Math.min(1.0f, this.phaseY * 1.5015016f) * 255.0f));
            this.mRenderPaint.setStyle(Paint.Style.STROKE);
            transformer.pathValueToPixel(this.cubicPath2);
            this.mBitmapCanvas.drawPath(this.cubicPath2, this.mRenderPaint);
            if (this.pathList.size() > 0) {
                drawCircles(transformer, iLineDataSet);
            }
            this.mRenderPaint.setPathEffect(null);
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinear(Canvas canvas, ILineDataSet iLineDataSet) {
        if (this.drawLineMode) {
            this.mXBounds.set(this.mChart, iLineDataSet);
            VisibleHighestYCounter visibleHighestYCounter = this.counter;
            BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
            visibleHighestYCounter.init(xBounds.min, xBounds.max, iLineDataSet, this.mChart);
            originDrawLinear(canvas, iLineDataSet);
        }
    }

    public VisibleHighestCounter getVisibleHighestCounter() {
        return this.counter;
    }

    public void setDrawLineMode(boolean z) {
        this.drawLineMode = z;
    }

    public void setPhaseY(float f) {
        this.phaseY = f;
    }

    public void setxCutInterval(float f) {
        this.xCutInterval = f;
    }

    private void disconnectLine(Entry entry, Entry entry2, int i, float f) {
        this.cubicPath.lineTo(entry.getX(), 0.0f);
        this.cubicPath.lineTo(entry2.getX(), 0.0f);
        this.cubicPath.lineTo(entry2.getX(), entry2.getY() * this.phaseY);
        this.cubicPath2.moveTo(entry2.getX(), getDrawY(f, entry2.getY()));
        if (this.upX == entry.getX() || i == this.mXBounds.min + 1) {
            Entry entry3 = new Entry();
            entry3.setX(entry.getX());
            entry3.setY(getDrawY(f, entry.getY()));
            this.pathList.add(entry3);
        }
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (i == xBounds.range + xBounds.min) {
            Entry entry4 = new Entry();
            entry4.setX(entry2.getX());
            entry4.setY(getDrawY(f, entry2.getY()));
            this.pathList.add(entry4);
        }
        if (this.mXBounds.range == 1) {
            Entry entry5 = new Entry();
            entry5.setX(entry.getX());
            entry5.setY(getDrawY(f, entry.getY()));
            this.pathList.add(entry5);
        }
        this.upX = entry2.getX();
    }

    private void drawCircles(Transformer transformer, ILineDataSet iLineDataSet) {
        float circleRadius = iLineDataSet.getCircleRadius();
        this.mCirclePaintInner.setColor(iLineDataSet.getColor());
        this.mCirclePaintInner.setStyle(Paint.Style.FILL);
        Iterator<Entry> it = this.pathList.iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            MPPointD pixelForValues = transformer.getPixelForValues(next.getX(), next.getY());
            this.mBitmapCanvas.drawCircle((float) pixelForValues.x, (float) pixelForValues.y, circleRadius, this.mCirclePaintInner);
        }
    }
}
