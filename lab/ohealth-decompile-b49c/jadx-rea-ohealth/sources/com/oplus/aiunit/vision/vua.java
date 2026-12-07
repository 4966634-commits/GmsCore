package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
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
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.hrv.ui.chart.StressLineChartBaseRenderer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b$\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001iB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010)R\u0014\u00102\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R$\u00109\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010=\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R$\u0010A\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u00106\"\u0004\b@\u00108R$\u0010D\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00104\u001a\u0004\bC\u00106\"\u0004\b+\u00108R(\u0010K\u001a\b\u0012\u0004\u0012\u00020F0E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010)\u001a\u0004\bH\u0010I\"\u0004\b(\u0010JR\"\u0010R\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010X\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\b$\u0010WR\u0014\u0010Z\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u00101R\u0014\u0010\\\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u00101R\"\u0010`\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010M\u001a\u0004\b^\u0010O\"\u0004\b_\u0010QR\"\u0010g\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/oplus/aiunit/vision/vua;", "Lcom/heytap/health/hrv/ui/chart/StressLineChartBaseRenderer;", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Landroid/graphics/Paint;", "paint", "Lcom/github/mikephil/charting/model/GradientColor;", "gradientColor", "", "fillArea", "", "setGradientColorForPaint", "(Landroid/graphics/Paint;Lcom/github/mikephil/charting/model/GradientColor;[F)V", "Landroid/graphics/Canvas;", "c", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "drawLinear", "(Landroid/graphics/Canvas;Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;)V", "", "preX", "curX", "", "judgeXCutInterval", "(FF)Z", "lineGradientColor", "rangeArea", "drawCanvas", "(Lcom/github/mikephil/charting/model/GradientColor;[F)V", "Landroid/graphics/Path;", "j", "Landroid/graphics/Path;", "dottedPath", "", "k", "Ljava/util/List;", "disconnectPoints", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "baseLine", CmcdData.OBJECT_TYPE_MANIFEST, "pointList", "n", "Landroid/graphics/Paint;", "shadowPaint", "o", "Lcom/github/mikephil/charting/model/GradientColor;", "getExcellentGradientColor", "()Lcom/github/mikephil/charting/model/GradientColor;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/github/mikephil/charting/model/GradientColor;)V", "excellentGradientColor", TtmlNode.TAG_P, "getGoodGradientColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "goodGradientColor", "q", "getNormalGradientColor", "setNormalGradientColor", "normalGradientColor", "r", "getRestGradientColor", "restGradientColor", "", "", CmcdData.STREAMING_FORMAT_SS, "getLevelValues", "()Ljava/util/List;", "(Ljava/util/List;)V", "levelValues", "t", "I", "getMaskColor", "()I", "setMaskColor", "(I)V", "maskColor", "u", "Z", "getIfDrawMask", "()Z", "(Z)V", "ifDrawMask", "v", "maskPaint", "w", "circlePaint", "x", "getChatType", "g", "chatType", "y", "[F", "getPointF", "()[F", "setPointF", "([F)V", "pointF", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vua extends StressLineChartBaseRenderer {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Path dottedPath;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<Float> disconnectPoints;

    /* renamed from: l, reason: from kotlin metadata */
    public float baseLine;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public List<Float> pointList;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint shadowPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public GradientColor excellentGradientColor;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public GradientColor goodGradientColor;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public GradientColor normalGradientColor;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public GradientColor restGradientColor;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<Integer> levelValues;

    /* renamed from: t, reason: from kotlin metadata */
    public int maskColor;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean ifDrawMask;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Paint maskPaint;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Paint circlePaint;

    /* renamed from: x, reason: from kotlin metadata */
    public int chatType;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public float[] pointF;
    public static final int A = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vua(@NotNull LineDataProvider chart, @NotNull ChartAnimator animator, @NotNull ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.dottedPath = new Path();
        this.disconnectPoints = new ArrayList();
        this.pointList = new ArrayList();
        Paint paint = new Paint();
        paint.setColor(w0h.d().getColor(com.heytap.health.hrv.R$color.health_hrv_chart_background));
        paint.setStyle(Paint.Style.FILL);
        this.shadowPaint = paint;
        this.levelValues = CollectionsKt.listOf((Object[]) new Integer[]{75, 50, 25});
        this.ifDrawMask = true;
        this.maskPaint = new Paint(1);
        this.circlePaint = new Paint();
        this.pointF = new float[2];
    }

    private final void setGradientColorForPaint(Paint paint, GradientColor gradientColor, float[] fillArea) {
        if (fillArea == null || fillArea.length != 4) {
            return;
        }
        paint.setShader(new LinearGradient(fillArea[0], fillArea[1], fillArea[2], fillArea[3], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
    }

    public final void drawCanvas(GradientColor lineGradientColor, float[] rangeArea) {
        if (rangeArea == null || rangeArea.length != 4) {
            return;
        }
        this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipRect(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3]);
        this.mBitmapCanvas.drawRoundRect(new RectF(rangeArea[0], rangeArea[1], rangeArea[2], rangeArea[3] - 3), 12.0f, 12.0f, this.shadowPaint);
        Paint mRenderPaint = this.mRenderPaint;
        Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
        setGradientColorForPaint(mRenderPaint, lineGradientColor, rangeArea);
        this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mBitmapCanvas.restore();
    }

    /* JADX WARN: Type inference failed for: r10v15, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r10v31, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawLinear(@Nullable Canvas c, @NotNull ILineDataSet dataSet) {
        char c2;
        boolean z;
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        float phaseY = this.mAnimator.getPhaseY();
        this.d = phaseY;
        if (phaseY > 1.0f) {
            this.d = 1.0f;
        }
        Transformer transformer = this.mChart.getTransformer(dataSet.getAxisDependency());
        this.e = this.mChart.getAxis(dataSet.getAxisDependency()).mAxisMinimum;
        this.mXBounds.set(this.mChart, dataSet);
        initBound(dataSet, this.mXBounds);
        this.cubicPath.reset();
        this.dottedPath.reset();
        this.baseLine = (dataSet.getYMax() + dataSet.getYMin()) / 2.0f;
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            ?? entryForIndex = dataSet.getEntryForIndex(xBounds.min);
            this.pointList.clear();
            if (entryForIndex.getY() == 0.0f) {
                z = true;
            } else {
                float y = entryForIndex.getY() * this.d;
                this.pointList.add(Float.valueOf(entryForIndex.getX()));
                this.pointList.add(Float.valueOf(y));
                this.cubicPath.moveTo(entryForIndex.getX(), y);
                z = false;
            }
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i = xBounds2.min;
            int i2 = i + 1;
            int i3 = xBounds2.range + i;
            Entry entry = entryForIndex;
            if (i2 <= i3) {
                while (true) {
                    ?? entryForIndex2 = dataSet.getEntryForIndex(i2);
                    float y2 = entryForIndex2.getY();
                    c2 = 5;
                    if (this.a > 0.0f) {
                        if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                            this.cubicPath.moveTo(entryForIndex2.getX(), y2);
                        } else {
                            this.cubicPath.lineTo(entryForIndex2.getX(), y2);
                        }
                    } else if (y2 == 0.0f) {
                        z = true;
                    } else {
                        if (z) {
                            this.cubicPath.moveTo(entryForIndex2.getX(), y2);
                            z = false;
                        } else {
                            this.cubicPath.lineTo(entryForIndex2.getX(), y2);
                        }
                        this.pointList.add(Float.valueOf(entryForIndex2.getX()));
                        this.pointList.add(Float.valueOf(y2));
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2++;
                    entry = entryForIndex2;
                }
            } else {
                c2 = 5;
            }
        } else {
            c2 = 5;
            if (dataSet.getEntryCount() > 0) {
                float lowestVisibleX = this.mChart.getLowestVisibleX();
                float highestVisibleX = this.mChart.getHighestVisibleX();
                ?? entryForXValue = dataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
                ?? entryForXValue2 = dataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
                if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                    this.disconnectPoints.add(Float.valueOf(entryForXValue.getX()));
                    List<Float> list = this.disconnectPoints;
                    float f = this.baseLine;
                    list.add(Float.valueOf(f - ((f - entryForXValue.getY()) * this.d)));
                }
            }
        }
        this.mRenderPaint.setColor(dataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mRenderPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mRenderPaint.setStrokeJoin(Paint.Join.ROUND);
        transformer.pathValueToPixel(this.cubicPath);
        transformer.pathValueToPixel(this.dottedPath);
        if (this.levelValues.size() != 3) {
            return;
        }
        float fIntValue = this.levelValues.get(0).intValue();
        float fIntValue2 = this.levelValues.get(1).intValue();
        float fIntValue3 = this.levelValues.get(2).intValue();
        float[] fArr = new float[6];
        fArr[0] = 0.0f;
        fArr[1] = fIntValue;
        fArr[2] = 0.0f;
        fArr[3] = fIntValue2;
        fArr[4] = 0.0f;
        fArr[c2] = fIntValue3;
        transformer.pointValuesToPixel(fArr);
        GradientColor gradientColor = this.excellentGradientColor;
        if (gradientColor != null) {
            Intrinsics.checkNotNull(gradientColor);
            drawCanvas(gradientColor, new float[]{this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), fArr[1]});
        }
        GradientColor gradientColor2 = this.goodGradientColor;
        if (gradientColor2 != null) {
            Intrinsics.checkNotNull(gradientColor2);
            drawCanvas(gradientColor2, new float[]{this.mViewPortHandler.contentLeft(), fArr[1], this.mViewPortHandler.contentRight(), fArr[3]});
        }
        GradientColor gradientColor3 = this.normalGradientColor;
        if (gradientColor3 != null) {
            Intrinsics.checkNotNull(gradientColor3);
            drawCanvas(gradientColor3, new float[]{this.mViewPortHandler.contentLeft(), fArr[3], this.mViewPortHandler.contentRight(), fArr[c2]});
        }
        GradientColor gradientColor4 = this.restGradientColor;
        if (gradientColor4 != null) {
            Intrinsics.checkNotNull(gradientColor4);
            drawCanvas(gradientColor4, new float[]{this.mViewPortHandler.contentLeft(), fArr[c2], this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom()});
        }
        this.mRenderPaint.setPathEffect(null);
    }

    public final void g(int i) {
        this.chatType = i;
    }

    public final void h(@Nullable GradientColor gradientColor) {
        this.excellentGradientColor = gradientColor;
    }

    public final void i(@Nullable GradientColor gradientColor) {
        this.goodGradientColor = gradientColor;
    }

    public final void j(boolean z) {
        this.ifDrawMask = z;
    }

    @Override // com.heytap.health.hrv.ui.chart.StressLineChartBaseRenderer
    public boolean judgeXCutInterval(float preX, float curX) {
        return Math.abs((double) (curX - preX)) >= ((double) this.a);
    }

    public final void k(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.levelValues = list;
    }

    public final void l(@Nullable GradientColor gradientColor) {
        this.restGradientColor = gradientColor;
    }

    public final void setMaskColor(int i) {
        this.maskColor = i;
    }

    public final void setNormalGradientColor(@Nullable GradientColor gradientColor) {
        this.normalGradientColor = gradientColor;
    }
}
