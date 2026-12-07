package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u001bJ!\u0010%\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u0019R\u0016\u0010)\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010(R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010(R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010.R\u0014\u00101\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/cy8;", "Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer;", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Landroid/graphics/Canvas;", "canvas", "", "maskColor", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "drawMask", "(Landroid/graphics/Canvas;IFFFF)V", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "drawHorizontalBezier", "(Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;)V", "c", "(I)V", OvulationTestRecord.Result.HIGH, "d", "(F)V", "low", "e", "color", "b", "", "rangeArea", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I[F)V", "initRenderPaintStyle", UserInfo.SEX_FEMALE, "maskHigh", "maskLow", "I", "inMaskColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "maskPaint", "f", "mPaint", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class cy8 extends HealthLineChartRenderer {

    /* renamed from: a, reason: from kotlin metadata */
    public float maskHigh;

    /* renamed from: b, reason: from kotlin metadata */
    public float maskLow;

    /* renamed from: c, reason: from kotlin metadata */
    public int maskColor;

    /* renamed from: d, reason: from kotlin metadata */
    public int inMaskColor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Paint maskPaint;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Paint mPaint;

    public cy8(@Nullable LineDataProvider lineDataProvider, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.maskPaint = new Paint(1);
        this.mPaint = new Paint();
    }

    private final void drawMask(Canvas canvas, int maskColor, float left, float top, float right, float bottom) {
        this.maskPaint.setColor(maskColor);
        canvas.drawRect(left, top, right, bottom, this.maskPaint);
    }

    public final void a(int color, float[] rangeArea) {
        if (rangeArea == null || rangeArea.length != 4) {
            return;
        }
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3]);
        this.mPaint.setColor(color);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mPaint);
        this.mBitmapCanvas.restore();
    }

    public final void b(int color) {
        this.inMaskColor = color;
    }

    public final void c(int maskColor) {
        this.maskColor = maskColor;
    }

    public final void d(float high) {
        this.maskHigh = high;
    }

    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(@Nullable ILineDataSet dataSet) {
        float f;
        char c;
        LineDataProvider lineDataProvider = this.mChart;
        Intrinsics.checkNotNull(dataSet);
        Transformer transformer = lineDataProvider.getTransformer(dataSet.getAxisDependency());
        this.phaseY = this.mAnimator.getPhaseY();
        this.yAxisMin = this.mChart.getAxis(dataSet.getAxisDependency()).mAxisMinimum;
        initRenderPaintStyle(dataSet);
        this.mXBounds.set(this.mChart, dataSet);
        initBound(dataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            Entry entryForIndex = dataSet.getEntryForIndex(xBounds.min);
            float animatedBottom = AnimatorUtil.INSTANCE.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex.getY());
            this.cubicPath.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            this.cubicPathForFill.moveTo(isBoundary(entryForIndex.getX(), true), isBoundary(animatedBottom, false));
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i = xBounds2.min;
            int i2 = i + 1;
            int i3 = xBounds2.range + i;
            if (i2 <= i3) {
                Entry entry = entryForIndex;
                int i4 = i2;
                while (true) {
                    Entry entryForIndex2 = dataSet.getEntryForIndex(i4);
                    AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
                    f = 0.0f;
                    float animatedBottom2 = companion.getAnimatedBottom(this.phaseY, this.yAxisMin, entryForIndex2.getY());
                    c = 2;
                    float animatedBottom3 = companion.getAnimatedBottom(this.phaseY, this.yAxisMin, entry.getY());
                    float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / 2.0f);
                    if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                        disconnectLine(this.mBitmapCanvas, transformer, entry, entryForIndex2, this.yAxisMin);
                    } else {
                        this.cubicPath.cubicTo(isBoundary(x, true), isBoundary(animatedBottom3, false), isBoundary(x, true), isBoundary(animatedBottom2, false), isBoundary(entryForIndex2.getX(), true), isBoundary(animatedBottom2, false));
                    }
                    if (i4 == i3) {
                        break;
                    }
                    i4++;
                    entry = entryForIndex2;
                }
            } else {
                f = 0.0f;
                c = 2;
            }
            float f2 = this.maskHigh;
            float f3 = this.maskLow;
            float[] fArr = new float[4];
            fArr[0] = f;
            fArr[1] = f2;
            fArr[c] = f;
            fArr[3] = f3;
            transformer.pointValuesToPixel(fArr);
            transformer.pathValueToPixel(this.cubicPath);
            if (this.maskColor != 0) {
                Canvas mBitmapCanvas = this.mBitmapCanvas;
                Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
                drawMask(mBitmapCanvas, this.maskColor, this.mViewPortHandler.contentLeft(), fArr[1], this.mViewPortHandler.contentRight(), fArr[3]);
            }
            int color = dataSet.getColor();
            float fContentLeft = this.mViewPortHandler.contentLeft();
            float fContentTop = this.mViewPortHandler.contentTop();
            float fContentRight = this.mViewPortHandler.contentRight();
            float f4 = fArr[1];
            float[] fArr2 = new float[4];
            fArr2[0] = fContentLeft;
            fArr2[1] = fContentTop;
            fArr2[c] = fContentRight;
            fArr2[3] = f4;
            a(color, fArr2);
            int i5 = this.inMaskColor;
            if (i5 != 0) {
                float fContentLeft2 = this.mViewPortHandler.contentLeft();
                float f5 = fArr[1];
                float fContentRight2 = this.mViewPortHandler.contentRight();
                float f6 = fArr[3];
                float[] fArr3 = new float[4];
                fArr3[0] = fContentLeft2;
                fArr3[1] = f5;
                fArr3[c] = fContentRight2;
                fArr3[3] = f6;
                a(i5, fArr3);
            }
            int color2 = dataSet.getColor();
            float fContentLeft3 = this.mViewPortHandler.contentLeft();
            float f7 = fArr[3];
            float fContentRight3 = this.mViewPortHandler.contentRight();
            float fContentBottom = this.mViewPortHandler.contentBottom();
            float[] fArr4 = new float[4];
            fArr4[0] = fContentLeft3;
            fArr4[1] = f7;
            fArr4[c] = fContentRight3;
            fArr4[3] = fContentBottom;
            a(color2, fArr4);
            this.mPaint.setPathEffect(null);
        }
    }

    public final void e(float low) {
        this.maskLow = low;
    }

    public final void initRenderPaintStyle(ILineDataSet dataSet) {
        this.mPaint.setStrokeWidth(dataSet.getLineWidth());
        this.mPaint.setColor(dataSet.getColor());
        this.mPaint.setStyle(Paint.Style.STROKE);
    }
}
