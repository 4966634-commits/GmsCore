package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.data.HealthLineDataSet;
import com.heytap.health.core.widget.charts.data.HighlightLineBean;
import com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u0080\u00012\u00020\u0001:\u0004\u0080\u0001\u0081\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0014J\u0010\u0010M\u001a\u00020H2\u0006\u0010K\u001a\u00020LH\u0014J8\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0002J8\u0010V\u001a\u00020H2\u0006\u0010W\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0002J\u0010\u0010Y\u001a\u00020H2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010Z\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u000bH\u0002J\b\u0010\\\u001a\u00020.H\u0002J8\u0010]\u001a\u00020H2\u0006\u0010^\u001a\u00020J2\u0006\u0010_\u001a\u00020P2\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u000bH\u0002J\b\u0010d\u001a\u00020HH\u0002J\u0018\u0010e\u001a\u00020\u00112\u0006\u0010K\u001a\u00020L2\u0006\u0010f\u001a\u00020.H\u0002J\u0018\u0010g\u001a\u00020\u00112\u0006\u0010K\u001a\u00020L2\u0006\u0010f\u001a\u00020.H\u0002J.\u0010h\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010W\u001a\u00020\r2\u0006\u0010O\u001a\u00020P2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b0jH\u0002J8\u0010k\u001a\u00020H2\u0006\u0010^\u001a\u00020J2\u0006\u0010-\u001a\u00020.2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0002J\u0010\u0010r\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0014J8\u0010s\u001a\u00020H2\u0006\u0010t\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020\u000b2\u0006\u0010w\u001a\u00020\u000b2\u0006\u0010x\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000bH\u0002J\u0018\u0010z\u001a\u00020H2\u0006\u0010{\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u000bH\u0002J \u0010|\u001a\u00020H2\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u000bH\u0002J\u0018\u0010}\u001a\u00020H2\u0006\u0010K\u001a\u00020L2\u0006\u0010O\u001a\u00020PH\u0002J\u0010\u0010~\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0016J \u0010\u007f\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010O\u001a\u00020PH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001c\u0010'\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010*\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0013\"\u0004\b9\u0010\u0015R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u0010F\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER:\u0010l\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030n\u0012\b\u0012\u00060oR\u00020\u00000mj\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030n\u0012\b\u0012\u00060oR\u00020\u0000`pX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2;", "Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "hel", "", "dottedPaint", "Landroid/graphics/Paint;", "disconnectPoints", "", "sectionDraw", "", "getSectionDraw", "()Z", "setSectionDraw", "(Z)V", "heightNumber", "getHeightNumber", "()F", "setHeightNumber", "(F)V", "lowNumber", "getLowNumber", "setLowNumber", "completeGradientColor", "Lcom/github/mikephil/charting/model/GradientColor;", "getCompleteGradientColor", "()Lcom/github/mikephil/charting/model/GradientColor;", "setCompleteGradientColor", "(Lcom/github/mikephil/charting/model/GradientColor;)V", "heightGradientColor", "getHeightGradientColor", "setHeightGradientColor", "normalGradientColor", "getNormalGradientColor", "setNormalGradientColor", "lowGradientColor", "getLowGradientColor", "setLowGradientColor", "maskColor", "", "getMaskColor", "()I", "setMaskColor", "(I)V", "maskPaint", "pair", "", "pair2", "drawBessel", "getDrawBessel", "setDrawBessel", "highlightLineBean", "Lcom/heytap/health/core/widget/charts/data/HighlightLineBean;", "getHighlightLineBean", "()Lcom/heytap/health/core/widget/charts/data/HighlightLineBean;", "setHighlightLineBean", "(Lcom/heytap/health/core/widget/charts/data/HighlightLineBean;)V", "isDrawHighlight", "outerCircleColor", "getOuterCircleColor", "()Ljava/lang/Integer;", "setOuterCircleColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "drawDataSet", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "drawHorizontalBezier", "drawCanvas", "trans", "Lcom/github/mikephil/charting/utils/Transformer;", "lineGradientColor", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setGradientColorForPaint", "paint", "gradientColor", "initRenderPaintStyle", "getDrawY", "y", "getAlpha", "disconnectLine", "canvas", "transformer", "prevX", "animatePreY", "curX", "animateCurY", "initDottedPaintStyle", "judgeSinglePoint", "j", "checkEntryIsNull", "drawDisconnectPoints", "points", "", "drawMask", "mImageCaches", "Ljava/util/HashMap;", "Lcom/github/mikephil/charting/interfaces/datasets/IDataSet;", "Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2$DataSetImageCache;", "Lkotlin/collections/HashMap;", "mCirclesBuffer", "drawCircles", "processHighlightCubicTo", "x1", "y1", "x2", "y2", "x3", "y3", "processHighlightLineTo", "x", "highlightDisconnectLine", "drawHighlightCubicFill", "drawExtras", "drawHighlightPath", "Companion", "DataSetImageCache", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthLineChartRenderer2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthLineChartRenderer2.kt\ncom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,893:1\n1869#2,2:894\n*S KotlinDebug\n*F\n+ 1 HealthLineChartRenderer2.kt\ncom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2\n*L\n834#1:894,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HealthLineChartRenderer2 extends HealthLineChartRenderer {

    @NotNull
    private static final String TAG = "HealthLineChartRenderer2";

    @Nullable
    private GradientColor completeGradientColor;

    @NotNull
    private final List<Float> disconnectPoints;

    @NotNull
    private final Paint dottedPaint;
    private boolean drawBessel;

    @Nullable
    private GradientColor heightGradientColor;
    private float heightNumber;
    private float hel;

    @Nullable
    private HighlightLineBean highlightLineBean;
    private boolean isDrawHighlight;

    @Nullable
    private GradientColor lowGradientColor;
    private float lowNumber;

    @NotNull
    private final float[] mCirclesBuffer;

    @NotNull
    private final HashMap<IDataSet<?>, DataSetImageCache> mImageCaches;
    private int maskColor;

    @NotNull
    private final Paint maskPaint;

    @Nullable
    private GradientColor normalGradientColor;

    @Nullable
    private Integer outerCircleColor;

    @NotNull
    private final float[] pair;

    @NotNull
    private final float[] pair2;
    private boolean sectionDraw;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2$DataSetImageCache;", "", "<init>", "(Lcom/heytap/health/core/widget/charts/renderer/HealthLineChartRenderer2;)V", "mCirclePathBuffer", "Landroid/graphics/Path;", "circleBitmaps", "", "Landroid/graphics/Bitmap;", "[Landroid/graphics/Bitmap;", "init", "", "set", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "fill", "", "drawCircleHole", "drawTransparentCircleHole", "drawOuterCircle", "getBitmap", "index", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DataSetImageCache {

        @Nullable
        private Bitmap[] circleBitmaps;

        @NotNull
        private final Path mCirclePathBuffer = new Path();

        public DataSetImageCache() {
        }

        public final void fill(@NotNull ILineDataSet set, boolean drawCircleHole, boolean drawTransparentCircleHole, boolean drawOuterCircle) {
            Intrinsics.checkNotNullParameter(set, "set");
            int circleColorCount = set.getCircleColorCount();
            float circleRadius = set.getCircleRadius();
            float circleHoleRadius = set.getCircleHoleRadius();
            float outerCircleHoleRadius = (drawOuterCircle && (set instanceof HealthLineDataSet)) ? ((HealthLineDataSet) set).getOuterCircleHoleRadius() : circleRadius;
            for (int i = 0; i < circleColorCount; i++) {
                int i2 = (int) (outerCircleHoleRadius * 2.1d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_4444);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Bitmap[] bitmapArr = this.circleBitmaps;
                Intrinsics.checkNotNull(bitmapArr);
                bitmapArr[i] = bitmapCreateBitmap;
                ((DataRenderer) HealthLineChartRenderer2.this).mRenderPaint.setColor(set.getCircleColor(i));
                if (drawTransparentCircleHole) {
                    this.mCirclePathBuffer.reset();
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleRadius, Path.Direction.CW);
                    this.mCirclePathBuffer.addCircle(circleRadius, circleRadius, circleHoleRadius, Path.Direction.CCW);
                    canvas.drawPath(this.mCirclePathBuffer, ((DataRenderer) HealthLineChartRenderer2.this).mRenderPaint);
                } else {
                    if (drawOuterCircle) {
                        canvas.drawCircle(outerCircleHoleRadius, outerCircleHoleRadius, outerCircleHoleRadius, ((LineChartRenderer) HealthLineChartRenderer2.this).mCirclePaintInner);
                    }
                    canvas.drawCircle(outerCircleHoleRadius, outerCircleHoleRadius, circleRadius, ((DataRenderer) HealthLineChartRenderer2.this).mRenderPaint);
                    if (drawCircleHole) {
                        canvas.drawCircle(outerCircleHoleRadius, outerCircleHoleRadius, circleHoleRadius, ((LineChartRenderer) HealthLineChartRenderer2.this).mCirclePaintInner);
                    }
                }
            }
        }

        @Nullable
        public final Bitmap getBitmap(int index) {
            Bitmap[] bitmapArr = this.circleBitmaps;
            Intrinsics.checkNotNull(bitmapArr);
            Bitmap[] bitmapArr2 = this.circleBitmaps;
            Intrinsics.checkNotNull(bitmapArr2);
            return bitmapArr[index % bitmapArr2.length];
        }

        public final boolean init(@NotNull ILineDataSet set) {
            Intrinsics.checkNotNullParameter(set, "set");
            int circleColorCount = set.getCircleColorCount();
            Bitmap[] bitmapArr = this.circleBitmaps;
            if (bitmapArr == null) {
                this.circleBitmaps = new Bitmap[circleColorCount];
                return true;
            }
            Intrinsics.checkNotNull(bitmapArr);
            if (bitmapArr.length == circleColorCount) {
                return false;
            }
            this.circleBitmaps = new Bitmap[circleColorCount];
            return true;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineDataSet.Mode.values().length];
            try {
                iArr[LineDataSet.Mode.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineDataSet.Mode.STEPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineDataSet.Mode.CUBIC_BEZIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineDataSet.Mode.HORIZONTAL_BEZIER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HealthLineChartRenderer2(@Nullable LineDataProvider lineDataProvider, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(lineDataProvider, chartAnimator, viewPortHandler);
        this.dottedPaint = new Paint();
        this.disconnectPoints = new ArrayList();
        this.heightNumber = 7.8f;
        this.lowNumber = 3.9f;
        this.maskPaint = new Paint(1);
        this.pair = new float[4];
        this.pair2 = new float[4];
        this.drawBessel = true;
        this.mImageCaches = new HashMap<>();
        this.mCirclesBuffer = new float[2];
    }

    private final boolean checkEntryIsNull(ILineDataSet dataSet, int j) {
        return j > dataSet.getEntryCount() - 1 || j < 0;
    }

    private final void disconnectLine(Canvas canvas, Transformer transformer, float prevX, float animatePreY, float curX, float animateCurY) {
        HealthLineChartRenderer.DisConnectStyle disConnectStyle = this.disConnectStyle;
        if (disConnectStyle == HealthLineChartRenderer.DisConnectStyle.DISCONNECT) {
            this.cubicPathForFill.lineTo(prevX, this.yAxisMin);
            this.cubicPathForFill.lineTo(curX, this.yAxisMin);
            this.cubicPathForFill.lineTo(curX, animateCurY);
            this.cubicPath.moveTo(curX, animateCurY);
            return;
        }
        if (disConnectStyle == HealthLineChartRenderer.DisConnectStyle.DOTTED) {
            this.cubicPathForFill.lineTo(prevX, animatePreY);
            this.cubicPathForFill.lineTo(curX, animateCurY);
            this.cubicPath.moveTo(curX, animateCurY);
            initDottedPaintStyle();
            float[] fArr = {prevX, animatePreY, curX, animateCurY};
            transformer.pointValuesToPixel(fArr);
            canvas.drawLine(fArr[0], fArr[1], fArr[2], fArr[3], this.dottedPaint);
        }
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

    private final void drawHighlightCubicFill(ILineDataSet dataSet, Transformer trans) {
        HighlightLineBean highlightLineBean;
        if (!this.isDrawHighlight || (highlightLineBean = this.highlightLineBean) == null || highlightLineBean.getFillDrawable() == null) {
            return;
        }
        if (highlightLineBean.getCubicFillPath().isEmpty()) {
            f2b.o(TAG, "highlight cubicFillPath points is empty!");
            return;
        }
        if (highlightLineBean.getOnlyOnePoint()) {
            return;
        }
        float fillLinePosition = dataSet.getFillFormatter().getFillLinePosition(dataSet, this.mChart);
        highlightLineBean.getCubicFillPath().lineTo(highlightLineBean.getEndX(), fillLinePosition);
        highlightLineBean.getCubicFillPath().lineTo(highlightLineBean.getStartX(), fillLinePosition);
        highlightLineBean.getCubicFillPath().close();
        trans.pathValueToPixel(highlightLineBean.getCubicFillPath());
        if (Utils.getSDKInt() < 18) {
            throw new RuntimeException("Fill-drawables not (yet) supported below API level 18, this code was run on API level " + Utils.getSDKInt() + ".");
        }
        Drawable fillDrawable = highlightLineBean.getFillDrawable();
        if (fillDrawable != null) {
            fillDrawable.setAlpha(getAlpha());
        }
        int iSave = this.mBitmapCanvas.save();
        this.mBitmapCanvas.clipPath(highlightLineBean.getCubicFillPath());
        setDrawableBounds(highlightLineBean.getFillDrawable());
        Drawable fillDrawable2 = highlightLineBean.getFillDrawable();
        Intrinsics.checkNotNull(fillDrawable2);
        fillDrawable2.draw(this.mBitmapCanvas);
        this.mBitmapCanvas.restoreToCount(iSave);
    }

    private final void drawHighlightPath(Canvas c, ILineDataSet dataSet, Transformer trans) {
        float fConvertDpToPixel;
        HighlightLineBean highlightLineBean = this.highlightLineBean;
        if (highlightLineBean != null) {
            if (highlightLineBean.getLinePath().isEmpty()) {
                f2b.o(TAG, "highlight points is empty!");
                return;
            }
            if (!highlightLineBean.getOnlyOnePoint()) {
                this.mRenderPaint.setStrokeWidth(Utils.convertDpToPixel(highlightLineBean.getLineWidth()));
                this.mRenderPaint.setStyle(Paint.Style.STROKE);
                this.mRenderPaint.setStrokeCap(Paint.Cap.ROUND);
                trans.pathValueToPixel(highlightLineBean.getLinePath());
                c.drawPath(highlightLineBean.getLinePath(), this.mRenderPaint);
                float[] firstPoints = highlightLineBean.getFirstPoints();
                trans.pointValuesToPixel(firstPoints);
                this.mRenderPaint.setStrokeWidth(2.0f);
                c.drawLine(firstPoints[0], this.mViewPortHandler.contentBottom(), firstPoints[0], firstPoints[1], this.mRenderPaint);
                c.drawLine(firstPoints[2], this.mViewPortHandler.contentBottom(), firstPoints[2], firstPoints[3], this.mRenderPaint);
                this.mRenderPaint.setStrokeWidth(dataSet.getLineWidth());
                return;
            }
            float[] firstPoints2 = highlightLineBean.getFirstPoints();
            trans.pointValuesToPixel(firstPoints2);
            float fConvertDpToPixel2 = Utils.convertDpToPixel(highlightLineBean.getRadius());
            this.mRenderPaint.setStyle(Paint.Style.FILL);
            if (this.outerCircleColor != null) {
                fConvertDpToPixel = Utils.convertDpToPixel(1.5f);
                Paint paint = this.mRenderPaint;
                Integer num = this.outerCircleColor;
                Intrinsics.checkNotNull(num);
                paint.setColor(num.intValue());
                this.mRenderPaint.setAlpha(getAlpha());
                c.drawCircle(firstPoints2[0], firstPoints2[1], fConvertDpToPixel2, this.mRenderPaint);
            } else {
                fConvertDpToPixel = 0.0f;
            }
            float fCoerceAtLeast = RangesKt.coerceAtLeast(fConvertDpToPixel2 - fConvertDpToPixel, 1.0f);
            this.mRenderPaint.setColor(dataSet.getColor());
            this.mRenderPaint.setAlpha(getAlpha());
            c.drawCircle(firstPoints2[0], firstPoints2[1], fCoerceAtLeast, this.mRenderPaint);
            this.mRenderPaint.setStyle(Paint.Style.STROKE);
            this.mRenderPaint.setStrokeWidth(2.0f);
            c.drawLine(firstPoints2[0], this.mViewPortHandler.contentBottom(), firstPoints2[0], firstPoints2[1], this.mRenderPaint);
        }
    }

    private final void drawMask(Canvas canvas, int maskColor, float left, float top, float right, float bottom) {
        this.maskPaint.setColor(maskColor);
        canvas.drawRect(left, top, right, bottom, this.maskPaint);
    }

    private final int getAlpha() {
        return (int) (255 * RangesKt.coerceAtMost(1.0f, this.phaseY * 1.5015016f));
    }

    private final float getDrawY(float y) {
        float f = this.hel;
        return f - ((f - y) * this.phaseY);
    }

    private final void highlightDisconnectLine(float prevX, float curX, float animateCurY) {
        HighlightLineBean highlightLineBean;
        if (this.isDrawHighlight && (highlightLineBean = this.highlightLineBean) != null) {
            if (highlightLineBean.getCubicFillPath().isEmpty()) {
                float startX = highlightLineBean.getStartX();
                if (curX <= highlightLineBean.getEndX() && startX <= curX) {
                    highlightLineBean.getCubicFillPath().moveTo(curX, animateCurY);
                }
            } else {
                float startX2 = highlightLineBean.getStartX();
                if (prevX <= highlightLineBean.getEndX() && startX2 <= prevX) {
                    highlightLineBean.getCubicFillPath().lineTo(prevX, this.yAxisMin);
                    highlightLineBean.getCubicFillPath().lineTo(curX, this.yAxisMin);
                    highlightLineBean.getCubicFillPath().lineTo(curX, animateCurY);
                }
            }
            float startX3 = highlightLineBean.getStartX();
            if (curX > highlightLineBean.getEndX() || startX3 > curX) {
                return;
            }
            if (highlightLineBean.getLinePath().isEmpty()) {
                highlightLineBean.getFirstPoints()[0] = curX;
                highlightLineBean.getFirstPoints()[1] = animateCurY;
            } else {
                highlightLineBean.getFirstPoints()[2] = curX;
                highlightLineBean.getFirstPoints()[3] = animateCurY;
            }
            highlightLineBean.getLinePath().moveTo(curX, animateCurY);
        }
    }

    private final void initDottedPaintStyle() {
        this.dottedPaint.setStrokeWidth(this.mRenderPaint.getStrokeWidth());
        this.dottedPaint.setColor(this.mRenderPaint.getColor());
        this.dottedPaint.setStrokeCap(Paint.Cap.ROUND);
        this.dottedPaint.setPathEffect(new DashPathEffect(new float[]{12.0f, 12.0f}, 0.0f));
    }

    private final void initRenderPaintStyle(ILineDataSet dataSet) {
        this.mRenderPaint.setStrokeWidth(dataSet.getLineWidth());
        this.mRenderPaint.setColor(dataSet.getColor());
        this.mRenderPaint.setStyle(Paint.Style.STROKE);
        this.mRenderPaint.setAlpha(getAlpha());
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

    private final void processHighlightCubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
        HighlightLineBean highlightLineBean;
        if (this.isDrawHighlight && (highlightLineBean = this.highlightLineBean) != null) {
            if (highlightLineBean.getLinePath().isEmpty()) {
                float startX = highlightLineBean.getStartX();
                if (x3 > highlightLineBean.getEndX() || startX > x3) {
                    return;
                }
                highlightLineBean.getLinePath().moveTo(x3, y3);
                highlightLineBean.getCubicFillPath().moveTo(x3, y3);
                highlightLineBean.getFirstPoints()[0] = x3;
                highlightLineBean.getFirstPoints()[1] = y3;
                return;
            }
            float startX2 = highlightLineBean.getStartX();
            if (x1 > highlightLineBean.getEndX() || startX2 > x1) {
                return;
            }
            highlightLineBean.getLinePath().cubicTo(x1, y1, x2, y2, x3, y3);
            highlightLineBean.getCubicFillPath().cubicTo(x1, y1, x2, y2, x3, y3);
            if (highlightLineBean.getStartX() != highlightLineBean.getEndX()) {
                highlightLineBean.setOnlyOnePoint(false);
            }
            highlightLineBean.getFirstPoints()[2] = x3;
            highlightLineBean.getFirstPoints()[3] = y3;
        }
    }

    private final void processHighlightLineTo(float x, float y) {
        HighlightLineBean highlightLineBean;
        if (this.isDrawHighlight && (highlightLineBean = this.highlightLineBean) != null) {
            float startX = highlightLineBean.getStartX();
            if (x > highlightLineBean.getEndX() || startX > x) {
                return;
            }
            if (highlightLineBean.getLinePath().isEmpty()) {
                highlightLineBean.getLinePath().moveTo(x, y);
                highlightLineBean.getFirstPoints()[0] = x;
                highlightLineBean.getFirstPoints()[1] = y;
            } else {
                highlightLineBean.getLinePath().lineTo(x, y);
                if (highlightLineBean.getStartX() != highlightLineBean.getEndX()) {
                    highlightLineBean.setOnlyOnePoint(false);
                }
                highlightLineBean.getFirstPoints()[2] = x;
                highlightLineBean.getFirstPoints()[3] = y;
            }
        }
    }

    private final void setGradientColorForPaint(Paint paint, GradientColor gradientColor, float left, float top, float right, float bottom) {
        paint.setShader(new LinearGradient(left, top, right, bottom, gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawCircles(@NotNull Canvas c) {
        boolean z;
        boolean z2;
        DataSetImageCache dataSetImageCache;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(c, "c");
        this.mRenderPaint.setStyle(Paint.Style.FILL);
        float phaseY = this.mAnimator.getPhaseY();
        float[] fArr = this.mCirclesBuffer;
        boolean z3 = false;
        float f = 0.0f;
        fArr[0] = 0.0f;
        boolean z4 = true;
        fArr[1] = 0.0f;
        List dataSets = this.mChart.getLineData().getDataSets();
        int size = dataSets.size();
        int i = 0;
        while (i < size) {
            ILineDataSet iLineDataSet = (ILineDataSet) dataSets.get(i);
            if (iLineDataSet.isVisible() && iLineDataSet.isDrawCirclesEnabled() && iLineDataSet.getEntryCount() != 0) {
                this.mCirclePaintInner.setColor(iLineDataSet.getCircleHoleColor());
                Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
                this.mXBounds.set(this.mChart, iLineDataSet);
                float circleRadius = iLineDataSet.getCircleRadius();
                if (iLineDataSet instanceof HealthLineDataSet) {
                    HealthLineDataSet healthLineDataSet = (HealthLineDataSet) iLineDataSet;
                    float outerCircleHoleRadius = healthLineDataSet.getOuterCircleHoleRadius();
                    z2 = (!healthLineDataSet.getIsDrawOuterCircleEnabled() || outerCircleHoleRadius <= circleRadius) ? z3 : z4 ? 1 : 0;
                    if (z2) {
                        circleRadius = outerCircleHoleRadius;
                    }
                } else {
                    z2 = z3;
                }
                float circleHoleRadius = iLineDataSet.getCircleHoleRadius();
                boolean z5 = (!iLineDataSet.isDrawCircleHoleEnabled() || circleHoleRadius >= circleRadius || circleHoleRadius <= f) ? z3 : z4 ? 1 : 0;
                boolean z6 = (z5 && iLineDataSet.getCircleHoleColor() == 1122867) ? z4 ? 1 : 0 : z3;
                if (this.mImageCaches.containsKey(iLineDataSet)) {
                    DataSetImageCache dataSetImageCache2 = this.mImageCaches.get(iLineDataSet);
                    Intrinsics.checkNotNull(dataSetImageCache2);
                    dataSetImageCache = dataSetImageCache2;
                    z = z3;
                } else {
                    dataSetImageCache = new DataSetImageCache();
                    z = z3;
                    this.mImageCaches.put(iLineDataSet, dataSetImageCache);
                }
                Intrinsics.checkNotNull(iLineDataSet);
                if (dataSetImageCache.init(iLineDataSet)) {
                    dataSetImageCache.fill(iLineDataSet, z5, z6, z2);
                }
                BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
                int i2 = xBounds.range;
                int i3 = xBounds.min;
                int i4 = i2 + i3;
                ?? r6 = z4;
                if (i3 <= i4) {
                    while (true) {
                        ?? entryForIndex = iLineDataSet.getEntryForIndex(i3);
                        if (entryForIndex == 0) {
                            break;
                        }
                        this.mCirclesBuffer[z ? 1 : 0] = entryForIndex.getX();
                        this.mCirclesBuffer[r6] = entryForIndex.getY() * phaseY;
                        transformer.pointValuesToPixel(this.mCirclesBuffer);
                        if (!this.mViewPortHandler.isInBoundsRight(this.mCirclesBuffer[z ? 1 : 0])) {
                            break;
                        }
                        if (this.mViewPortHandler.isInBoundsLeft(this.mCirclesBuffer[z ? 1 : 0]) && this.mViewPortHandler.isInBoundsY(this.mCirclesBuffer[r6]) && (bitmap = dataSetImageCache.getBitmap(i3)) != null) {
                            float[] fArr2 = this.mCirclesBuffer;
                            c.drawBitmap(bitmap, fArr2[z ? 1 : 0] - circleRadius, fArr2[r6] - circleRadius, (Paint) null);
                        }
                        if (i3 != i4) {
                            i3++;
                            r6 = 1;
                        }
                    }
                }
            } else {
                z = z3;
            }
            i++;
            z3 = z;
            f = 0.0f;
            z4 = true;
        }
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawDataSet(@NotNull Canvas c, @NotNull ILineDataSet dataSet) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        if (dataSet.getEntryCount() < 1) {
            return;
        }
        this.mRenderPaint.setStrokeWidth(dataSet.getLineWidth());
        this.mRenderPaint.setPathEffect(dataSet.getDashPathEffect());
        LineDataSet.Mode mode = dataSet.getMode();
        int i = mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1 || i == 2) {
            drawLinear(c, dataSet);
        } else if (i == 3) {
            drawCubicBezier(dataSet);
        } else if (i != 4) {
            drawLinear(c, dataSet);
        } else {
            drawHorizontalBezier(dataSet);
        }
        this.mRenderPaint.setPathEffect(null);
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.drawExtras(c);
        Iterable<ILineDataSet> dataSets = this.mChart.getLineData().getDataSets();
        Intrinsics.checkNotNull(dataSets);
        for (ILineDataSet iLineDataSet : dataSets) {
            String label = iLineDataSet.getLabel();
            HighlightLineBean highlightLineBean = this.highlightLineBean;
            if (TextUtils.equals(label, highlightLineBean != null ? highlightLineBean.getDataSetLabel() : null)) {
                Transformer transformer = this.mChart.getTransformer(iLineDataSet.getAxisDependency());
                Intrinsics.checkNotNull(iLineDataSet);
                Intrinsics.checkNotNull(transformer);
                drawHighlightPath(c, iLineDataSet, transformer);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r16v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r2v33, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.heytap.health.core.widget.charts.renderer.HealthLineChartRenderer, com.heytap.health.core.widget.charts.renderer.BorderCompatibilityRenderer, com.github.mikephil.charting.renderer.LineChartRenderer
    public void drawHorizontalBezier(@NotNull ILineDataSet dataSet) {
        ILineDataSet iLineDataSet;
        Transformer transformer;
        int i;
        Path cubicFillPath;
        Path linePath;
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        String label = dataSet.getLabel();
        HighlightLineBean highlightLineBean = this.highlightLineBean;
        this.isDrawHighlight = TextUtils.equals(label, highlightLineBean != null ? highlightLineBean.getDataSetLabel() : null);
        this.phaseY = this.mAnimator.getPhaseY();
        if (dataSet instanceof HealthLineDataSet) {
            HealthLineDataSet healthLineDataSet = (HealthLineDataSet) dataSet;
            if (!healthLineDataSet.getAnimationEnable()) {
                this.phaseY = 1.0f;
            } else if (healthLineDataSet.getAnimationFadeOut()) {
                this.phaseY = 1 - this.mAnimator.getPhaseY();
            }
        }
        initRenderPaintStyle(dataSet);
        Transformer transformer2 = this.mChart.getTransformer(dataSet.getAxisDependency());
        float f = 2.0f;
        this.hel = (dataSet.getYMax() + dataSet.getYMin()) / 2.0f;
        this.mXBounds.set(this.mChart, dataSet);
        initBound(dataSet, this.mXBounds);
        this.cubicPath.reset();
        this.cubicPathForFill.reset();
        this.disconnectPoints.clear();
        if (this.isDrawHighlight) {
            HighlightLineBean highlightLineBean2 = this.highlightLineBean;
            if (highlightLineBean2 != null && (linePath = highlightLineBean2.getLinePath()) != null) {
                linePath.reset();
            }
            HighlightLineBean highlightLineBean3 = this.highlightLineBean;
            if (highlightLineBean3 != null && (cubicFillPath = highlightLineBean3.getCubicFillPath()) != null) {
                cubicFillPath.reset();
            }
        }
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        if (xBounds.range >= 1) {
            ?? entryForIndex = dataSet.getEntryForIndex(xBounds.min);
            float drawY = getDrawY(entryForIndex.getY());
            float fIsBoundary = isBoundary(entryForIndex.getX(), true);
            float fIsBoundary2 = isBoundary(drawY, false);
            this.cubicPath.moveTo(fIsBoundary, fIsBoundary2);
            this.cubicPathForFill.moveTo(fIsBoundary, fIsBoundary2);
            processHighlightLineTo(entryForIndex.getX(), drawY);
            if (judgeSinglePoint(dataSet, this.mXBounds.min)) {
                this.disconnectPoints.add(Float.valueOf(entryForIndex.getX()));
                List<Float> list = this.disconnectPoints;
                float f2 = this.hel;
                list.add(Float.valueOf(f2 - ((f2 - entryForIndex.getY()) * this.phaseY)));
            }
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            int i2 = xBounds2.min;
            int i3 = i2 + 1;
            int i4 = xBounds2.range + i2;
            if (i3 <= i4) {
                Entry entry = entryForIndex;
                int i5 = i3;
                while (true) {
                    ?? entryForIndex2 = dataSet.getEntryForIndex(i5);
                    float drawY2 = getDrawY(entry.getY());
                    float drawY3 = getDrawY(entryForIndex2.getY());
                    float x = entry.getX() + ((entryForIndex2.getX() - entry.getX()) / f);
                    if (judgeXCutInterval(entry.getX(), entryForIndex2.getX())) {
                        int i6 = i5;
                        Transformer transformer3 = transformer2;
                        Canvas mBitmapCanvas = this.mBitmapCanvas;
                        Intrinsics.checkNotNullExpressionValue(mBitmapCanvas, "mBitmapCanvas");
                        Intrinsics.checkNotNull(transformer3);
                        i = i6;
                        disconnectLine(mBitmapCanvas, transformer3, entry.getX(), drawY2, entryForIndex2.getX(), drawY3);
                        transformer = transformer3;
                        highlightDisconnectLine(entry.getX(), entryForIndex2.getX(), drawY3);
                        BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                        if (i <= xBounds3.min + xBounds3.range && judgeSinglePoint(dataSet, i)) {
                            this.disconnectPoints.add(Float.valueOf(entryForIndex2.getX()));
                            List<Float> list2 = this.disconnectPoints;
                            float f3 = this.hel;
                            list2.add(Float.valueOf(f3 - ((f3 - entryForIndex2.getY()) * this.phaseY)));
                        }
                    } else {
                        transformer = transformer2;
                        i = i5;
                        if (this.drawBessel) {
                            float fIsBoundary3 = isBoundary(x, true);
                            float fIsBoundary4 = isBoundary(drawY2, false);
                            float fIsBoundary5 = isBoundary(x, true);
                            float fIsBoundary6 = isBoundary(drawY3, false);
                            float fIsBoundary7 = isBoundary(entryForIndex2.getX(), true);
                            float fIsBoundary8 = isBoundary(drawY3, false);
                            this.cubicPath.cubicTo(fIsBoundary3, fIsBoundary4, fIsBoundary5, fIsBoundary6, fIsBoundary7, fIsBoundary8);
                            this.cubicPathForFill.cubicTo(fIsBoundary3, fIsBoundary4, fIsBoundary5, fIsBoundary6, fIsBoundary7, fIsBoundary8);
                            processHighlightCubicTo(x, drawY2, x, drawY3, entryForIndex2.getX(), drawY3);
                        } else {
                            float fIsBoundary9 = isBoundary(entryForIndex2.getX(), true);
                            float fIsBoundary10 = isBoundary(drawY3, false);
                            this.cubicPath.lineTo(fIsBoundary9, fIsBoundary10);
                            this.cubicPathForFill.lineTo(fIsBoundary9, fIsBoundary10);
                            processHighlightLineTo(entryForIndex2.getX(), drawY3);
                        }
                    }
                    if (i == i4) {
                        break;
                    }
                    i5 = i + 1;
                    entry = entryForIndex2;
                    transformer2 = transformer;
                    f = 2.0f;
                }
            } else {
                transformer = transformer2;
            }
            if (dataSet.isDrawFilledEnabled()) {
                this.cubicFillPath.reset();
                this.cubicFillPath.addPath(this.cubicPathForFill);
                iLineDataSet = dataSet;
                Transformer transformer4 = transformer;
                drawCubicFill(this.mBitmapCanvas, iLineDataSet, this.cubicFillPath, transformer4, this.mXBounds);
                transformer2 = transformer4;
            } else {
                iLineDataSet = dataSet;
                transformer2 = transformer;
            }
        } else {
            iLineDataSet = dataSet;
            if (iLineDataSet.getEntryCount() > 0) {
                float lowestVisibleX = this.mChart.getLowestVisibleX();
                float highestVisibleX = this.mChart.getHighestVisibleX();
                ?? entryForXValue = iLineDataSet.getEntryForXValue(lowestVisibleX, 0.0f, DataSet.Rounding.DOWN);
                ?? entryForXValue2 = iLineDataSet.getEntryForXValue(highestVisibleX, 0.0f, DataSet.Rounding.UP);
                if (entryForXValue.getY() > 0.0f && entryForXValue2.getY() > 0.0f && entryForXValue.getX() == entryForXValue2.getX()) {
                    this.disconnectPoints.add(Float.valueOf(entryForXValue.getX()));
                    List<Float> list3 = this.disconnectPoints;
                    float f4 = this.hel;
                    list3.add(Float.valueOf(f4 - ((f4 - entryForXValue.getY()) * this.phaseY)));
                }
            }
        }
        transformer2.pathValueToPixel(this.cubicPath);
        if (this.sectionDraw) {
            float[] fArr = this.pair;
            fArr[0] = 0.0f;
            fArr[1] = this.heightNumber;
            fArr[2] = 0.0f;
            fArr[3] = this.lowNumber;
            transformer2.pointValuesToPixel(fArr);
            this.pair[2] = this.mViewPortHandler.contentRight();
            if (this.heightGradientColor != null) {
                Intrinsics.checkNotNull(transformer2);
                GradientColor gradientColor = this.heightGradientColor;
                Intrinsics.checkNotNull(gradientColor);
                drawCanvas(transformer2, gradientColor, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.pair[1]);
            }
            if (this.normalGradientColor != null) {
                Intrinsics.checkNotNull(transformer2);
                GradientColor gradientColor2 = this.normalGradientColor;
                Intrinsics.checkNotNull(gradientColor2);
                drawCanvas(transformer2, gradientColor2, this.mViewPortHandler.contentLeft(), this.pair[1], this.mViewPortHandler.contentRight(), this.pair[3]);
            }
            if (this.lowGradientColor != null) {
                Intrinsics.checkNotNull(transformer2);
                GradientColor gradientColor3 = this.lowGradientColor;
                Intrinsics.checkNotNull(gradientColor3);
                drawCanvas(transformer2, gradientColor3, this.mViewPortHandler.contentLeft(), this.pair[3], this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom());
            }
        } else {
            Intrinsics.checkNotNull(transformer2);
            drawHighlightCubicFill(iLineDataSet, transformer2);
            GradientColor gradientColor4 = this.completeGradientColor;
            if (gradientColor4 != null) {
                Intrinsics.checkNotNull(gradientColor4);
                drawCanvas(transformer2, gradientColor4, this.mViewPortHandler.contentLeft(), this.mViewPortHandler.contentTop(), this.mViewPortHandler.contentRight(), this.mViewPortHandler.contentBottom());
            } else {
                this.mBitmapCanvas.drawPath(this.cubicPath, this.mRenderPaint);
                this.mRenderPaint.setStyle(Paint.Style.FILL);
                Canvas mBitmapCanvas2 = this.mBitmapCanvas;
                Intrinsics.checkNotNullExpressionValue(mBitmapCanvas2, "mBitmapCanvas");
                Paint mRenderPaint = this.mRenderPaint;
                Intrinsics.checkNotNullExpressionValue(mRenderPaint, "mRenderPaint");
                drawDisconnectPoints(mBitmapCanvas2, mRenderPaint, transformer2, this.disconnectPoints);
                this.mRenderPaint.setStyle(Paint.Style.STROKE);
            }
        }
        if (this.maskColor != 0) {
            float[] fArr2 = this.pair2;
            fArr2[0] = 0.0f;
            fArr2[1] = this.heightNumber;
            fArr2[2] = 0.0f;
            fArr2[3] = this.lowNumber;
            transformer2.pointValuesToPixel(fArr2);
            Canvas mBitmapCanvas3 = this.mBitmapCanvas;
            Intrinsics.checkNotNullExpressionValue(mBitmapCanvas3, "mBitmapCanvas");
            drawMask(mBitmapCanvas3, this.maskColor, this.mViewPortHandler.contentLeft(), this.pair2[1], this.mViewPortHandler.contentRight(), this.pair2[3]);
        }
        this.mRenderPaint.setPathEffect(null);
        this.mRenderPaint.setAlpha(255);
    }

    @Nullable
    public final GradientColor getCompleteGradientColor() {
        return this.completeGradientColor;
    }

    public final boolean getDrawBessel() {
        return this.drawBessel;
    }

    @Nullable
    public final GradientColor getHeightGradientColor() {
        return this.heightGradientColor;
    }

    public final float getHeightNumber() {
        return this.heightNumber;
    }

    @Nullable
    public final HighlightLineBean getHighlightLineBean() {
        return this.highlightLineBean;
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

    @Nullable
    public final Integer getOuterCircleColor() {
        return this.outerCircleColor;
    }

    public final boolean getSectionDraw() {
        return this.sectionDraw;
    }

    public final void setCompleteGradientColor(@Nullable GradientColor gradientColor) {
        this.completeGradientColor = gradientColor;
    }

    public final void setDrawBessel(boolean z) {
        this.drawBessel = z;
    }

    public final void setHeightGradientColor(@Nullable GradientColor gradientColor) {
        this.heightGradientColor = gradientColor;
    }

    public final void setHeightNumber(float f) {
        this.heightNumber = f;
    }

    public final void setHighlightLineBean(@Nullable HighlightLineBean highlightLineBean) {
        this.highlightLineBean = highlightLineBean;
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

    public final void setOuterCircleColor(@Nullable Integer num) {
        this.outerCircleColor = num;
    }

    public final void setSectionDraw(boolean z) {
        this.sectionDraw = z;
    }
}
