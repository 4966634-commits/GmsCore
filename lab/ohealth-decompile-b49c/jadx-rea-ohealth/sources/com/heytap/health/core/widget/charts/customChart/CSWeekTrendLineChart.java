package com.heytap.health.core.widget.charts.customChart;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 U2\u00020\u0001:\u0006UVWXYZB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0014J\u0016\u0010<\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010=\u001a\u00020\u001dH\u0002J@\u0010>\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u001dH\u0002J0\u0010F\u001a\u0002092\u0006\u0010C\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010:\u001a\u00020;H\u0002J@\u0010\u001c\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010%\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u0013H\u0002J8\u0010G\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010H\u001a\u00020I2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u0013H\u0002J8\u0010J\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010K\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u0013H\u0002J8\u0010L\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020\u00132\u0006\u0010H\u001a\u00020IH\u0002J,\u0010M\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0N2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0002J(\u0010P\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010%\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u0013H\u0002J\b\u0010Q\u001a\u00020\nH\u0002J\u0006\u0010R\u001a\u000209J\u000e\u0010S\u001a\u0002092\u0006\u00101\u001a\u00020\u0013J\u0006\u0010T\u001a\u00020\u0013R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\n07X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "circleColor", "chartLineColor", "rightTextColor", "bottomTextColor", "trendLineData", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$TrendLineData;", "bottomOffset", "", "rightOffset", "leftOffset", "topOffset", "boundary", "lineWidth", "centerSpace", "chartLineWidth", "radius", "drawRightLine", "", "getDrawRightLine", "()Z", "setDrawRightLine", "(Z)V", "drawCircle", "getDrawCircle", "setDrawCircle", "yMax", "getYMax", "()I", "setYMax", "(I)V", "yMin", "getYMin", "setYMin", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "phaseY", "mDashPathEffect", "Landroid/graphics/DashPathEffect;", "mLineBuffer", "", "bgColorList", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshData", "judgeTrentValid", "drawLine", "chartData", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "isRightPart", "drawDashLine", "drawBottomText", "text", "", "drawBg", "color", "drawRightTextPair", "transferData", "Lkotlin/Pair;", "chartHeight", "transferSingleData", "countYMax", "animateY", "setPhaseY", "getPhaseY", "Companion", "TrendLineData", "RightLineMsg", "SingleChartData", "SingleEntry", "Point", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSWeekTrendLineChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSWeekTrendLineChart.kt\ncom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1869#2,2:426\n1878#2,3:428\n1563#2:431\n1634#2,2:432\n1563#2:434\n1634#2,3:435\n1636#2:438\n*S KotlinDebug\n*F\n+ 1 CSWeekTrendLineChart.kt\ncom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart\n*L\n217#1:426,2\n282#1:428,3\n367#1:431\n367#1:432,2\n370#1:434\n370#1:435,3\n367#1:438\n*E\n"})
/* loaded from: classes10.dex */
public final class CSWeekTrendLineChart extends View {

    @NotNull
    public static final String TAG = "CSWeekTrendLineChart";

    @NotNull
    private final List<Integer> bgColorList;
    private final float bottomOffset;
    private final int bottomTextColor;
    private final float boundary;
    private float centerSpace;
    private final int chartLineColor;
    private final float chartLineWidth;
    private final int circleColor;
    private boolean drawCircle;
    private boolean drawRightLine;
    private final float leftOffset;
    private final float lineWidth;

    @NotNull
    private final DashPathEffect mDashPathEffect;

    @NotNull
    private final float[] mLineBuffer;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;
    private float phaseY;
    private final float radius;
    private final float rightOffset;
    private final int rightTextColor;
    private final float topOffset;

    @NotNull
    private TrendLineData trendLineData;
    private int yMax;
    private int yMin;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$Point;", "", "x", "", "y", "color", "", "<init>", "(FFI)V", "getX", "()F", "getY", "getColor", "()I", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;", "", "chartTitle", "", "color", "", "data", "", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleEntry;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getChartTitle", "()Ljava/lang/String;", "getColor", "()I", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleEntry;", "", "barValue", "", "limitValues", "", "barColor", "limitLineColors", "", "<init>", "(ILjava/util/List;ILjava/util/List;)V", "getBarValue", "()I", "setBarValue", "(I)V", "getLimitValues", "()Ljava/util/List;", "getBarColor", "getLimitLineColors", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SingleEntry {
        private final int barColor;
        private int barValue;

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

        public final void setBarValue(int i) {
            this.barValue = i;
        }

        @NotNull
        public String toString() {
            return "SingleEntry(barValue=" + this.barValue + ", limitValues=" + this.limitValues + ", barColor=" + this.barColor + ", limitLineColors=" + this.limitLineColors + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$TrendLineData;", "", "leftChartData", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;", "rightChartData", "rightMsgList", "", "Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$RightLineMsg;", "<init>", "(Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;Ljava/util/List;)V", "getLeftChartData", "()Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$SingleChartData;", "getRightChartData", "getRightMsgList", "()Ljava/util/List;", "setRightMsgList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrendLineData {

        @NotNull
        private final SingleChartData leftChartData;

        @NotNull
        private final SingleChartData rightChartData;

        @NotNull
        private List<RightLineMsg> rightMsgList;

        public TrendLineData(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgList) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgList, "rightMsgList");
            this.leftChartData = leftChartData;
            this.rightChartData = rightChartData;
            this.rightMsgList = rightMsgList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrendLineData copy$default(TrendLineData trendLineData, SingleChartData singleChartData, SingleChartData singleChartData2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                singleChartData = trendLineData.leftChartData;
            }
            if ((i & 2) != 0) {
                singleChartData2 = trendLineData.rightChartData;
            }
            if ((i & 4) != 0) {
                list = trendLineData.rightMsgList;
            }
            return trendLineData.copy(singleChartData, singleChartData2, list);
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
        public final TrendLineData copy(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgList) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgList, "rightMsgList");
            return new TrendLineData(leftChartData, rightChartData, rightMsgList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrendLineData)) {
                return false;
            }
            TrendLineData trendLineData = (TrendLineData) other;
            return Intrinsics.areEqual(this.leftChartData, trendLineData.leftChartData) && Intrinsics.areEqual(this.rightChartData, trendLineData.rightChartData) && Intrinsics.areEqual(this.rightMsgList, trendLineData.rightMsgList);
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
            return "TrendLineData(leftChartData=" + this.leftChartData + ", rightChartData=" + this.rightChartData + ", rightMsgList=" + this.rightMsgList + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSWeekTrendLineChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.circleColor = getContext().getColor(R$color.lib_base_white);
        this.chartLineColor = getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i = com.heytap.health.lib_chart.R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i);
        this.bottomTextColor = getContext().getColor(i);
        this.trendLineData = new TrendLineData(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(2.0f);
        this.boundary = UIExtensionKt.getPx(2.0f);
        this.lineWidth = UIExtensionKt.getPx(2.0f);
        this.centerSpace = UIExtensionKt.getPx(6.0f);
        this.chartLineWidth = 1.0f;
        this.radius = UIExtensionKt.getPx(2.0f);
        this.drawCircle = true;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mLineBuffer = new float[28];
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.bgColorList = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.parseColor("#14FF6738")), Integer.valueOf(Color.parseColor("#14FFC30E")), Integer.valueOf(Color.parseColor("#141ECDCD"))});
    }

    private final int countYMax() {
        return 7;
    }

    private final void drawBg(Canvas canvas, int color, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(color);
        RectF rectF = new RectF(left, top, right, bottom);
        this.paint.setColor(color);
        canvas.drawRect(rectF, this.paint);
    }

    private final void drawBottomText(Canvas canvas, String text, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.bottomTextColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(UIExtensionKt.getPx(10.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        canvas.drawText(text, rectF.centerX(), bottom - this.paint.getFontMetrics().descent, this.paint);
    }

    private final void drawDashLine(float right, float left, float bottom, float top, Canvas canvas) {
        this.paint.setStrokeWidth(this.chartLineWidth);
        this.paint.setPathEffect(this.mDashPathEffect);
        this.paint.setColor(this.chartLineColor);
        float f = (right - left) / 6;
        for (int i = 0; i < 7; i++) {
            float[] fArr = this.mLineBuffer;
            int i2 = i * 4;
            float f2 = (i * f) + left;
            fArr[i2] = f2;
            fArr[i2 + 1] = bottom;
            fArr[i2 + 2] = f2;
            fArr[i2 + 3] = top;
        }
        canvas.drawLines(this.mLineBuffer, this.paint);
        this.paint.setPathEffect(null);
    }

    private final void drawLine(Canvas canvas, SingleChartData chartData, float left, float top, float right, float bottom, boolean isRightPart) {
        f2b.c(TAG, "left:" + left + "top:" + top + "right:" + right + "bottom:" + bottom);
        this.path.reset();
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.chartLineColor);
        this.paint.setStrokeWidth(this.chartLineWidth);
        canvas.drawLine(left, top, isRightPart ? getWidth() : right, top, this.paint);
        canvas.drawLine(left, bottom, isRightPart ? getWidth() : right, bottom, this.paint);
        int size = chartData.getData().size();
        float f = this.boundary;
        float f2 = left + f;
        float f3 = ((right - f) - f2) / (size - 1);
        ArrayList<Point> arrayList = new ArrayList();
        int size2 = chartData.getData().size();
        for (int i = 0; i < size2; i++) {
            SingleEntry singleEntry = chartData.getData().get(i);
            this.paint.setColor(singleEntry.getBarColor());
            float f4 = (i * f3) + f2;
            float barValue = bottom - (this.phaseY * singleEntry.getBarValue());
            if (singleEntry.getBarValue() > 0) {
                arrayList.add(new Point(f4, barValue, singleEntry.getBarColor()));
            }
        }
        if (arrayList.size() > 1) {
            for (Point point : arrayList) {
                if (point.getY() > 0.0f) {
                    if (this.path.isEmpty()) {
                        this.path.moveTo(point.getX(), point.getY());
                    } else {
                        this.path.lineTo(point.getX(), point.getY());
                    }
                }
            }
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.lineWidth);
            canvas.drawPath(this.path, this.paint);
            if (this.drawCircle && !arrayList.isEmpty()) {
                this.paint.setStyle(Paint.Style.FILL);
                int size3 = arrayList.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Point point2 = (Point) arrayList.get(i2);
                    this.paint.setColor(this.circleColor);
                    canvas.drawCircle(point2.getX(), point2.getY(), this.radius + 2, this.paint);
                    this.paint.setColor(point2.getColor());
                    canvas.drawCircle(point2.getX(), point2.getY(), this.radius, this.paint);
                }
            }
        } else if (arrayList.size() == 1) {
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(((Point) arrayList.get(0)).getColor());
            canvas.drawCircle(((Point) arrayList.get(0)).getX(), ((Point) arrayList.get(0)).getY(), this.radius, this.paint);
        }
        this.path.reset();
    }

    private final void drawRightLine(Canvas canvas, int yMax, int yMin, float left, float top, float right, float bottom) {
        f2b.c(TAG, "drawRightLine:" + this.drawRightLine + ",rightText:" + this.trendLineData.getRightMsgList());
        if (this.drawRightLine) {
            f2b.c(TAG, "rightMsgList:" + this.trendLineData.getRightMsgList());
            int i = 0;
            for (Object obj : this.trendLineData.getRightMsgList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RightLineMsg rightLineMsg = (RightLineMsg) obj;
                this.paint.setStrokeWidth(UIExtensionKt.getPx(1.0f));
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

    private final void drawRightTextPair(Canvas canvas, float left, float top, float right, float bottom, String text) {
        this.paint.setTextSize(UIExtensionKt.getPx(10.0f));
        RectF rectF = new RectF(left, top, right, bottom);
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        canvas.drawText(text, right, rectF.centerY() + (Math.abs(fontMetrics.descent + fontMetrics.ascent) / 2), this.paint);
    }

    private final boolean judgeTrentValid() {
        return (this.trendLineData.getLeftChartData().getData().isEmpty() || this.trendLineData.getRightChartData().getData().isEmpty()) ? false : true;
    }

    private final Pair<SingleChartData, SingleChartData> transferData(float chartHeight, int yMax, int yMin) {
        return TuplesKt.to(transferSingleData(this.trendLineData.getLeftChartData(), yMax, yMin, chartHeight), transferSingleData(this.trendLineData.getRightChartData(), yMax, yMin, chartHeight));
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

    public final boolean getDrawCircle() {
        return this.drawCircle;
    }

    public final boolean getDrawRightLine() {
        return this.drawRightLine;
    }

    public final float getPhaseY() {
        return this.phaseY;
    }

    public final int getYMax() {
        return this.yMax;
    }

    public final int getYMin() {
        return this.yMin;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        this.path.reset();
        float width = getWidth();
        float f = this.leftOffset;
        float f2 = 2;
        float f3 = (((width - f) - this.rightOffset) / f2) + f;
        float f4 = this.topOffset;
        float height = getHeight() - this.bottomOffset;
        float f5 = this.leftOffset;
        float f6 = this.centerSpace;
        float f7 = f3 - (f6 / f2);
        float f8 = f3 + (f6 / f2);
        float width2 = getWidth() - this.rightOffset;
        float height2 = ((getHeight() - this.topOffset) - this.bottomOffset) / 3;
        if (judgeTrentValid()) {
            float f9 = this.topOffset;
            float f10 = f9 + height2;
            int i = 0;
            float f11 = f9;
            while (i < 3) {
                float f12 = f5;
                Canvas canvas3 = canvas2;
                float f13 = f7;
                float f14 = f10;
                drawBg(canvas3, this.bgColorList.get(i).intValue(), f12, f11, f13, f14);
                float f15 = width2;
                drawBg(canvas, this.bgColorList.get(i).intValue(), f8, f11, f15, f14);
                if (this.trendLineData.getRightMsgList().size() == 3) {
                    this.paint.setStyle(Paint.Style.FILL);
                    this.paint.setStrokeWidth(2.0f);
                    this.paint.setTextAlign(Paint.Align.RIGHT);
                    this.paint.setColor(this.rightTextColor);
                    float f16 = f11;
                    drawRightTextPair(canvas, f15, f16, getWidth(), f14, this.trendLineData.getRightMsgList().get(i).getTextMsg());
                    f11 = f16;
                    f14 = f14;
                    f15 = f15;
                }
                f11 += height2;
                f10 = f14 + height2;
                i++;
                width2 = f15;
                f5 = f12;
                f7 = f13;
                canvas2 = canvas;
            }
            float f17 = f5;
            float f18 = f7;
            float f19 = width2;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(countYMax(), countYMax()), 1);
            this.yMax = iCoerceAtLeast;
            f2b.o(TAG, "final YMax:" + iCoerceAtLeast + ",YMin:" + this.yMin);
            Pair<SingleChartData, SingleChartData> pairTransferData = transferData(height - f4, this.yMax, this.yMin);
            SingleChartData singleChartDataComponent1 = pairTransferData.component1();
            SingleChartData singleChartDataComponent2 = pairTransferData.component2();
            drawRightLine(canvas, this.yMax, this.yMin, f17, f4, f19, height);
            drawDashLine(f18, f17, height, f4, canvas);
            drawDashLine(f19, f8, height, f4, canvas);
            drawLine(canvas, singleChartDataComponent1, f17, f4, f18, height, false);
            drawLine(canvas, singleChartDataComponent2, f8, f4, f19, height, true);
            drawBottomText(canvas, this.trendLineData.getLeftChartData().getChartTitle(), f17, height, f18, getHeight());
            drawBottomText(canvas, this.trendLineData.getRightChartData().getChartTitle(), f8, height, f19, getHeight());
        }
    }

    public final void refreshData(@NotNull TrendLineData trendLineData, boolean drawRightLine) {
        Intrinsics.checkNotNullParameter(trendLineData, "trendLineData");
        this.trendLineData = trendLineData;
        this.drawRightLine = drawRightLine;
        invalidate();
        animateY();
    }

    public final void setDrawCircle(boolean z) {
        this.drawCircle = z;
    }

    public final void setDrawRightLine(boolean z) {
        this.drawRightLine = z;
    }

    public final void setPhaseY(float phaseY) {
        this.phaseY = phaseY;
        invalidate();
    }

    public final void setYMax(int i) {
        this.yMax = i;
    }

    public final void setYMin(int i) {
        this.yMin = i;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/CSWeekTrendLineChart$RightLineMsg;", "", "textMsg", "", "value", "", "drawValueStr", "valueColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTextMsg", "()Ljava/lang/String;", "getValue", "()I", "getDrawValueStr", "getValueColor", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        public /* synthetic */ RightLineMsg(String str, int i, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? ViewCompat.MEASURED_STATE_MASK : i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSWeekTrendLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.circleColor = getContext().getColor(R$color.lib_base_white);
        this.chartLineColor = getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i = com.heytap.health.lib_chart.R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i);
        this.bottomTextColor = getContext().getColor(i);
        this.trendLineData = new TrendLineData(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(2.0f);
        this.boundary = UIExtensionKt.getPx(2.0f);
        this.lineWidth = UIExtensionKt.getPx(2.0f);
        this.centerSpace = UIExtensionKt.getPx(6.0f);
        this.chartLineWidth = 1.0f;
        this.radius = UIExtensionKt.getPx(2.0f);
        this.drawCircle = true;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mLineBuffer = new float[28];
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.bgColorList = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.parseColor("#14FF6738")), Integer.valueOf(Color.parseColor("#14FFC30E")), Integer.valueOf(Color.parseColor("#141ECDCD"))});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSWeekTrendLineChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.circleColor = getContext().getColor(R$color.lib_base_white);
        this.chartLineColor = getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i2);
        this.bottomTextColor = getContext().getColor(i2);
        this.trendLineData = new TrendLineData(new SingleChartData("", 0, CollectionsKt.emptyList()), new SingleChartData("", 0, CollectionsKt.emptyList()), CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(2.0f);
        this.boundary = UIExtensionKt.getPx(2.0f);
        this.lineWidth = UIExtensionKt.getPx(2.0f);
        this.centerSpace = UIExtensionKt.getPx(6.0f);
        this.chartLineWidth = 1.0f;
        this.radius = UIExtensionKt.getPx(2.0f);
        this.drawCircle = true;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mLineBuffer = new float[28];
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.bgColorList = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.parseColor("#14FF6738")), Integer.valueOf(Color.parseColor("#14FFC30E")), Integer.valueOf(Color.parseColor("#141ECDCD"))});
    }
}
