package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0014J\u0010\u0010?\u001a\u00020:2\u0006\u0010=\u001a\u00020>H\u0014J\u0018\u0010@\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010A\u001a\u00020/H\u0002J\u0018\u0010B\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010A\u001a\u00020/H\u0002J \u0010C\u001a\u00020:2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0002J8\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020<2\u0006\u0010.\u001a\u00020/2\u0006\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0002J8\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0002J0\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020Q2\u0006\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0002J8\u0010S\u001a\u00020:2\u0006\u0010T\u001a\u0002052\u0006\u0010U\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0002J.\u0010V\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010T\u001a\u0002052\u0006\u0010P\u001a\u00020Q2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\f0XH\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001c\u0010%\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001c\u0010(\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R\u001a\u0010+\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/GluLineChartRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "disconnectPoints", "", "", "halHeight", "heightNumber", "getHeightNumber", "()F", "setHeightNumber", "(F)V", "lowNumber", "getLowNumber", "setLowNumber", "sectionDraw", "", "getSectionDraw", "()Z", "setSectionDraw", "(Z)V", "completeGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "getCompleteGradientColor", "()Lcom/github/mikephil/charting/model/GradientColor;", "setCompleteGradientColor", "(Lcom/github/mikephil/charting/model/GradientColor;)V", "heightGradientColor", "getHeightGradientColor", "setHeightGradientColor", "normalGradientColor", "getNormalGradientColor", "setNormalGradientColor", "lowGradientColor", "getLowGradientColor", "setLowGradientColor", "lineMode", "getLineMode", "setLineMode", "maskColor", "", "getMaskColor", "()I", "setMaskColor", "(I)V", "maskPaint", "Landroid/graphics/Paint;", "pair", "", "pair2", "drawDataSet", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "drawHorizontalBezier", "judgeSinglePoint", "j", "checkEntryIsNull", "buildCubicPath", "path", "Landroid/graphics/Path;", "prev", "Lcom/github/mikephil/charting/data/Entry;", "cur", "drawMask", "canvas", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawCanvas", "trans", "Lcom/github/mikephil/charting/utils/Transformer;", "lineGradientColor", "setGradientColorForPaint", "paint", "gradientColor", "drawDisconnectPoints", "points", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GluLineChartRenderer extends HealthLineChartRenderer {

    @Nullable
    private GradientColor completeGradientColor;

    @NotNull
    private final List<Float> disconnectPoints;
    private float halHeight;

    @Nullable
    private GradientColor heightGradientColor;
    private float heightNumber;
    private boolean lineMode;

    @Nullable
    private GradientColor lowGradientColor;
    private float lowNumber;
    private int maskColor;

    @NotNull
    private final Paint maskPaint;

    @Nullable
    private GradientColor normalGradientColor;

    @NotNull
    private final float[] pair;

    @NotNull
    private final float[] pair2;
    private boolean sectionDraw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GluLineChartRenderer(@NotNull LineDataProvider chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.disconnectPoints = new ArrayList();
        this.heightNumber = 7.8f;
        this.lowNumber = 3.9f;
        this.sectionDraw = true;
        Paint paint = new Paint(1);
        this.maskPaint = paint;
        this.pair = new float[4];
        this.pair2 = new float[4];
        this.xCutInterval = 600.0f;
        paint.setStyle(Paint.Style.FILL);
    }

    private final void buildCubicPath(Path path, Entry prev, Entry cur) {
        float x = prev.getX() + ((cur.getX() - prev.getX()) / 2.0f);
        float f = this.halHeight;
        float y = f - ((f - prev.getY()) * this.phaseY);
        float f2 = this.halHeight;
        float y2 = f2 - ((f2 - cur.getY()) * this.phaseY);
        path.cubicTo(x, y, x, y2, cur.getX(), y2);
    }

    private final boolean checkEntryIsNull(ILineDataSet dataSet, int j) {
        return j > dataSet.getEntryCount() - 1 || j < 0;
    }

    private final void drawCanvas(Transformer trans, GradientColor lineGradientColor, float left, float top, float right, float bottom) {
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(left, top, right, bottom);
        Paint mRenderPaint = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        setGradientColorForPaint(mRenderPaint, lineGradientColor, left, top, right, bottom);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        Canvas mBitmapCanvas = this.mBitmapCanvas;
        Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
        Paint mRenderPaint2 = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint2, "mRenderPaint");
        drawDisconnectPoints(mBitmapCanvas, mRenderPaint2, trans, this.disconnectPoints);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.restore();
    }

    private final void drawDisconnectPoints(Canvas c, Paint paint, Transformer trans, List<Float> points) {
        if (points.isEmpty() || points.size() % 2 != 0) {
            return;
        }
        for (int i = 0; i < points.size(); i += 2) {
            float[] fArr = {points.get(i).floatValue(), points.get(i + 1).floatValue()};
            trans.pointValuesToPixel(fArr);
            c.drawCircle(fArr[0], fArr[1], 5.0f, paint);
        }
    }

    private final void drawMask(Canvas canvas, int maskColor, float left, float top, float right, float bottom) {
        this.maskPaint.setColor(maskColor);
        canvas.drawRect(left, top, right, bottom, this.maskPaint);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.github.mikephil.charting.data.Entry] */
    private final boolean judgeSinglePoint(ILineDataSet dataSet, int j) {
        ?? entryForIndex = dataSet.getEntryForIndex(j);
        int i = j - 1;
        boolean zJudgeXCutInterval = !checkEntryIsNull(dataSet, i) ? judgeXCutInterval(dataSet.getEntryForIndex(i).getX(), entryForIndex.getX()) : true;
        int i2 = j + 1;
        if (checkEntryIsNull(dataSet, i2)) {
            return zJudgeXCutInterval;
        }
        return zJudgeXCutInterval && judgeXCutInterval(entryForIndex.getX(), dataSet.getEntryForIndex(i2).getX());
    }

    private final void setGradientColorForPaint(Paint paint, GradientColor gradientColor, float left, float top, float right, float bottom) {
        paint.setShader(new LinearGradient(left, top, right, bottom, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(@NotNull Canvas c, @NotNull ILineDataSet dataSet) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        if (this.lineMode && dataSet.getEntryCount() >= 1) {
            this.mRenderPaint.setStrokeWidth(dataSet.getLineWidth());
            this.mRenderPaint.setPathEffect(dataSet.getDashPathEffect());
            drawHorizontalBezier(dataSet);
            this.mRenderPaint.setPathEffect(null);
        }
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(@NotNull ILineDataSet dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        this.phaseY = this.mAnimator.getPhaseY();
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.yAxisMin = this.mChart.getAxis(dataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, dataSet);
        initBound(dataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        this.disconnectPoints.clear();
        this.halHeight = (dataSet.getYMax() + dataSet.getYMin()) / 2.0f;
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = dataSet.getEntryForIndex(xBounds.min);
            if (judgeSinglePoint(dataSet, this.mXBounds.min)) {
                this.disconnectPoints.add(Float.valueOf(entryForIndex.getX()));
                List<Float> list = this.disconnectPoints;
                float f = this.halHeight;
                list.add(Float.valueOf(f - ((f - entryForIndex.getY()) * this.phaseY)));
            }
            float f2 = this.halHeight;
            this.cubicPath.moveTo(entryForIndex.getX(), f2 - ((f2 - entryForIndex.getY()) * this.phaseY));
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i = xBounds2.min;
            int i2 = i + 1;
            int i3 = xBounds2.range + i;
            if (i2 <= i3) {
                Entry entry = entryForIndex;
                int i4 = i2;
                while (true) {
                    Entry entryForIndex2 = dataSet.getEntryForIndex(i4);
                    if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                        Transformer transformer2 = transformer;
                        disconnectLine(this.mBitmapCanvas, transformer2, entry, entryForIndex2, this.yAxisMin);
                        transformer = transformer2;
                        BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                        if (i4 <= xBounds3.min + xBounds3.range && judgeSinglePoint(dataSet, i4)) {
                            this.disconnectPoints.add(Float.valueOf(entryForIndex2.getX()));
                            List<Float> list2 = this.disconnectPoints;
                            float f3 = this.halHeight;
                            list2.add(Float.valueOf(f3 - ((f3 - entryForIndex2.getY()) * this.phaseY)));
                        }
                    } else {
                        Path cubicPath = this.cubicPath;
                        Intrinsics.checkNotNullExpressionValue(cubicPath, "cubicPath");
                        Intrinsics.checkNotNull(entry);
                        Intrinsics.checkNotNull(entryForIndex2);
                        buildCubicPath(cubicPath, entry, entryForIndex2);
                    }
                    if (i4 == i3) {
                        break;
                    }
                    i4++;
                    entry = entryForIndex2;
                }
            }
        } else if (dataSet.getEntryCount() > 0) {
            float lowestVisibleX = this.mChart.getLowestVisibleX();
            float highestVisibleX = this.mChart.getHighestVisibleX();
            ?? entryForXValue = dataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
            ?? entryForXValue2 = dataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
            if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                this.disconnectPoints.add(Float.valueOf(entryForXValue.getX()));
                List<Float> list3 = this.disconnectPoints;
                float f4 = this.halHeight;
                list3.add(Float.valueOf(f4 - ((f4 - entryForXValue.getY()) * this.phaseY)));
            }
        }
        this.mRenderPaint.setColor(dataSet.getColor());
        this.mRenderPaint.setAlpha((int) (255 * RangesKt.coerceAtMost(1.0f, this.phaseY * 1.5015016f)));
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        transformer.pathValueToPixel(this.cubicPath);
        if (this.sectionDraw) {
            float[] fArr = this.pair;
            fArr[0] = 0.0f;
            fArr[1] = this.heightNumber;
            fArr[2] = 0.0f;
            fArr[3] = this.lowNumber;
            transformer.pointValuesToPixel(fArr);
            this.pair[2] = this.mViewPortHandler.contentRight();
            if (this.heightGradientColor != null) {
                Intrinsics.checkNotNull(transformer);
                GradientColor gradientColor = this.heightGradientColor;
                Intrinsics.checkNotNull(gradientColor);
                drawCanvas(transformer, gradientColor, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.pair[1]);
            }
            if (this.normalGradientColor != null) {
                Intrinsics.checkNotNull(transformer);
                GradientColor gradientColor2 = this.normalGradientColor;
                Intrinsics.checkNotNull(gradientColor2);
                drawCanvas(transformer, gradientColor2, this.mViewPortHandler.contentLeft(), this.pair[1], this.mViewPortHandler.contentRight(), this.pair[3]);
            }
            if (this.lowGradientColor != null) {
                Intrinsics.checkNotNull(transformer);
                GradientColor gradientColor3 = this.lowGradientColor;
                Intrinsics.checkNotNull(gradientColor3);
                drawCanvas(transformer, gradientColor3, this.mViewPortHandler.contentLeft(), this.pair[3], this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom());
            }
        } else if (this.completeGradientColor != null) {
            Intrinsics.checkNotNull(transformer);
            GradientColor gradientColor4 = this.completeGradientColor;
            Intrinsics.checkNotNull(gradientColor4);
            drawCanvas(transformer, gradientColor4, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom());
        } else {
            Intrinsics.checkNotNull(transformer);
            drawCanvas(transformer, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom());
        }
        if (this.maskColor != 0) {
            float[] fArr2 = this.pair2;
            fArr2[0] = 0.0f;
            fArr2[1] = this.heightNumber;
            fArr2[2] = 0.0f;
            fArr2[3] = this.lowNumber;
            transformer.pointValuesToPixel(fArr2);
            Canvas mBitmapCanvas = this.mBitmapCanvas;
            Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
            drawMask(mBitmapCanvas, this.maskColor, this.mViewPortHandler.contentLeft(), this.pair2[1], this.mViewPortHandler.contentRight(), this.pair2[3]);
        }
        this.mRenderPaint.setPathEffect(null);
    }

    @Nullable
    public final GradientColor getCompleteGradientColor() {
        return this.completeGradientColor;
    }

    @Nullable
    public final GradientColor getHeightGradientColor() {
        return this.heightGradientColor;
    }

    public final float getHeightNumber() {
        return this.heightNumber;
    }

    public final boolean getLineMode() {
        return this.lineMode;
    }

    @Nullable
    public final GradientColor getLowGradientColor() {
        return this.lowGradientColor;
    }

    public final float getLowNumber() {
        return this.lowNumber;
    }

    public final int getMaskColor() {
        return this.maskColor;
    }

    @Nullable
    public final GradientColor getNormalGradientColor() {
        return this.normalGradientColor;
    }

    public final boolean getSectionDraw() {
        return this.sectionDraw;
    }

    public final void setCompleteGradientColor(@Nullable GradientColor gradientColor) {
        this.completeGradientColor = gradientColor;
    }

    public final void setHeightGradientColor(@Nullable GradientColor gradientColor) {
        this.heightGradientColor = gradientColor;
    }

    public final void setHeightNumber(float f) {
        this.heightNumber = f;
    }

    public final void setLineMode(boolean z) {
        this.lineMode = z;
    }

    public final void setLowGradientColor(@Nullable GradientColor gradientColor) {
        this.lowGradientColor = gradientColor;
    }

    public final void setLowNumber(float f) {
        this.lowNumber = f;
    }

    public final void setMaskColor(int i) {
        this.maskColor = i;
    }

    public final void setNormalGradientColor(@Nullable GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }

    public final void setSectionDraw(boolean z) {
        this.sectionDraw = z;
    }

    private final void drawCanvas(Transformer trans, float left, float top, float right, float bottom) {
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(left, top, right, bottom);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        Canvas mBitmapCanvas = this.mBitmapCanvas;
        Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
        Paint mRenderPaint = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        drawDisconnectPoints(mBitmapCanvas, mRenderPaint, trans, this.disconnectPoints);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.restore();
    }
}
