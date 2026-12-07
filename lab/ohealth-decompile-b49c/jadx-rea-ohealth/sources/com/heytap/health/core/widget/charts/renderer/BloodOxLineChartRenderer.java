package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.LineRadarDataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.OnHighestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.listener.OnLowestVisibleIndexChangeListener;
import com.heytap.health.core.widget.charts.renderer.FilledLineChartRenderer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class BloodOxLineChartRenderer extends HealthLineChartRenderer {
    protected float barWidth;
    protected boolean disconnect;
    private ArrayList<Float> disconnectPoints;
    private Path dottedPath;
    private PathEffect dottedPathEffect;
    private Color downColor;
    private Drawable downDrawable;
    float hel;
    private int highestVisibleIndex;
    private int lowestVisibleIndex;
    private float[] mBodyBuffers;
    protected float[] manualPoint;
    protected float manualRadius;
    private GradientColor normalGradientColor;
    private OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener;
    private OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener;
    private Color upColor;
    private Drawable upDrawable;
    private GradientColor urgentGradientColor;
    private float urgentNumber;
    private GradientColor warnGradientColor;
    protected float warnNumber;

    /* renamed from: com.heytap.health.core.widget.charts.renderer.BloodOxLineChartRenderer$1, reason: invalid class name */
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

    public BloodOxLineChartRenderer(LineDataProvider lineDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.warnNumber = 90.0f;
        this.urgentNumber = 80.0f;
        this.disconnect = true;
        this.highestVisibleIndex = -1;
        this.lowestVisibleIndex = -1;
        this.dottedPath = new Path();
        this.hel = 0.0f;
        this.mBodyBuffers = new float[4];
        this.manualPoint = new float[2];
        this.barWidth = Utils.convertDpToPixel(5.0f);
        this.manualRadius = Utils.convertDpToPixel(2.0f);
    }

    private void buildBottomPath(Path path, Entry entry, Entry entry2, float f) {
        path.lineTo(entry.getX(), f);
        path.lineTo(entry2.getX(), f);
        path.lineTo(entry2.getX(), entry2.getY() * this.phaseY);
    }

    private void buildCubicPath(Path path, Entry entry, Entry entry2) {
        float x = entry.getX() + ((entry2.getX() - entry.getX()) / 2.0f);
        float fIsBoundary = isBoundary(x, true);
        float f = this.hel;
        float fIsBoundary2 = isBoundary(f - ((f - entry.getY()) * this.phaseY), false);
        float fIsBoundary3 = isBoundary(x, true);
        float f2 = this.hel;
        float fIsBoundary4 = isBoundary(f2 - ((f2 - entry2.getY()) * this.phaseY), false);
        float fIsBoundary5 = isBoundary(entry2.getX(), true);
        float f3 = this.hel;
        path.cubicTo(fIsBoundary, fIsBoundary2, fIsBoundary3, fIsBoundary4, fIsBoundary5, isBoundary(f3 - ((f3 - entry2.getY()) * this.phaseY), false));
    }

    private boolean checkEntryIsNull(ILineDataSet iLineDataSet, int i) {
        return i > iLineDataSet.getEntryCount() - 1 || i < 0;
    }

    private void drawCanvas(Transformer transformer, GradientColor gradientColor, float[] fArr) {
        if (fArr == null || fArr.length != 4) {
            return;
        }
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(fArr[0], fArr[1], fArr[2], fArr[3]);
        setGradientColorForPaint(this.mRenderPaint, gradientColor, fArr);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        drawDottedLine(transformer, this.dottedPath);
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        drawDisconnectPoints(this.mBitmapCanvas, this.mRenderPaint, transformer, this.disconnectPoints);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.restore();
    }

    private void drawDisconnectPoints(Canvas canvas, Paint paint, Transformer transformer, List<Float> list) {
        if (list.size() == 0 || list.size() % 2 != 0) {
            return;
        }
        for (int i = 0; i < list.size(); i += 2) {
            float[] fArr = {list.get(i).floatValue(), list.get(i + 1).floatValue()};
            transformer.pointValuesToPixel(fArr);
            canvas.drawCircle(fArr[0], fArr[1], 5.0f, paint);
        }
    }

    private void drawDottedLine(Transformer transformer, Path path) {
        PathEffect pathEffect = this.dottedPathEffect;
        if (pathEffect != null) {
            this.mRenderPaint.setPathEffect(pathEffect);
        } else {
            this.mRenderPaint.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        }
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.drawPath(path, this.mRenderPaint);
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    private void drawManualCircular(Canvas canvas, ILineDataSet iLineDataSet) {
        float phaseY = this.mAnimator.getPhaseY();
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.mXBounds.set(this.mChart, iLineDataSet);
        this.mValuePaint.setColor(iLineDataSet.getColor());
        this.mValuePaint.setStyle(Paint.Style.FILL);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            int i = xBounds.min;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                ?? entryForIndex = iLineDataSet.getEntryForIndex(i);
                this.manualPoint[0] = entryForIndex.getX();
                this.manualPoint[1] = entryForIndex.getY() * phaseY;
                transformer.pointValuesToPixel(this.manualPoint);
                float[] fArr = this.manualPoint;
                canvas.drawCircle(fArr[0], fArr[1], this.manualRadius, this.mValuePaint);
                i++;
            }
        }
        this.mValuePaint.setPathEffect(null);
    }

    private boolean isDottedLine(Entry entry, Entry entry2) {
        if (entry.getData() != null && entry2.getData() != null) {
            TimeStampedData timeStampedData = (TimeStampedData) entry.getData();
            TimeStampedData timeStampedData2 = (TimeStampedData) entry2.getData();
            if (timeStampedData.getBloodOxDottedFlag() && timeStampedData2.getBloodOxDottedFlag()) {
                return true;
            }
        }
        return false;
    }

    private boolean isInVisibleBounds(float f) {
        return f >= this.mChart.getLowestVisibleX() && f <= this.mChart.getHighestVisibleX();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.github.mikephil.charting.data.Entry] */
    private boolean judgeSinglePoint(ILineDataSet iLineDataSet, int i) {
        ?? entryForIndex = iLineDataSet.getEntryForIndex(i);
        int i2 = i - 1;
        boolean zJudgeXCutInterval = !checkEntryIsNull(iLineDataSet, i2) ? judgeXCutInterval(iLineDataSet.getEntryForIndex(i2).getX(), entryForIndex.getX()) : true;
        int i3 = i + 1;
        if (checkEntryIsNull(iLineDataSet, i3)) {
            return zJudgeXCutInterval;
        }
        return zJudgeXCutInterval && judgeXCutInterval(entryForIndex.getX(), iLineDataSet.getEntryForIndex(i3).getX());
    }

    private void renderFillDrawable(ILineDataSet iLineDataSet, Transformer transformer, float f) {
        setFillDrawableForDataSet(iLineDataSet, this.upDrawable);
        renderFillPath(iLineDataSet, transformer, this.cubicPathForFill, false, false, false, true, 0.0f, 0.0f, 0.0f, f);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer
    public void disconnectLine(Canvas canvas, Transformer transformer, Entry entry, Entry entry2, float f) {
        if (entry.getX() < 0.0f || entry2.getX() < 0.0f) {
            return;
        }
        buildBottomPath(this.cubicPathForFill, entry, entry2, f);
        this.cubicPath.moveTo(entry2.getX(), entry2.getY() * this.phaseY);
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(Canvas canvas, ILineDataSet iLineDataSet) {
        if (iLineDataSet.getEntryCount() >= 1) {
            this.mRenderPaint.setStrokeWidth(iLineDataSet.getLineWidth());
            this.mRenderPaint.setPathEffect(iLineDataSet.getDashPathEffect());
            int i = AnonymousClass1.$SwitchMap$com$github$mikephil$charting$data$LineDataSet$Mode[iLineDataSet.getMode().ordinal()];
            if (i == 1) {
                drawFragmentBar(canvas, iLineDataSet);
            } else if (i == 3) {
                drawManualCircular(canvas, iLineDataSet);
            } else if (i != 4) {
                drawLinear(canvas, iLineDataSet);
            } else {
                drawHorizontalBezier(iLineDataSet);
            }
            this.mRenderPaint.setPathEffect(null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.github.mikephil.charting.data.Entry] */
    public void drawFragmentBar(Canvas canvas, ILineDataSet iLineDataSet) {
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.phaseY = this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        float[] fArr = {this.barWidth / 2.0f};
        transformer.pixelsToValue(fArr);
        float f = fArr[0];
        this.mHighlightPaint.setColor(iLineDataSet.getFillColor());
        this.mHighlightPaint.setStyle(Paint.Style.FILL);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            int i = xBounds.min;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i > xBounds2.range + xBounds2.min) {
                    break;
                }
                float x = iLineDataSet.getEntryForIndex(i).getX();
                float fContentTop = this.mViewPortHandler.contentTop();
                float fContentBottom = this.mViewPortHandler.contentBottom();
                float[] fArr2 = this.mBodyBuffers;
                fArr2[0] = x - f;
                fArr2[1] = fContentTop;
                fArr2[2] = x + f;
                fArr2[3] = fContentBottom;
                transformer.pointValuesToPixel(fArr2);
                float[] fArr3 = this.mBodyBuffers;
                canvas.drawRect(fArr3[0], fArr3[1], fArr3[2], fArr3[3], this.mHighlightPaint);
                i++;
            }
        } else if (iLineDataSet.getEntryCount() == 1) {
            float x2 = iLineDataSet.getEntryForIndex(0).getX();
            float fContentTop2 = this.mViewPortHandler.contentTop();
            float fContentBottom2 = this.mViewPortHandler.contentBottom();
            float[] fArr4 = this.mBodyBuffers;
            fArr4[0] = x2 - f;
            fArr4[1] = fContentTop2;
            fArr4[2] = x2 + f;
            fArr4[3] = fContentBottom2;
            transformer.pointValuesToPixel(fArr4);
            float[] fArr5 = this.mBodyBuffers;
            canvas.drawRect(fArr5[0], fArr5[1], fArr5[2], fArr5[3], this.mHighlightPaint);
        }
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v38, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(ILineDataSet iLineDataSet) {
        char c;
        char c2;
        char c3;
        float y;
        int i;
        int i2;
        ?? r20;
        float y2;
        float y3;
        int i3;
        boolean z;
        Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
        this.yAxisMin = this.mChart.getAxis(iLineDataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, iLineDataSet);
        initBound(iLineDataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        this.dottedPath.reset();
        this.disconnectPoints = new ArrayList<>();
        this.hel = (iLineDataSet.getYMax() + iLineDataSet.getYMin()) / 2.0f;
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        boolean z2 = false;
        if (xBounds.range >= 1) {
            ?? entryForIndex = iLineDataSet.getEntryForIndex(xBounds.min);
            if (entryForIndex.getY() < 0.0f || !isInVisibleBounds(entryForIndex.getX())) {
                y2 = 0.0f;
                i2 = 0;
            } else {
                y2 = entryForIndex.getY();
                i2 = this.mXBounds.min;
            }
            if (entryForIndex.getY() > 100.0f || entryForIndex.getY() <= 0.0f || !isInVisibleBounds(entryForIndex.getX())) {
                y3 = 100.0f;
                i = 0;
            } else {
                i = this.mXBounds.min;
                y3 = entryForIndex.getY();
            }
            if (judgeSinglePoint(iLineDataSet, this.mXBounds.min)) {
                this.disconnectPoints.add(Float.valueOf(entryForIndex.getX()));
                ArrayList<Float> arrayList = this.disconnectPoints;
                float f = this.hel;
                c2 = 2;
                arrayList.add(Float.valueOf(f - ((f - entryForIndex.getY()) * this.phaseY)));
            } else {
                c2 = 2;
            }
            Path path = this.cubicPath;
            float fIsBoundary = isBoundary(entryForIndex.getX(), true);
            float f2 = this.hel;
            c3 = 3;
            path.moveTo(fIsBoundary, isBoundary(f2 - ((f2 - entryForIndex.getY()) * this.phaseY), false));
            Path path2 = this.cubicPathForFill;
            float fIsBoundary2 = isBoundary(entryForIndex.getX(), true);
            float f3 = this.hel;
            c = 1;
            path2.moveTo(fIsBoundary2, isBoundary(f3 - ((f3 - entryForIndex.getY()) * this.phaseY), false));
            int i4 = this.mXBounds.min + 1;
            float f4 = y2;
            Entry entry = entryForIndex;
            float y4 = f4;
            while (true) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
                if (i4 > xBounds2.range + xBounds2.min) {
                    break;
                }
                int i5 = i;
                ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i4);
                entry.getX();
                entryForIndex2.getX();
                entry.getX();
                if (entryForIndex2.getY() < y4 || !isInVisibleBounds(entryForIndex2.getX())) {
                    i3 = i2;
                } else {
                    y4 = entryForIndex2.getY();
                    i3 = i4;
                }
                float f5 = y4;
                if (entryForIndex2.getY() <= y3 && entryForIndex2.getY() > 0.0f && isInVisibleBounds(entryForIndex2.getX())) {
                    y3 = entryForIndex2.getY();
                    i5 = i4;
                }
                if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                    disconnectLine(this.mBitmapCanvas, transformer, entry, entryForIndex2, this.yAxisMin);
                    BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                    if (i4 <= xBounds3.min + xBounds3.range && judgeSinglePoint(iLineDataSet, i4)) {
                        this.disconnectPoints.add(Float.valueOf(entryForIndex2.getX()));
                        ArrayList<Float> arrayList2 = this.disconnectPoints;
                        float f6 = this.hel;
                        arrayList2.add(Float.valueOf(f6 - ((f6 - entryForIndex2.getY()) * this.phaseY)));
                    }
                    z = z2;
                } else if (isDottedLine(entry, entryForIndex2)) {
                    Path path3 = this.cubicPath;
                    float x = entryForIndex2.getX();
                    float f7 = this.hel;
                    z = z2;
                    path3.moveTo(x, f7 - ((f7 - entryForIndex2.getY()) * this.phaseY));
                    this.dottedPath.moveTo(entry.getX(), entry.getY());
                    buildCubicPath(this.dottedPath, entry, entryForIndex2);
                    buildCubicPath(this.cubicPathForFill, entry, entryForIndex2);
                } else {
                    z = z2;
                    buildCubicPath(this.cubicPath, entry, entryForIndex2);
                    buildCubicPath(this.cubicPathForFill, entry, entryForIndex2);
                }
                i4++;
                entry = entryForIndex2;
                i = i5;
                y4 = f5;
                i2 = i3;
                z2 = z;
            }
            r20 = z2;
            y = y3;
        } else {
            boolean z3 = false;
            c = 1;
            c2 = 2;
            c3 = 3;
            if (iLineDataSet.getEntryCount() > 0) {
                float lowestVisibleX = this.mChart.getLowestVisibleX();
                float highestVisibleX = this.mChart.getHighestVisibleX();
                ?? entryForXValue = iLineDataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
                ?? entryForXValue2 = iLineDataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
                if (entryForXValue.getY() <= 0.0f || !isInVisibleBounds(entryForXValue.getX())) {
                    i2 = 0;
                } else {
                    entryForXValue.getY();
                    i2 = this.mXBounds.min;
                }
                if (entryForXValue.getY() >= 100.0f || !isInVisibleBounds(entryForXValue.getX())) {
                    y = 100.0f;
                    i = 0;
                } else {
                    i = this.mXBounds.min;
                    y = entryForXValue.getY();
                }
                if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                    this.disconnectPoints.add(Float.valueOf(entryForXValue.getX()));
                    ArrayList<Float> arrayList3 = this.disconnectPoints;
                    float f8 = this.hel;
                    arrayList3.add(Float.valueOf(f8 - ((f8 - entryForXValue.getY()) * this.phaseY)));
                }
                OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener = this.onLowestVisibleIndexChangeListener;
                if (onLowestVisibleIndexChangeListener != null) {
                    onLowestVisibleIndexChangeListener.onLowestVisibleChange(y);
                }
                OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener = this.onHighestVisibleIndexChangeListener;
                r20 = z3;
                if (onHighestVisibleIndexChangeListener != null) {
                    onHighestVisibleIndexChangeListener.onHighestVisibleChange(this.highestVisibleIndex);
                    r20 = z3;
                }
            } else {
                y = 100.0f;
                i = 0;
                i2 = 0;
                r20 = z3;
            }
        }
        OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener2 = this.onHighestVisibleIndexChangeListener;
        if (onHighestVisibleIndexChangeListener2 != null && i2 != this.highestVisibleIndex) {
            this.highestVisibleIndex = i2;
            onHighestVisibleIndexChangeListener2.onHighestVisibleChange(i2);
        }
        OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener2 = this.onLowestVisibleIndexChangeListener;
        if (onLowestVisibleIndexChangeListener2 != null && i != this.lowestVisibleIndex) {
            this.lowestVisibleIndex = i;
            onLowestVisibleIndexChangeListener2.onLowestVisibleChange(y);
        }
        this.mRenderPaint.setColor(iLineDataSet.getColor());
        this.mRenderPaint.setAlpha((int) (Math.min(1.0f, this.phaseY * 1.5015016f) * 255.0f));
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        transformer.pathValueToPixel(this.cubicPath);
        transformer.pathValueToPixel(this.dottedPath);
        float f9 = this.warnNumber;
        float f10 = this.urgentNumber;
        float[] fArr = new float[4];
        fArr[r20] = 0.0f;
        fArr[c] = f9;
        fArr[c2] = 0.0f;
        fArr[c3] = f10;
        transformer.pointValuesToPixel(fArr);
        renderFillDrawable(iLineDataSet, transformer, fArr[c]);
        GradientColor gradientColor = this.normalGradientColor;
        if (gradientColor != null) {
            float fContentLeft = this.mViewPortHandler.contentLeft();
            float fContentTop = this.mViewPortHandler.contentTop();
            float fContentRight = this.mViewPortHandler.contentRight();
            float f11 = fArr[c];
            float[] fArr2 = new float[4];
            fArr2[r20] = fContentLeft;
            fArr2[c] = fContentTop;
            fArr2[c2] = fContentRight;
            fArr2[c3] = f11;
            drawCanvas(transformer, gradientColor, fArr2);
        }
        GradientColor gradientColor2 = this.warnGradientColor;
        if (gradientColor2 != null) {
            float fContentLeft2 = this.mViewPortHandler.contentLeft();
            float f12 = fArr[c];
            float fContentRight2 = this.mViewPortHandler.contentRight();
            float f13 = fArr[c3];
            float[] fArr3 = new float[4];
            fArr3[r20] = fContentLeft2;
            fArr3[c] = f12;
            fArr3[c2] = fContentRight2;
            fArr3[c3] = f13;
            drawCanvas(transformer, gradientColor2, fArr3);
        }
        GradientColor gradientColor3 = this.urgentGradientColor;
        if (gradientColor3 != null && this.yAxisMin < this.urgentNumber) {
            float fContentLeft3 = this.mViewPortHandler.contentLeft();
            float f14 = fArr[c3];
            float fContentRight3 = this.mViewPortHandler.contentRight();
            float fContentBottom = this.mViewPortHandler.contentBottom();
            float[] fArr4 = new float[4];
            fArr4[r20] = fContentLeft3;
            fArr4[c] = f14;
            fArr4[c2] = fContentRight3;
            fArr4[c3] = fContentBottom;
            drawCanvas(transformer, gradientColor3, fArr4);
        }
        this.mRenderPaint.setPathEffect(null);
    }

    public void renderFillPath(ILineDataSet iLineDataSet, Transformer transformer, Path path, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, float f3, float f4) {
        if (iLineDataSet.isDrawFilledEnabled()) {
            this.cubicFillPath.reset();
            this.cubicFillPath.addPath(path);
            setYFlag(FilledLineChartRenderer.YFlag.NONE);
            customFillBoundsEnabled(z, z2, z3, z4);
            setBounds(f, f2, f3, f4);
            drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer, this.mXBounds);
        }
    }

    public void setBarWidth(float f) {
        this.barWidth = Utils.convertDpToPixel(f);
    }

    public void setDisconnect(boolean z) {
        this.disconnect = z;
    }

    public void setDottedPathEffect(PathEffect pathEffect) {
        this.dottedPathEffect = pathEffect;
    }

    public void setDownColor(Color color) {
        this.downColor = color;
    }

    public void setDownDrawable(Drawable drawable) {
        this.downDrawable = drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFillDrawableForDataSet(ILineDataSet iLineDataSet, Drawable drawable) {
        if (drawable == null || !(iLineDataSet instanceof LineRadarDataSet)) {
            return;
        }
        ((LineRadarDataSet) iLineDataSet).setFillDrawable(drawable);
    }

    public void setGradientColorForPaint(Paint paint, GradientColor gradientColor, float[] fArr) {
        if (fArr == null || fArr.length != 4 || gradientColor == null) {
            return;
        }
        paint.setShader(new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
    }

    public void setNormalGradientColor(GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }

    public void setOnHighestVisibleIndexChangeListener(OnHighestVisibleIndexChangeListener onHighestVisibleIndexChangeListener) {
        this.onHighestVisibleIndexChangeListener = onHighestVisibleIndexChangeListener;
    }

    public void setOnLowestVisibleIndexChangeListener(OnLowestVisibleIndexChangeListener onLowestVisibleIndexChangeListener) {
        this.onLowestVisibleIndexChangeListener = onLowestVisibleIndexChangeListener;
    }

    public void setUpColor(Color color) {
        this.upColor = color;
    }

    public void setUpDrawable(Drawable drawable) {
        this.upDrawable = drawable;
    }

    public void setUrgentGradientColor(GradientColor gradientColor) {
        this.urgentGradientColor = gradientColor;
    }

    public void setUrgentNumber(float f) {
        this.urgentNumber = f;
    }

    public void setWarnGradientColor(GradientColor gradientColor) {
        this.warnGradientColor = gradientColor;
    }

    public void setWarnNumber(float f) {
        this.warnNumber = f;
    }
}
