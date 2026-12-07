package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u0000 k2\u00020\u0001:\u0001-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010#\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b)\u0010*J-\u0010-\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0+H\u0003¢\u0006\u0004\b-\u0010.R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u001e028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00106R\u0016\u00109\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00104R$\u0010D\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010H\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010?\u001a\u0004\bF\u0010A\"\u0004\bG\u0010CR$\u0010L\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010A\"\u0004\bK\u0010CR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010Y\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\b\u0014\u0010XR\u0014\u0010\\\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R\"\u0010a\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010N\u001a\u0004\b`\u0010P\"\u0004\b3\u0010RR\"\u0010h\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010[¨\u0006l"}, d2 = {"Lcom/oplus/aiunit/vision/ryp;", "Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer;", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Landroid/graphics/Paint;", "paint", "Lcom/github/mikephil/charting/model/GradientColor;", "gradientColor", "", "fillArea", "", "setGradientColorForPaint", "(Landroid/graphics/Paint;Lcom/github/mikephil/charting/model/GradientColor;[F)V", "Landroid/graphics/Canvas;", "c", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "drawDataSet", "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;)V", "drawHorizontalBezier", "(Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;)V", "canvas", "", "maskColor", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawMask", "(Landroid/graphics/Canvas;IFFFF)V", "Lcom/github/mikephil/charting/utils/Transformer;", "trans", "lineGradientColor", "rangeArea", "drawCanvas", "(Lcom/github/mikephil/charting/utils/Transformer;Lcom/github/mikephil/charting/model/GradientColor;[F)V", "", "points", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/utils/Transformer;Ljava/util/List;)V", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "dottedPath", "", "b", "Ljava/util/List;", "disconnectPoints", UserInfo.SEX_FEMALE, "baseLine", "d", "baseLineHigh", "e", "baseLineLow", "f", "pointList", "g", "Lcom/github/mikephil/charting/model/GradientColor;", "getHeightGradientColor", "()Lcom/github/mikephil/charting/model/GradientColor;", "setHeightGradientColor", "(Lcom/github/mikephil/charting/model/GradientColor;)V", "heightGradientColor", CmcdData.STREAMING_FORMAT_HLS, "getNormalGradientColor", "setNormalGradientColor", "normalGradientColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getLowGradientColor", "setLowGradientColor", "lowGradientColor", "j", "I", "getMaskColor", "()I", "setMaskColor", "(I)V", "", "k", "Z", "getIfDrawMask", "()Z", "(Z)V", "ifDrawMask", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Paint;", "maskPaint", CmcdData.OBJECT_TYPE_MANIFEST, "circlePaint", "n", "getChatType", "chatType", "o", "[F", "getPointF", "()[F", "setPointF", "([F)V", "pointF", TtmlNode.TAG_P, "baseLinePaint", "q", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ryp extends HealthLineChartRenderer {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Path dottedPath;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Float> disconnectPoints;

    /* renamed from: c, reason: from kotlin metadata */
    public float baseLine;

    /* renamed from: d, reason: from kotlin metadata */
    public float baseLineHigh;

    /* renamed from: e, reason: from kotlin metadata */
    public float baseLineLow;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<Float> pointList;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public GradientColor heightGradientColor;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public GradientColor normalGradientColor;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public GradientColor lowGradientColor;

    /* renamed from: j, reason: from kotlin metadata */
    public int maskColor;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean ifDrawMask;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Paint maskPaint;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Paint circlePaint;

    /* renamed from: n, reason: from kotlin metadata */
    public int chatType;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public float[] pointF;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Paint baseLinePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ryp(@NotNull LineDataProvider chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.dottedPath = new Path();
        this.disconnectPoints = new ArrayList();
        this.baseLineHigh = 1.0f;
        this.baseLineLow = -1.0f;
        this.pointList = new ArrayList();
        this.ifDrawMask = true;
        this.maskPaint = new Paint(1);
        this.circlePaint = new Paint();
        this.pointF = new float[2];
        Paint paint = new Paint();
        paint.setColor(10969087);
        paint.setStrokeWidth(4.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAlpha(218);
        paint.setPathEffect(new DashPathEffect(new float[]{oth.a(w0h.d(), 3.0f), oth.a(w0h.d(), 3.0f)}, 0.0f));
        this.baseLinePaint = paint;
    }

    private final void setGradientColorForPaint(Paint paint, GradientColor gradientColor, float[] fillArea) {
        if (fillArea == null || fillArea.length != 4) {
            return;
        }
        paint.setShader(new LinearGradient(fillArea[0], fillArea[1], fillArea[2], fillArea[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
    }

    @SuppressLint({"ResourceAsColor"})
    public final void a(Canvas c, Transformer trans, List<Float> points) {
        if (points.isEmpty() || points.size() % 2 != 0) {
            return;
        }
        for (int i = 0; i < points.size(); i += 2) {
            this.pointF[0] = points.get(i).floatValue();
            this.pointF[1] = points.get(i + 1).floatValue();
            float f = this.pointF[1];
            if (f < -1.0f) {
                Paint paint = this.circlePaint;
                GradientColor gradientColor = this.lowGradientColor;
                Intrinsics.checkNotNull(gradientColor);
                paint.setColor(gradientColor.getStartColor());
            } else if (f > 1.0f) {
                Paint paint2 = this.circlePaint;
                GradientColor gradientColor2 = this.heightGradientColor;
                Intrinsics.checkNotNull(gradientColor2);
                paint2.setColor(gradientColor2.getStartColor());
            } else {
                Paint paint3 = this.circlePaint;
                GradientColor gradientColor3 = this.normalGradientColor;
                Intrinsics.checkNotNull(gradientColor3);
                paint3.setColor(gradientColor3.getStartColor());
            }
            trans.pointValuesToPixel(this.pointF);
            this.circlePaint.setStyle(Paint.Style.FILL);
            float[] fArr = this.pointF;
            c.drawCircle(fArr[0], fArr[1], 8.0f, this.circlePaint);
            this.circlePaint.setStyle(Paint.Style.STROKE);
            this.circlePaint.setStrokeWidth(3.0f);
            this.circlePaint.setColor(-1);
            float[] fArr2 = this.pointF;
            c.drawCircle(fArr2[0], fArr2[1], 10.0f, this.circlePaint);
        }
    }

    public final void b(int i) {
        this.chatType = i;
    }

    public final void c(boolean z) {
        this.ifDrawMask = z;
    }

    public final void drawCanvas(Transformer trans, GradientColor lineGradientColor, float[] rangeArea) {
        if (rangeArea == null || rangeArea.length != 4) {
            return;
        }
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3]);
        Paint mRenderPaint = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        setGradientColorForPaint(mRenderPaint, lineGradientColor, rangeArea);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        Canvas mBitmapCanvas = this.mBitmapCanvas;
        Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
        a(mBitmapCanvas, trans, this.disconnectPoints);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.restore();
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(@Nullable Canvas c, @Nullable ILineDataSet dataSet) {
        super.drawDataSet(c, dataSet);
        if (dataSet == null || dataSet.getEntryCount() < 1) {
            return;
        }
        this.mRenderPaint.setStrokeWidth(2.0f);
        this.mRenderPaint.setPathEffect(dataSet.getDashPathEffect());
        drawHorizontalBezier(dataSet);
        this.mRenderPaint.setPathEffect(null);
    }

    /* JADX WARN: Type inference failed for: r13v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v34, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(@NotNull ILineDataSet dataSet) {
        char c;
        char c2;
        boolean z;
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        float phaseY = this.mAnimator.getPhaseY();
        this.phaseY = phaseY;
        if (phaseY > 1.0f) {
            this.phaseY = 1.0f;
        }
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.yAxisMin = this.mChart.getAxis(dataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, dataSet);
        initBound(dataSet, this.mXBounds);
        this.cubicPath.reset();
        this.dottedPath.reset();
        this.baseLine = (dataSet.getYMax() + dataSet.getYMin()) / 2.0f;
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            ?? entryForIndex = dataSet.getEntryForIndex(xBounds.min);
            this.pointList.clear();
            if (entryForIndex.getY() == -10000.0f) {
                z = true;
            } else {
                float y = entryForIndex.getY() * this.phaseY;
                this.pointList.add(Float.valueOf(entryForIndex.getX()));
                this.pointList.add(Float.valueOf(y));
                this.cubicPath.moveTo(entryForIndex.getX(), y);
                z = false;
            }
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i = xBounds2.min;
            int i2 = i + 1;
            int i3 = xBounds2.range + i;
            if (i2 <= i3) {
                while (true) {
                    ?? entryForIndex2 = dataSet.getEntryForIndex(i2);
                    float y2 = entryForIndex2.getY();
                    if (y2 == -10000.0f) {
                        z = true;
                        c = 3;
                        c2 = 0;
                    } else {
                        if (z) {
                            c = 3;
                            this.cubicPath.moveTo(entryForIndex2.getX(), y2);
                            z = false;
                            c2 = 0;
                        } else {
                            c = 3;
                            c2 = 0;
                            this.cubicPath.lineTo(entryForIndex2.getX(), y2);
                        }
                        this.pointList.add(Float.valueOf(entryForIndex2.getX()));
                        this.pointList.add(Float.valueOf(y2));
                    }
                    if (i2 == i3) {
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                c = 3;
                c2 = 0;
            }
        } else {
            c = 3;
            c2 = 0;
            if (dataSet.getEntryCount() > 0) {
                float lowestVisibleX = this.mChart.getLowestVisibleX();
                float highestVisibleX = this.mChart.getHighestVisibleX();
                ?? entryForXValue = dataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
                ?? entryForXValue2 = dataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
                if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                    this.disconnectPoints.add(Float.valueOf(entryForXValue.getX()));
                    List<Float> list = this.disconnectPoints;
                    float f = this.baseLine;
                    list.add(Float.valueOf(f - ((f - entryForXValue.getY()) * this.phaseY)));
                }
            }
        }
        this.mRenderPaint.setColor(dataSet.getColor());
        this.mRenderPaint.setAlpha((int) (255 * RangesKt.coerceAtMost(1.0f, this.phaseY * 1.5015016f)));
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        transformer.pathValueToPixel(this.cubicPath);
        transformer.pathValueToPixel(this.dottedPath);
        float f2 = this.baseLineHigh;
        float f3 = this.baseLineLow;
        float[] fArr = new float[4];
        fArr[c2] = 0.0f;
        fArr[1] = f2;
        fArr[2] = 0.0f;
        fArr[c] = f3;
        transformer.pointValuesToPixel(fArr);
        if (this.heightGradientColor != null) {
            Intrinsics.checkNotNull(transformer);
            GradientColor gradientColor = this.heightGradientColor;
            Intrinsics.checkNotNull(gradientColor);
            float fContentLeft = this.mViewPortHandler.contentLeft();
            float fContentTop = this.mViewPortHandler.contentTop();
            float fContentRight = this.mViewPortHandler.contentRight();
            float f4 = fArr[1];
            float[] fArr2 = new float[4];
            fArr2[c2] = fContentLeft;
            fArr2[1] = fContentTop;
            fArr2[2] = fContentRight;
            fArr2[c] = f4;
            drawCanvas(transformer, gradientColor, fArr2);
        }
        if (this.normalGradientColor != null) {
            Intrinsics.checkNotNull(transformer);
            GradientColor gradientColor2 = this.normalGradientColor;
            Intrinsics.checkNotNull(gradientColor2);
            float fContentLeft2 = this.mViewPortHandler.contentLeft();
            float f5 = fArr[1];
            float fContentRight2 = this.mViewPortHandler.contentRight();
            float f6 = fArr[c];
            float[] fArr3 = new float[4];
            fArr3[c2] = fContentLeft2;
            fArr3[1] = f5;
            fArr3[2] = fContentRight2;
            fArr3[c] = f6;
            drawCanvas(transformer, gradientColor2, fArr3);
        }
        if (this.lowGradientColor != null) {
            Intrinsics.checkNotNull(transformer);
            GradientColor gradientColor3 = this.lowGradientColor;
            Intrinsics.checkNotNull(gradientColor3);
            float fContentLeft3 = this.mViewPortHandler.contentLeft();
            float f7 = fArr[c];
            float fContentRight3 = this.mViewPortHandler.contentRight();
            float fContentBottom = this.mViewPortHandler.contentBottom();
            float[] fArr4 = new float[4];
            fArr4[c2] = fContentLeft3;
            fArr4[1] = f7;
            fArr4[2] = fContentRight3;
            fArr4[c] = fContentBottom;
            drawCanvas(transformer, gradientColor3, fArr4);
        }
        if (this.maskColor != 0 && this.ifDrawMask) {
            float f8 = fArr[1];
            float f9 = fArr[c];
            float f10 = (f8 + f9) / 2;
            float f11 = this.phaseY;
            Canvas mBitmapCanvas = this.mBitmapCanvas;
            Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
            drawMask(mBitmapCanvas, this.maskColor, this.mViewPortHandler.contentLeft(), f10 - ((f10 - f8) * f11), this.mViewPortHandler.contentRight(), f10 - ((f10 - f9) * f11));
            this.mBitmapCanvas.drawLine(this.mViewPortHandler.contentLeft(), f10, this.mViewPortHandler.contentRight(), f10, this.baseLinePaint);
        }
        if (this.chatType == 1) {
            Canvas mBitmapCanvas2 = this.mBitmapCanvas;
            Intrinsics.checkNotNullExpressionValue(mBitmapCanvas2, "mBitmapCanvas");
            Intrinsics.checkNotNull(transformer);
            a(mBitmapCanvas2, transformer, this.pointList);
        }
        this.mRenderPaint.setPathEffect(null);
    }

    public final void drawMask(Canvas canvas, int maskColor, float left, float top, float right, float bottom) {
        this.maskPaint.setColor(maskColor);
        canvas.drawRect(left, top, right, bottom, this.maskPaint);
    }

    public final void setHeightGradientColor(@Nullable GradientColor gradientColor) {
        this.heightGradientColor = gradientColor;
    }

    public final void setLowGradientColor(@Nullable GradientColor gradientColor) {
        this.lowGradientColor = gradientColor;
    }

    public final void setMaskColor(int i) {
        this.maskColor = i;
    }

    public final void setNormalGradientColor(@Nullable GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }
}
