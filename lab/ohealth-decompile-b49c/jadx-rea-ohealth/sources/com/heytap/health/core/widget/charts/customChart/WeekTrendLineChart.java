package com.heytap.health.core.widget.charts.customChart;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 n2\u00020\u0001:\u0006nopqrsB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0014J\u0016\u0010J\u001a\u00020G2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010/\u001a\u000200J\b\u0010K\u001a\u000200H\u0002JB\u0010L\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u00132\b\u0010S\u001a\u0004\u0018\u00010!H\u0002J8\u0010T\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010U\u001a\u00020!2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0013H\u0002J@\u0010/\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u00108\u001a\u00020\n2\u0006\u0010=\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0013H\u0002J@\u0010V\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020Y2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0013H\u0002J@\u0010Z\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u00108\u001a\u00020\n2\u0006\u0010=\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0013H\u0002J\u001e\u0010[\u001a\u00020G2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0]2\u0006\u0010^\u001a\u00020\u0013H\u0002J@\u0010_\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u00132\u0006\u0010`\u001a\u00020Y2\u0006\u0010X\u001a\u00020YH\u0002J\b\u0010a\u001a\u00020\u0013H\u0002J\b\u0010b\u001a\u00020\u0013H\u0002J\b\u0010c\u001a\u00020\u0013H\u0002J,\u0010d\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020N0e2\u0006\u0010f\u001a\u00020\u00132\u0006\u00108\u001a\u00020\n2\u0006\u0010=\u001a\u00020\nH\u0002J(\u0010g\u001a\u00020N2\u0006\u0010M\u001a\u00020N2\u0006\u00108\u001a\u00020\n2\u0006\u0010=\u001a\u00020\n2\u0006\u0010f\u001a\u00020\u0013H\u0002J\u001c\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0e2\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010i\u001a\u00020\u00132\u0006\u0010j\u001a\u00020\u0013H\u0002J\u0006\u0010k\u001a\u00020GJ\u000e\u0010l\u001a\u00020G2\u0006\u0010E\u001a\u00020\u0013J\u0006\u0010m\u001a\u00020\u0013R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u001e\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u0011\u0010)\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b*\u0010\u0015R\u0011\u0010+\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b,\u0010\u0015R\u0011\u0010-\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b.\u0010\u0015R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001a\u00108\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "stepTrent", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$StepTrent;", "getStepTrent", "()Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$StepTrent;", "setStepTrent", "(Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$StepTrent;)V", "bottomOffset", "", "getBottomOffset", "()F", "rightOffset", "getRightOffset", "leftOffset", "getLeftOffset", "topOffset", "getTopOffset", "rightTextEndOffset", "getRightTextEndOffset", "boundary", "getBoundary", "fillLeftDrawable", "Landroid/graphics/drawable/Drawable;", "getFillLeftDrawable", "()Landroid/graphics/drawable/Drawable;", "setFillLeftDrawable", "(Landroid/graphics/drawable/Drawable;)V", "fillRightDrawable", "getFillRightDrawable", "setFillRightDrawable", "lineWidth", "getLineWidth", "centerSpace", "getCenterSpace", "radius", "getRadius", "drawRightLine", "", "getDrawRightLine", "()Z", "setDrawRightLine", "(Z)V", "drawCircle", "getDrawCircle", "setDrawCircle", "yMax", "getYMax", "()I", "setYMax", "(I)V", "yMin", "getYMin", "setYMin", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "filledPath", "phaseY", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshData", "judgeTrentValid", "drawLine", "chartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "fillDrawable", "drawCubicFill", ResourcesUtil.ResourceType.DRAWABLE, "drawBottomText", "textColor", "text", "", "drawRightText", "adjustTextHeight", "textHeightList", "", "pairHeight", "drawRightTextPair", "number", "getRightTextPairHeight", "getRightTextHeight", "getRightNumberHeight", "transferData", "Lkotlin/Pair;", "chartHeight", "transferSingleData", "countYValue", "dp", "dpValue", "animateY", "setPhaseY", "getPhaseY", "Companion", "StepTrent", "RightLineMsg", "SingleChartData", "SingleEntry", "Point", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekTrendLineChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekTrendLineChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n1878#2,3:552\n1869#2,2:555\n1878#2,3:557\n1068#2:560\n1869#2,2:561\n1878#2,3:563\n2746#2,3:566\n1563#2:569\n1634#2,2:570\n1563#2:572\n1634#2,3:573\n1636#2:576\n1869#2,2:577\n*S KotlinDebug\n*F\n+ 1 WeekTrendLineChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart\n*L\n213#1:552,3\n241#1:555,2\n310#1:557,3\n360#1:560\n361#1:561,2\n367#1:563,3\n452#1:566,3\n483#1:569\n483#1:570,2\n486#1:572\n486#1:573,3\n483#1:576\n500#1:577,2\n*E\n"})
/* loaded from: classes10.dex */
public final class WeekTrendLineChart extends View {

    @NotNull
    public static final String TAG = "WeekTrendLineChart";
    private boolean drawCircle;
    private boolean drawRightLine;

    @Nullable
    private Drawable fillLeftDrawable;

    @Nullable
    private Drawable fillRightDrawable;

    @NotNull
    private final Path filledPath;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;
    private float phaseY;

    @NotNull
    private StepTrent stepTrent;
    private int yMax;
    private int yMin;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$Point;", "", "x", "", "y", "color", "", "<init>", "(FFI)V", "getX", "()F", "getY", "getColor", "()I", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Point {
        private final int color;
        private final float x;
        private final float y;

        public Point(float f, float f2, int i) {
            this.x = f;
            this.y = f2;
            this.color = i;
        }

        public static /* synthetic */ Point copy$default(Point point, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = point.x;
            }
            if ((i2 & 2) != 0) {
                f2 = point.y;
            }
            if ((i2 & 4) != 0) {
                i = point.color;
            }
            return point.copy(f, f2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* renamed from: component2, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* renamed from: component3, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        @NotNull
        public final Point copy(float x, float y, int color) {
            return new Point(x, y, color);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Float.compare(this.x, point.x) == 0 && Float.compare(this.y, point.y) == 0 && this.color == point.color;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return (((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Integer.hashCode(this.color);
        }

        @NotNull
        public String toString() {
            return "Point(x=" + this.x + ", y=" + this.y + ", color=" + this.color + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$RightLineMsg;", "", "textMsg", "", "value", "", "drawValueStr", "valueColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTextMsg", "()Ljava/lang/String;", "getValue", "()I", "getDrawValueStr", "getValueColor", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RightLineMsg {

        @NotNull
        private final String drawValueStr;

        @NotNull
        private final String textMsg;
        private final int value;
        private final int valueColor;

        public RightLineMsg(@NotNull String textMsg, int i, @NotNull String drawValueStr, int i2) {
            Intrinsics.checkNotNullParameter(textMsg, "textMsg");
            Intrinsics.checkNotNullParameter(drawValueStr, "drawValueStr");
            this.textMsg = textMsg;
            this.value = i;
            this.drawValueStr = drawValueStr;
            this.valueColor = i2;
        }

        public static /* synthetic */ RightLineMsg copy$default(RightLineMsg rightLineMsg, String str, int i, String str2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = rightLineMsg.textMsg;
            }
            if ((i3 & 2) != 0) {
                i = rightLineMsg.value;
            }
            if ((i3 & 4) != 0) {
                str2 = rightLineMsg.drawValueStr;
            }
            if ((i3 & 8) != 0) {
                i2 = rightLineMsg.valueColor;
            }
            return rightLineMsg.copy(str, i, str2, i2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTextMsg() {
            return this.textMsg;
        }

        /* renamed from: component2, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getDrawValueStr() {
            return this.drawValueStr;
        }

        /* renamed from: component4, reason: from getter */
        public final int getValueColor() {
            return this.valueColor;
        }

        @NotNull
        public final RightLineMsg copy(@NotNull String textMsg, int value, @NotNull String drawValueStr, int valueColor) {
            Intrinsics.checkNotNullParameter(textMsg, "textMsg");
            Intrinsics.checkNotNullParameter(drawValueStr, "drawValueStr");
            return new RightLineMsg(textMsg, value, drawValueStr, valueColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightLineMsg)) {
                return false;
            }
            RightLineMsg rightLineMsg = (RightLineMsg) other;
            return Intrinsics.areEqual(this.textMsg, rightLineMsg.textMsg) && this.value == rightLineMsg.value && Intrinsics.areEqual(this.drawValueStr, rightLineMsg.drawValueStr) && this.valueColor == rightLineMsg.valueColor;
        }

        @NotNull
        public final String getDrawValueStr() {
            return this.drawValueStr;
        }

        @NotNull
        public final String getTextMsg() {
            return this.textMsg;
        }

        public final int getValue() {
            return this.value;
        }

        public final int getValueColor() {
            return this.valueColor;
        }

        public int hashCode() {
            return (((((this.textMsg.hashCode() * 31) + Integer.hashCode(this.value)) * 31) + this.drawValueStr.hashCode()) * 31) + Integer.hashCode(this.valueColor);
        }

        @NotNull
        public String toString() {
            return "RightLineMsg(textMsg=" + this.textMsg + ", value=" + this.value + ", drawValueStr=" + this.drawValueStr + ", valueColor=" + this.valueColor + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;", "", "chartTitle", "", "color", "", "data", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleEntry;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getChartTitle", "()Ljava/lang/String;", "getColor", "()I", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SingleChartData {

        @NotNull
        private final String chartTitle;
        private final int color;

        @NotNull
        private final List<SingleEntry> data;

        public SingleChartData(@NotNull String chartTitle, int i, @NotNull List<SingleEntry> data) {
            Intrinsics.checkNotNullParameter(chartTitle, "chartTitle");
            Intrinsics.checkNotNullParameter(data, "data");
            this.chartTitle = chartTitle;
            this.color = i;
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SingleChartData copy$default(SingleChartData singleChartData, String str, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = singleChartData.chartTitle;
            }
            if ((i2 & 2) != 0) {
                i = singleChartData.color;
            }
            if ((i2 & 4) != 0) {
                list = singleChartData.data;
            }
            return singleChartData.copy(str, i, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getChartTitle() {
            return this.chartTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        @NotNull
        public final List<SingleEntry> component3() {
            return this.data;
        }

        @NotNull
        public final SingleChartData copy(@NotNull String chartTitle, int color, @NotNull List<SingleEntry> data) {
            Intrinsics.checkNotNullParameter(chartTitle, "chartTitle");
            Intrinsics.checkNotNullParameter(data, "data");
            return new SingleChartData(chartTitle, color, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleChartData)) {
                return false;
            }
            SingleChartData singleChartData = (SingleChartData) other;
            return Intrinsics.areEqual(this.chartTitle, singleChartData.chartTitle) && this.color == singleChartData.color && Intrinsics.areEqual(this.data, singleChartData.data);
        }

        @NotNull
        public final String getChartTitle() {
            return this.chartTitle;
        }

        public final int getColor() {
            return this.color;
        }

        @NotNull
        public final List<SingleEntry> getData() {
            return this.data;
        }

        public int hashCode() {
            return (((this.chartTitle.hashCode() * 31) + Integer.hashCode(this.color)) * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleChartData(chartTitle=" + this.chartTitle + ", color=" + this.color + ", data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleEntry;", "", "barValue", "", "limitValues", "", "barColor", "limitLineColors", "", "<init>", "(ILjava/util/List;ILjava/util/List;)V", "getBarValue", "()I", "getLimitValues", "()Ljava/util/List;", "getBarColor", "getLimitLineColors", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SingleEntry {
        private final int barColor;
        private final int barValue;

        @NotNull
        private final List<Integer> limitLineColors;

        @NotNull
        private final List<Integer> limitValues;

        public SingleEntry(int i, @NotNull List<Integer> limitValues, int i2, @NotNull List<Integer> limitLineColors) {
            Intrinsics.checkNotNullParameter(limitValues, "limitValues");
            Intrinsics.checkNotNullParameter(limitLineColors, "limitLineColors");
            this.barValue = i;
            this.limitValues = limitValues;
            this.barColor = i2;
            this.limitLineColors = limitLineColors;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SingleEntry copy$default(SingleEntry singleEntry, int i, List list, int i2, List list2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = singleEntry.barValue;
            }
            if ((i3 & 2) != 0) {
                list = singleEntry.limitValues;
            }
            if ((i3 & 4) != 0) {
                i2 = singleEntry.barColor;
            }
            if ((i3 & 8) != 0) {
                list2 = singleEntry.limitLineColors;
            }
            return singleEntry.copy(i, list, i2, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getBarValue() {
            return this.barValue;
        }

        @NotNull
        public final List<Integer> component2() {
            return this.limitValues;
        }

        /* renamed from: component3, reason: from getter */
        public final int getBarColor() {
            return this.barColor;
        }

        @NotNull
        public final List<Integer> component4() {
            return this.limitLineColors;
        }

        @NotNull
        public final SingleEntry copy(int barValue, @NotNull List<Integer> limitValues, int barColor, @NotNull List<Integer> limitLineColors) {
            Intrinsics.checkNotNullParameter(limitValues, "limitValues");
            Intrinsics.checkNotNullParameter(limitLineColors, "limitLineColors");
            return new SingleEntry(barValue, limitValues, barColor, limitLineColors);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleEntry)) {
                return false;
            }
            SingleEntry singleEntry = (SingleEntry) other;
            return this.barValue == singleEntry.barValue && Intrinsics.areEqual(this.limitValues, singleEntry.limitValues) && this.barColor == singleEntry.barColor && Intrinsics.areEqual(this.limitLineColors, singleEntry.limitLineColors);
        }

        public final int getBarColor() {
            return this.barColor;
        }

        public final int getBarValue() {
            return this.barValue;
        }

        @NotNull
        public final List<Integer> getLimitLineColors() {
            return this.limitLineColors;
        }

        @NotNull
        public final List<Integer> getLimitValues() {
            return this.limitValues;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.barValue) * 31) + this.limitValues.hashCode()) * 31) + Integer.hashCode(this.barColor)) * 31) + this.limitLineColors.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleEntry(barValue=" + this.barValue + ", limitValues=" + this.limitValues + ", barColor=" + this.barColor + ", limitLineColors=" + this.limitLineColors + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$StepTrent;", "", "leftChartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;", "rightChartData", "rightMsgList", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$RightLineMsg;", "<init>", "(Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;Ljava/util/List;)V", "getLeftChartData", "()Lcom/heytap/health/core/widget/charts/customChart/WeekTrendLineChart$SingleChartData;", "getRightChartData", "getRightMsgList", "()Ljava/util/List;", "setRightMsgList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StepTrent {

        @NotNull
        private final SingleChartData leftChartData;

        @NotNull
        private final SingleChartData rightChartData;

        @NotNull
        private List<RightLineMsg> rightMsgList;

        public StepTrent(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgList) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgList, "rightMsgList");
            this.leftChartData = leftChartData;
            this.rightChartData = rightChartData;
            this.rightMsgList = rightMsgList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StepTrent copy$default(StepTrent stepTrent, SingleChartData singleChartData, SingleChartData singleChartData2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                singleChartData = stepTrent.leftChartData;
            }
            if ((i & 2) != 0) {
                singleChartData2 = stepTrent.rightChartData;
            }
            if ((i & 4) != 0) {
                list = stepTrent.rightMsgList;
            }
            return stepTrent.copy(singleChartData, singleChartData2, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SingleChartData getLeftChartData() {
            return this.leftChartData;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final SingleChartData getRightChartData() {
            return this.rightChartData;
        }

        @NotNull
        public final List<RightLineMsg> component3() {
            return this.rightMsgList;
        }

        @NotNull
        public final StepTrent copy(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgList) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgList, "rightMsgList");
            return new StepTrent(leftChartData, rightChartData, rightMsgList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepTrent)) {
                return false;
            }
            StepTrent stepTrent = (StepTrent) other;
            return Intrinsics.areEqual(this.leftChartData, stepTrent.leftChartData) && Intrinsics.areEqual(this.rightChartData, stepTrent.rightChartData) && Intrinsics.areEqual(this.rightMsgList, stepTrent.rightMsgList);
        }

        @NotNull
        public final SingleChartData getLeftChartData() {
            return this.leftChartData;
        }

        @NotNull
        public final SingleChartData getRightChartData() {
            return this.rightChartData;
        }

        @NotNull
        public final List<RightLineMsg> getRightMsgList() {
            return this.rightMsgList;
        }

        public int hashCode() {
            return (((this.leftChartData.hashCode() * 31) + this.rightChartData.hashCode()) * 31) + this.rightMsgList.hashCode();
        }

        public final void setRightMsgList(@NotNull List<RightLineMsg> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.rightMsgList = list;
        }

        @NotNull
        public String toString() {
            return "StepTrent(leftChartData=" + this.leftChartData + ", rightChartData=" + this.rightChartData + ", rightMsgList=" + this.rightMsgList + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrendLineChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepTrent = new StepTrent(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.drawCircle = true;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.filledPath = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
    }

    private final void adjustTextHeight(List<Integer> textHeightList, float pairHeight) {
        if (textHeightList.isEmpty()) {
            return;
        }
        if (textHeightList.size() <= 1) {
            textHeightList.set(0, Integer.valueOf(RangesKt.coerceAtLeast(textHeightList.get(0).intValue(), (int) (pairHeight / 2))));
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.abs(textHeightList.get(0).intValue() - textHeightList.get(1).intValue()), MathKt.roundToInt(dp(2.0f) + pairHeight));
        float f = pairHeight / 2;
        if (textHeightList.get(1).intValue() < f) {
            textHeightList.set(1, Integer.valueOf(MathKt.roundToInt(f)));
            textHeightList.set(0, Integer.valueOf(textHeightList.get(1).intValue() + iCoerceAtLeast));
        }
        if (textHeightList.get(0).intValue() - textHeightList.get(1).intValue() < iCoerceAtLeast) {
            textHeightList.set(0, Integer.valueOf(textHeightList.get(1).intValue() + iCoerceAtLeast));
        }
    }

    private final Pair<Integer, Integer> countYValue(SingleChartData chartData) {
        int iCoerceAtLeast = 0;
        int iCoerceAtMost = 0;
        for (SingleEntry singleEntry : chartData.getData()) {
            Integer num = (Integer) CollectionsKt.maxOrNull((Iterable) singleEntry.getLimitValues());
            if (num != null) {
                iCoerceAtLeast = RangesKt.coerceAtLeast(num.intValue(), RangesKt.coerceAtLeast(singleEntry.getBarValue(), iCoerceAtLeast));
            }
            Integer num2 = (Integer) CollectionsKt.maxOrNull((Iterable) singleEntry.getLimitValues());
            if (num2 != null) {
                iCoerceAtMost = RangesKt.coerceAtMost(num2.intValue(), RangesKt.coerceAtMost(singleEntry.getBarValue(), iCoerceAtMost));
            }
        }
        return new Pair<>(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtMost));
    }

    private final float dp(float dpValue) {
        return oth.a(getContext(), dpValue);
    }

    private final void drawBottomText(Canvas canvas, int textColor, String text, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(textColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(dp(10.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        this.paint.setColor(textColor);
        canvas.drawText(text, rectF.centerX(), bottom - this.paint.getFontMetrics().descent, this.paint);
    }

    private final void drawCubicFill(Canvas canvas, Drawable drawable, float left, float top, float right, float bottom) {
        this.filledPath.reset();
        this.filledPath.addPath(this.path);
        this.filledPath.lineTo(right, bottom);
        this.filledPath.lineTo(left, bottom);
        this.filledPath.close();
        int iSave = canvas.save();
        canvas.clipPath(this.filledPath);
        drawable.setBounds((int) left, (int) top, (int) right, (int) bottom);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    private final void drawLine(Canvas canvas, SingleChartData chartData, float left, float top, float right, float bottom, Drawable fillDrawable) {
        int i;
        float f;
        f2b.c(TAG, "left:" + left + "top:" + top + "right:" + right + "bottom:" + bottom);
        this.path.reset();
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(chartData.getColor());
        float f2 = 1.0f;
        this.paint.setStrokeWidth(dp(1.0f));
        canvas.drawLine(left, bottom, right, bottom, this.paint);
        int size = chartData.getData().size();
        float boundary = left + getBoundary();
        float boundary2 = ((right - getBoundary()) - boundary) / (size - 1);
        ArrayList<Point> arrayList = new ArrayList();
        int size2 = chartData.getData().size();
        int i2 = 0;
        while (i2 < size2) {
            SingleEntry singleEntry = chartData.getData().get(i2);
            this.paint.setColor(singleEntry.getBarColor());
            float f3 = (i2 * boundary2) + boundary;
            float barValue = bottom - (this.phaseY * singleEntry.getBarValue());
            if (!this.drawRightLine && i2 != chartData.getData().size() - 1) {
                int i3 = 0;
                for (Object obj : singleEntry.getLimitValues()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue > 0) {
                        this.paint.setColor(singleEntry.getLimitLineColors().get(i3).intValue());
                        this.paint.setStrokeWidth(dp(f2));
                        float animatedTopByHeight = AnimatorUtil.INSTANCE.getAnimatedTopByHeight(this.phaseY, iIntValue, bottom);
                        f = barValue;
                        i = i2;
                        canvas.drawLine(f3, animatedTopByHeight, f3 + boundary2, animatedTopByHeight, this.paint);
                    } else {
                        i = i2;
                        f = barValue;
                    }
                    barValue = f;
                    i2 = i;
                    i3 = i4;
                    f2 = 1.0f;
                }
            }
            int i5 = i2;
            float f4 = barValue;
            if (f4 < bottom) {
                arrayList.add(new Point(f3, f4, singleEntry.getBarColor()));
            }
            i2 = i5 + 1;
            f2 = 1.0f;
        }
        if (arrayList.size() > 1) {
            float x = ((Point) arrayList.get(0)).getX();
            float x2 = ((Point) arrayList.get(arrayList.size() - 1)).getX();
            for (Point point : arrayList) {
                if (this.path.isEmpty()) {
                    this.path.moveTo(point.getX(), point.getY());
                } else {
                    this.path.lineTo(point.getX(), point.getY());
                }
            }
            if (fillDrawable != null) {
                drawCubicFill(canvas, fillDrawable, x, top, x2, bottom);
            }
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(getLineWidth());
            canvas.drawPath(this.path, this.paint);
            if (this.drawCircle && arrayList.size() > 2) {
                this.paint.setStyle(Paint.Style.FILL);
                int size3 = arrayList.size() - 1;
                for (int i6 = 1; i6 < size3; i6++) {
                    Point point2 = (Point) arrayList.get(i6);
                    this.paint.setColor(getContext().getColor(R$color.lib_base_white));
                    canvas.drawCircle(point2.getX(), point2.getY(), getRadius() + 2, this.paint);
                    this.paint.setColor(point2.getColor());
                    canvas.drawCircle(point2.getX(), point2.getY(), getRadius(), this.paint);
                }
            }
        } else if (arrayList.size() == 1) {
            this.paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(((Point) arrayList.get(0)).getX(), ((Point) arrayList.get(0)).getY(), getRadius(), this.paint);
        }
        this.path.reset();
    }

    private final void drawRightLine(Canvas canvas, int yMax, int yMin, float left, float top, float right, float bottom) {
        f2b.c(TAG, "drawRightLine:" + this.drawRightLine + ",rightText:" + this.stepTrent.getRightMsgList());
        if (this.drawRightLine) {
            f2b.c(TAG, "rightMsgList:" + this.stepTrent.getRightMsgList());
            int i = 0;
            for (Object obj : this.stepTrent.getRightMsgList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RightLineMsg rightLineMsg = (RightLineMsg) obj;
                this.paint.setStrokeWidth(dp(1.0f));
                this.paint.setColor(rightLineMsg.getValueColor());
                f2b.c(TAG, "bottom:" + bottom + ",rightMsg.value:" + rightLineMsg.getValue() + ",yMax:" + yMax);
                float animatedTopByHeight = AnimatorUtil.INSTANCE.getAnimatedTopByHeight(this.phaseY, ((((float) rightLineMsg.getValue()) - ((float) yMin)) / ((float) (yMax - yMin))) * (bottom - top), bottom);
                StringBuilder sb = new StringBuilder();
                sb.append("final lineHeight:");
                sb.append(animatedTopByHeight);
                sb.append(",top:");
                sb.append(top);
                f2b.c(TAG, sb.toString());
                canvas.drawLine(left, animatedTopByHeight, right, animatedTopByHeight, this.paint);
                i = i2;
            }
        }
    }

    private final void drawRightText(Canvas canvas, int yMax, int yMin, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(dp(14.0f));
        this.paint.setTextAlign(Paint.Align.RIGHT);
        float fDp = dp(2.0f);
        ArrayList arrayList = new ArrayList();
        StepTrent stepTrent = this.stepTrent;
        stepTrent.setRightMsgList(CollectionsKt.sortedWith(stepTrent.getRightMsgList(), new Comparator() { // from class: com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart$drawRightText$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WeekTrendLineChart.RightLineMsg) t2).getValue()), Integer.valueOf(((WeekTrendLineChart.RightLineMsg) t).getValue()));
            }
        }));
        Iterator<T> it = this.stepTrent.getRightMsgList().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) (((((RightLineMsg) it.next()).getValue() - yMin) / (yMax - yMin)) * (bottom - top))));
        }
        float rightTextPairHeight = getRightTextPairHeight();
        adjustTextHeight(arrayList, rightTextPairHeight);
        int i = 0;
        float f = 0.0f;
        for (Object obj : CollectionsKt.distinct(this.stepTrent.getRightMsgList())) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RightLineMsg rightLineMsg = (RightLineMsg) obj;
            if (rightLineMsg.getValue() > 0) {
                this.paint.setColor(rightLineMsg.getValueColor());
                float fFloatValue = (bottom - arrayList.get(i).floatValue()) + (rightTextPairHeight / 2);
                if (fFloatValue < rightTextPairHeight && f == 0.0f) {
                    fFloatValue = rightTextPairHeight;
                }
                float f2 = fFloatValue - rightTextPairHeight;
                if (f2 < 0.0f && f == 0.0f) {
                    fFloatValue = rightTextPairHeight + 0.0f;
                    f2 = 0.0f;
                }
                if (f2 < f - fDp) {
                    fFloatValue = f + fDp + rightTextPairHeight;
                }
                f2b.o(TAG, "drawRightText rightMsg:" + rightLineMsg + ",textBottom:" + fFloatValue);
                float animatedTop = AnimatorUtil.INSTANCE.getAnimatedTop(this.phaseY, fFloatValue, bottom);
                f2b.o(TAG, "drawRightText after animated textBottom:" + animatedTop + ",phaseY:" + this.phaseY);
                drawRightTextPair(canvas, left, top, right, animatedTop, rightLineMsg.getDrawValueStr(), rightLineMsg.getTextMsg());
                f = animatedTop;
            }
            i = i2;
        }
    }

    private final void drawRightTextPair(Canvas canvas, float left, float top, float right, float bottom, String number, String text) {
        this.paint.setTextSize(dp(14.0f));
        float f = bottom - (this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top);
        float f2 = bottom - this.paint.getFontMetrics().descent;
        new RectF(left, top, right, bottom);
        f2b.o(TAG, "drawRightTextPair number:" + f2 + ",bottom:" + bottom);
        canvas.drawText(number, right, f2, this.paint);
        this.paint.setTextSize(dp(8.0f));
        float f3 = f - this.paint.getFontMetrics().descent;
        new RectF(left, top, right, f);
        f2b.o(TAG, "drawRightTextPair text:" + f3 + ",bottom:" + bottom);
        canvas.drawText(text, right, f3, this.paint);
    }

    private final float getRightNumberHeight() {
        this.paint.setTextSize(dp(14.0f));
        return this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
    }

    private final float getRightTextHeight() {
        List<RightLineMsg> rightMsgList = this.stepTrent.getRightMsgList();
        if ((rightMsgList instanceof Collection) && rightMsgList.isEmpty()) {
            return 0.0f;
        }
        Iterator<T> it = rightMsgList.iterator();
        while (it.hasNext()) {
            if (!StringsKt.isBlank(((RightLineMsg) it.next()).getTextMsg())) {
                this.paint.setTextSize(dp(8.0f));
                return this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
            }
        }
        return 0.0f;
    }

    private final float getRightTextPairHeight() {
        return getRightNumberHeight() + getRightTextHeight();
    }

    private final boolean judgeTrentValid() {
        List<SingleEntry> data;
        List<RightLineMsg> rightMsgList;
        List<SingleEntry> data2 = this.stepTrent.getLeftChartData().getData();
        return (data2 == null || data2.isEmpty() || (data = this.stepTrent.getRightChartData().getData()) == null || data.isEmpty() || (rightMsgList = this.stepTrent.getRightMsgList()) == null || rightMsgList.isEmpty()) ? false : true;
    }

    private final Pair<SingleChartData, SingleChartData> transferData(float chartHeight, int yMax, int yMin) {
        return TuplesKt.to(transferSingleData(this.stepTrent.getLeftChartData(), yMax, yMin, chartHeight), transferSingleData(this.stepTrent.getRightChartData(), yMax, yMin, chartHeight));
    }

    private final SingleChartData transferSingleData(SingleChartData chartData, int yMax, int yMin, float chartHeight) {
        String chartTitle = chartData.getChartTitle();
        int color = chartData.getColor();
        List<SingleEntry> data = chartData.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        for (SingleEntry singleEntry : data) {
            float f = yMax - yMin;
            int barValue = (int) (((singleEntry.getBarValue() - yMin) / f) * chartHeight);
            List<Integer> limitValues = singleEntry.getLimitValues();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(limitValues, 10));
            Iterator<T> it = limitValues.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf((int) (((((Number) it.next()).intValue() - yMin) / f) * chartHeight)));
            }
            arrayList.add(new SingleEntry(barValue, CollectionsKt.toMutableList((Collection) arrayList2), singleEntry.getBarColor(), singleEntry.getLimitLineColors()));
        }
        return new SingleChartData(chartTitle, color, arrayList);
    }

    public final void animateY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(466L);
        objectAnimatorOfFloat.start();
    }

    public final float getBottomOffset() {
        return dp(18.0f);
    }

    public final float getBoundary() {
        return dp(2.0f);
    }

    public final float getCenterSpace() {
        return dp(6.0f);
    }

    public final boolean getDrawCircle() {
        return this.drawCircle;
    }

    public final boolean getDrawRightLine() {
        return this.drawRightLine;
    }

    @Nullable
    public final Drawable getFillLeftDrawable() {
        return this.fillLeftDrawable;
    }

    @Nullable
    public final Drawable getFillRightDrawable() {
        return this.fillRightDrawable;
    }

    public final float getLeftOffset() {
        return dp(16.0f);
    }

    public final float getLineWidth() {
        return dp(2.0f);
    }

    public final float getPhaseY() {
        return this.phaseY;
    }

    public final float getRadius() {
        return dp(2.0f);
    }

    public final float getRightOffset() {
        return dp(62.0f);
    }

    public final float getRightTextEndOffset() {
        return dp(16.0f);
    }

    @NotNull
    public final StepTrent getStepTrent() {
        return this.stepTrent;
    }

    public final float getTopOffset() {
        return dp(2.0f);
    }

    public final int getYMax() {
        return this.yMax;
    }

    public final int getYMin() {
        return this.yMin;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        f2b.o(TAG, "onDraw() canvas: w=" + canvas.getWidth() + "; h=" + canvas.getHeight() + "; view:  w=" + getMeasuredWidth() + "; h=" + getMeasuredHeight() + ";}");
        this.path.reset();
        float f = (float) 2;
        float measuredWidth = (((((float) getMeasuredWidth()) - getLeftOffset()) - getRightOffset()) / f) + getLeftOffset();
        float topOffset = getTopOffset();
        float measuredHeight = ((float) getMeasuredHeight()) - getBottomOffset();
        float leftOffset = getLeftOffset();
        float centerSpace = measuredWidth - (getCenterSpace() / f);
        float centerSpace2 = (getCenterSpace() / f) + measuredWidth;
        float measuredWidth2 = ((float) getMeasuredWidth()) - getRightOffset();
        if (judgeTrentValid()) {
            Pair<Integer, Integer> pairCountYValue = countYValue(this.stepTrent.getLeftChartData());
            Pair<Integer, Integer> pairCountYValue2 = countYValue(this.stepTrent.getRightChartData());
            this.yMax = RangesKt.coerceAtLeast(pairCountYValue.getFirst().intValue(), pairCountYValue2.getFirst().intValue());
            int iCoerceAtMost = RangesKt.coerceAtMost(pairCountYValue.getSecond().intValue(), pairCountYValue2.getSecond().intValue());
            this.yMin = iCoerceAtMost;
            f2b.o(TAG, "final YMax:" + this.yMax + ",YMin:" + iCoerceAtMost);
            int i = ((this.yMax / 5) * 5) + 5;
            this.yMax = i;
            Pair<SingleChartData, SingleChartData> pairTransferData = transferData(measuredHeight - topOffset, i, this.yMin);
            SingleChartData singleChartDataComponent1 = pairTransferData.component1();
            SingleChartData singleChartDataComponent2 = pairTransferData.component2();
            drawRightLine(canvas, this.yMax, this.yMin, leftOffset, topOffset, measuredWidth2, measuredHeight);
            drawLine(canvas, singleChartDataComponent1, leftOffset, topOffset, centerSpace, measuredHeight, this.fillLeftDrawable);
            String chartTitle = this.stepTrent.getLeftChartData().getChartTitle();
            String chartTitle2 = this.stepTrent.getRightChartData().getChartTitle();
            drawBottomText(canvas, this.stepTrent.getLeftChartData().getColor(), chartTitle, leftOffset, measuredHeight, centerSpace, getMeasuredHeight());
            drawLine(canvas, singleChartDataComponent2, centerSpace2, topOffset, measuredWidth2, measuredHeight, this.fillRightDrawable);
            drawBottomText(canvas, this.stepTrent.getRightChartData().getColor(), chartTitle2, centerSpace2, measuredHeight, measuredWidth2, getMeasuredHeight());
            drawRightText(canvas, this.yMax, this.yMin, measuredWidth2, topOffset, getMeasuredWidth() - getRightTextEndOffset(), measuredHeight);
        }
    }

    public final void refreshData(@NotNull StepTrent stepTrent, boolean drawRightLine) {
        Intrinsics.checkNotNullParameter(stepTrent, "stepTrent");
        this.stepTrent = stepTrent;
        this.drawRightLine = drawRightLine;
        invalidate();
    }

    public final void setDrawCircle(boolean z) {
        this.drawCircle = z;
    }

    public final void setDrawRightLine(boolean z) {
        this.drawRightLine = z;
    }

    public final void setFillLeftDrawable(@Nullable Drawable drawable) {
        this.fillLeftDrawable = drawable;
    }

    public final void setFillRightDrawable(@Nullable Drawable drawable) {
        this.fillRightDrawable = drawable;
    }

    public final void setPhaseY(float phaseY) {
        this.phaseY = phaseY;
        invalidate();
    }

    public final void setStepTrent(@NotNull StepTrent stepTrent) {
        Intrinsics.checkNotNullParameter(stepTrent, "<set-?>");
        this.stepTrent = stepTrent;
    }

    public final void setYMax(int i) {
        this.yMax = i;
    }

    public final void setYMin(int i) {
        this.yMin = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrendLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepTrent = new StepTrent(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.drawCircle = true;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.filledPath = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrendLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepTrent = new StepTrent(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.drawCircle = true;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.filledPath = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
    }
}
