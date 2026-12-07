package com.heytap.health.core.widget.charts.customChart;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.customChart.WeekMultiTrentChart;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.jf8;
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

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 d2\u00020\u0001:\u0005defghB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0014J\u0016\u0010C\u001a\u00020@2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00109\u001a\u00020:J\b\u0010D\u001a\u00020:H\u0002J8\u0010E\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002J8\u00109\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002J@\u0010L\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020O2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002J8\u0010P\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002J\u001e\u0010Q\u001a\u00020@2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0S2\u0006\u0010T\u001a\u00020\rH\u0002J@\u0010U\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r2\u0006\u0010V\u001a\u00020O2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010W\u001a\u00020\rH\u0002J\b\u0010X\u001a\u00020\rH\u0002J\b\u0010Y\u001a\u00020\rH\u0002J$\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G0[2\u0006\u0010\\\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002J \u0010]\u001a\u00020G2\u0006\u0010F\u001a\u00020G2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\rH\u0002J\u0010\u0010^\u001a\u00020\n2\u0006\u0010F\u001a\u00020GH\u0002J\u0010\u0010_\u001a\u00020\r2\u0006\u0010`\u001a\u00020\rH\u0002J\u0006\u0010a\u001a\u00020@J\u000e\u0010b\u001a\u00020@2\u0006\u0010\u001c\u001a\u00020\rJ\u0006\u0010c\u001a\u00020\rR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010&R\u001a\u0010*\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010&R\u001a\u0010-\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010&R\u001a\u00100\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010&R\u001a\u00103\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u0010&R\u001a\u00106\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u0010&R\u001a\u00109\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006i"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "density", "", "getDensity", "()F", "yMax", "getYMax", "()I", "setYMax", "(I)V", "yMin", "getYMin", "setYMin", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "phaseY", "stepTrent", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$StepTrent;", "getStepTrent", "()Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$StepTrent;", "setStepTrent", "(Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$StepTrent;)V", "bottomOffset", "getBottomOffset", "setBottomOffset", "(F)V", "rightOffset", "getRightOffset", "setRightOffset", "leftOffset", "getLeftOffset", "setLeftOffset", "topOffset", "getTopOffset", "setTopOffset", "boundary", "getBoundary", "setBoundary", "barSpacePercent", "getBarSpacePercent", "setBarSpacePercent", "centerSpace", "getCenterSpace", "setCenterSpace", "drawRightLine", "", "getDrawRightLine", "()Z", "setDrawRightLine", "(Z)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshData", "judgeTrentValid", "drawBarChart", "chartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawBottomText", "textColor", "text", "", "drawRightText", "adjustTextHeight", "textHeightList", "", "pairHeight", "drawRightTextPair", "number", "getRightTextPairHeight", "getRightTextHeight", "getRightNumberHeight", "transferData", "Lkotlin/Pair;", "chartHeight", "transferSingleData", "countYMax", "dp", "dpValue", "animateY", "setPhaseY", "getPhaseY", "Companion", "StepTrent", "RightLineMsg", "SingleChartData", "SingleEntry", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekMultiTrentChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekMultiTrentChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n1878#2,3:447\n1878#2,3:450\n1068#2:453\n1869#2,2:454\n1878#2,3:456\n2746#2,3:459\n1563#2:462\n1634#2,2:463\n1563#2:465\n1634#2,2:466\n1563#2:468\n1634#2,3:469\n1636#2:472\n1636#2:473\n1869#2:474\n1869#2,2:475\n1870#2:477\n*S KotlinDebug\n*F\n+ 1 WeekMultiTrentChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart\n*L\n145#1:447,3\n220#1:450,3\n263#1:453\n264#1:454,2\n271#1:456,3\n352#1:459,3\n378#1:462\n378#1:463,2\n379#1:465\n379#1:466,2\n382#1:468\n382#1:469,3\n379#1:472\n378#1:473\n394#1:474\n395#1:475,2\n394#1:477\n*E\n"})
/* loaded from: classes10.dex */
public final class WeekMultiTrentChart extends View {
    private float barSpacePercent;
    private float bottomOffset;
    private float boundary;
    private float centerSpace;
    private final float density;
    private boolean drawRightLine;
    private float leftOffset;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;
    private float phaseY;
    private float rightOffset;

    @NotNull
    private StepTrent stepTrent;
    private float topOffset;
    private int yMax;
    private int yMin;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$RightLineMsg;", "", "textMsg", "", "value", "", "drawValueStr", "valueColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTextMsg", "()Ljava/lang/String;", "getValue", "()I", "getDrawValueStr", "getValueColor", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", "", "chartTitleAndColor", "Lkotlin/Pair;", "", "", "data", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleEntry;", "<init>", "(Lkotlin/Pair;Ljava/util/List;)V", "getChartTitleAndColor", "()Lkotlin/Pair;", "getData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SingleChartData {

        @NotNull
        private final Pair<String, Integer> chartTitleAndColor;

        @NotNull
        private final List<List<SingleEntry>> data;

        /* JADX WARN: Multi-variable type inference failed */
        public SingleChartData(@NotNull Pair<String, Integer> chartTitleAndColor, @NotNull List<? extends List<SingleEntry>> data) {
            Intrinsics.checkNotNullParameter(chartTitleAndColor, "chartTitleAndColor");
            Intrinsics.checkNotNullParameter(data, "data");
            this.chartTitleAndColor = chartTitleAndColor;
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SingleChartData copy$default(SingleChartData singleChartData, Pair pair, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                pair = singleChartData.chartTitleAndColor;
            }
            if ((i & 2) != 0) {
                list = singleChartData.data;
            }
            return singleChartData.copy(pair, list);
        }

        @NotNull
        public final Pair<String, Integer> component1() {
            return this.chartTitleAndColor;
        }

        @NotNull
        public final List<List<SingleEntry>> component2() {
            return this.data;
        }

        @NotNull
        public final SingleChartData copy(@NotNull Pair<String, Integer> chartTitleAndColor, @NotNull List<? extends List<SingleEntry>> data) {
            Intrinsics.checkNotNullParameter(chartTitleAndColor, "chartTitleAndColor");
            Intrinsics.checkNotNullParameter(data, "data");
            return new SingleChartData(chartTitleAndColor, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleChartData)) {
                return false;
            }
            SingleChartData singleChartData = (SingleChartData) other;
            return Intrinsics.areEqual(this.chartTitleAndColor, singleChartData.chartTitleAndColor) && Intrinsics.areEqual(this.data, singleChartData.data);
        }

        @NotNull
        public final Pair<String, Integer> getChartTitleAndColor() {
            return this.chartTitleAndColor;
        }

        @NotNull
        public final List<List<SingleEntry>> getData() {
            return this.data;
        }

        public int hashCode() {
            return (this.chartTitleAndColor.hashCode() * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleChartData(chartTitleAndColor=" + this.chartTitleAndColor + ", data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleEntry;", "", "barValue", "", "limitValues", "", "barColor", "limitLineColors", "", "<init>", "(ILjava/util/List;ILjava/util/List;)V", "getBarValue", "()I", "getLimitValues", "()Ljava/util/List;", "getBarColor", "getLimitLineColors", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$StepTrent;", "", "leftChartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", "rightChartData", "rightMsgs", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$RightLineMsg;", "<init>", "(Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;Ljava/util/List;)V", "getLeftChartData", "()Lcom/heytap/health/core/widget/charts/customChart/WeekMultiTrentChart$SingleChartData;", "getRightChartData", "getRightMsgs", "()Ljava/util/List;", "setRightMsgs", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StepTrent {

        @NotNull
        private final SingleChartData leftChartData;

        @NotNull
        private final SingleChartData rightChartData;

        @NotNull
        private List<RightLineMsg> rightMsgs;

        public StepTrent(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgs) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgs, "rightMsgs");
            this.leftChartData = leftChartData;
            this.rightChartData = rightChartData;
            this.rightMsgs = rightMsgs;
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
                list = stepTrent.rightMsgs;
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
            return this.rightMsgs;
        }

        @NotNull
        public final StepTrent copy(@NotNull SingleChartData leftChartData, @NotNull SingleChartData rightChartData, @NotNull List<RightLineMsg> rightMsgs) {
            Intrinsics.checkNotNullParameter(leftChartData, "leftChartData");
            Intrinsics.checkNotNullParameter(rightChartData, "rightChartData");
            Intrinsics.checkNotNullParameter(rightMsgs, "rightMsgs");
            return new StepTrent(leftChartData, rightChartData, rightMsgs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepTrent)) {
                return false;
            }
            StepTrent stepTrent = (StepTrent) other;
            return Intrinsics.areEqual(this.leftChartData, stepTrent.leftChartData) && Intrinsics.areEqual(this.rightChartData, stepTrent.rightChartData) && Intrinsics.areEqual(this.rightMsgs, stepTrent.rightMsgs);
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
        public final List<RightLineMsg> getRightMsgs() {
            return this.rightMsgs;
        }

        public int hashCode() {
            return (((this.leftChartData.hashCode() * 31) + this.rightChartData.hashCode()) * 31) + this.rightMsgs.hashCode();
        }

        public final void setRightMsgs(@NotNull List<RightLineMsg> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.rightMsgs = list;
        }

        @NotNull
        public String toString() {
            return "StepTrent(leftChartData=" + this.leftChartData + ", rightChartData=" + this.rightChartData + ", rightMsgs=" + this.rightMsgs + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekMultiTrentChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.stepTrent = new StepTrent(new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), CollectionsKt.listOf(new RightLineMsg("", 0, "", ViewCompat.MEASURED_STATE_MASK)));
        this.bottomOffset = oth.a(getContext(), 16.0f);
        this.rightOffset = oth.a(getContext(), 64.0f);
        this.leftOffset = oth.a(getContext(), 0.0f);
        this.topOffset = oth.a(getContext(), 2.0f);
        this.boundary = oth.a(getContext(), 2.0f);
        this.barSpacePercent = 1.0f;
        this.centerSpace = oth.a(getContext(), 6.0f);
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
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

    private final int countYMax(SingleChartData chartData) {
        int i;
        Iterator<T> it = chartData.getData().iterator();
        int iCoerceAtLeast = 0;
        while (it.hasNext()) {
            for (SingleEntry singleEntry : (List) it.next()) {
                Integer num = (Integer) CollectionsKt.maxOrNull((Iterable) singleEntry.getLimitValues());
                if (num != null) {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(num.intValue(), RangesKt.coerceAtLeast(singleEntry.getBarValue(), iCoerceAtLeast));
                }
                if (singleEntry.getBarValue() > 0 && ((i = this.yMin) == 0 || i > singleEntry.getBarValue())) {
                    this.yMin = singleEntry.getBarValue();
                }
            }
        }
        return iCoerceAtLeast;
    }

    private final float dp(float dpValue) {
        return (dpValue * this.density) + 0.5f;
    }

    private final void drawBarChart(Canvas canvas, SingleChartData chartData, float left, float top, float right, float bottom) {
        this.path.reset();
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(chartData.getChartTitleAndColor().getSecond().intValue());
        canvas.drawLine(left, bottom, right, bottom, this.paint);
        this.paint.setStyle(Paint.Style.FILL);
        int size = chartData.getData().size();
        float f = this.boundary;
        char c = 2;
        boolean z = true;
        float f2 = this.barSpacePercent;
        float f3 = ((right - left) - (2 * f)) / (size + ((size - 1) * f2));
        float f4 = f3 * f2;
        float f5 = left + f;
        int i = 0;
        for (Object obj : chartData.getData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list = (List) obj;
            float f6 = f5 + (i * (f3 + f4));
            float f7 = f6 + f3;
            int size2 = list.size();
            int i3 = 0;
            while (i3 < size2) {
                char c2 = c;
                this.paint.setColor(((SingleEntry) list.get(i3)).getBarColor());
                Path path = this.path;
                int i4 = size2;
                List list2 = list;
                int i5 = i3;
                RectF animatedRectFByPhaseY = AnimatorUtil.INSTANCE.getAnimatedRectFByPhaseY(this.phaseY, f6, bottom - r7.getBarValue(), f7, bottom);
                float fDp = dp(1.0f);
                float fDp2 = dp(1.0f);
                float fDp3 = dp(1.0f);
                float fDp4 = dp(1.0f);
                boolean z2 = z;
                float[] fArr = new float[8];
                fArr[0] = fDp;
                fArr[z2 ? 1 : 0] = fDp2;
                fArr[c2] = fDp3;
                fArr[3] = fDp4;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
                path.addRoundRect(animatedRectFByPhaseY, fArr, Path.Direction.CW);
                canvas.drawPath(this.path, this.paint);
                this.path.reset();
                i3 = i5 + 1;
                size2 = i4;
                list = list2;
                z = z2 ? 1 : 0;
                c = c2;
            }
            i = i2;
        }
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

    private final void drawRightLine(Canvas canvas, int yMax, float left, float top, float right, float bottom) {
        if (this.drawRightLine) {
            int i = 0;
            for (Object obj : this.stepTrent.getRightMsgs()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                this.paint.setColor(((RightLineMsg) obj).getValueColor());
                this.paint.setStrokeWidth(dp(1.0f));
                float animatedTopByHeight = AnimatorUtil.INSTANCE.getAnimatedTopByHeight(this.phaseY, (r3.getValue() / yMax) * (bottom - top), bottom);
                canvas.drawLine(left, animatedTopByHeight, right, animatedTopByHeight, this.paint);
                i = i2;
            }
        }
    }

    private final void drawRightText(Canvas canvas, int yMax, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(dp(14.0f));
        this.paint.setTextAlign(Paint.Align.RIGHT);
        float fDp = dp(2.0f);
        ArrayList arrayList = new ArrayList();
        StepTrent stepTrent = this.stepTrent;
        stepTrent.setRightMsgs(CollectionsKt.sortedWith(stepTrent.getRightMsgs(), new Comparator() { // from class: com.heytap.health.core.widget.charts.customChart.WeekMultiTrentChart$drawRightText$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WeekMultiTrentChart.RightLineMsg) t2).getValue()), Integer.valueOf(((WeekMultiTrentChart.RightLineMsg) t).getValue()));
            }
        }));
        Iterator<T> it = this.stepTrent.getRightMsgs().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) (((((RightLineMsg) it.next()).getValue() - this.yMin) / (yMax - r3)) * (bottom - top))));
        }
        float rightTextPairHeight = getRightTextPairHeight();
        adjustTextHeight(arrayList, rightTextPairHeight);
        int i = 0;
        float f = 0.0f;
        for (Object obj : CollectionsKt.distinct(this.stepTrent.getRightMsgs())) {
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
                float animatedTop = AnimatorUtil.INSTANCE.getAnimatedTop(this.phaseY, fFloatValue, bottom);
                drawRightTextPair(canvas, left, top, right, animatedTop, rightLineMsg.getValue() + rightLineMsg.getDrawValueStr(), rightLineMsg.getTextMsg());
                f = animatedTop;
            }
            i = i2;
        }
    }

    private final void drawRightTextPair(Canvas canvas, float left, float top, float right, float bottom, String number, String text) {
        this.paint.setTextSize(dp(14.0f));
        float f = bottom - (this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top);
        canvas.drawText(number, right, bottom - this.paint.getFontMetrics().descent, this.paint);
        this.paint.setTextSize(dp(8.0f));
        canvas.drawText(text, right, f - this.paint.getFontMetrics().descent, this.paint);
    }

    private final float getRightNumberHeight() {
        this.paint.setTextSize(dp(14.0f));
        return this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
    }

    private final float getRightTextHeight() {
        List<RightLineMsg> rightMsgs = this.stepTrent.getRightMsgs();
        if ((rightMsgs instanceof Collection) && rightMsgs.isEmpty()) {
            return 0.0f;
        }
        Iterator<T> it = rightMsgs.iterator();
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
        return (this.stepTrent.getLeftChartData().getData().isEmpty() || this.stepTrent.getRightChartData().getData().isEmpty() || this.stepTrent.getRightMsgs().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshData$lambda$1(WeekMultiTrentChart weekMultiTrentChart) {
        weekMultiTrentChart.invalidate();
        weekMultiTrentChart.animateY();
    }

    private final Pair<SingleChartData, SingleChartData> transferData(float chartHeight, int yMax) {
        return TuplesKt.to(transferSingleData(this.stepTrent.getLeftChartData(), yMax, chartHeight), transferSingleData(this.stepTrent.getRightChartData(), yMax, chartHeight));
    }

    private final SingleChartData transferSingleData(SingleChartData chartData, int yMax, float chartHeight) {
        Pair<String, Integer> chartTitleAndColor = chartData.getChartTitleAndColor();
        List<List<SingleEntry>> data = chartData.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            List<SingleEntry> list = (List) it.next();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (SingleEntry singleEntry : list) {
                float f = yMax;
                int barValue = (int) ((singleEntry.getBarValue() / f) * chartHeight);
                List<Integer> limitValues = singleEntry.getLimitValues();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(limitValues, 10));
                Iterator<T> it2 = limitValues.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf((int) ((((Number) it2.next()).intValue() / f) * chartHeight)));
                }
                arrayList2.add(new SingleEntry(barValue, CollectionsKt.toMutableList((Collection) arrayList3), singleEntry.getBarColor(), singleEntry.getLimitLineColors()));
            }
            arrayList.add(arrayList2);
        }
        return new SingleChartData(chartTitleAndColor, arrayList);
    }

    public final void animateY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(AnimatorUtil.INSTANCE.getHomeCardAnimateDur());
        objectAnimatorOfFloat.start();
    }

    public final float getBarSpacePercent() {
        return this.barSpacePercent;
    }

    public final float getBottomOffset() {
        return this.bottomOffset;
    }

    public final float getBoundary() {
        return this.boundary;
    }

    public final float getCenterSpace() {
        return this.centerSpace;
    }

    public final float getDensity() {
        return this.density;
    }

    public final boolean getDrawRightLine() {
        return this.drawRightLine;
    }

    public final float getLeftOffset() {
        return this.leftOffset;
    }

    public final float getPhaseY() {
        return this.phaseY;
    }

    public final float getRightOffset() {
        return this.rightOffset;
    }

    @NotNull
    public final StepTrent getStepTrent() {
        return this.stepTrent;
    }

    public final float getTopOffset() {
        return this.topOffset;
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
        this.path.reset();
        float width = canvas.getWidth();
        float f = this.leftOffset;
        float f2 = 2;
        float f3 = (((width - f) - this.rightOffset) / f2) + f;
        float f4 = this.topOffset;
        float height = canvas.getHeight() - this.bottomOffset;
        float f5 = this.leftOffset;
        float f6 = this.centerSpace;
        float f7 = f3 - (f6 / f2);
        float f8 = f3 + (f6 / f2);
        float width2 = canvas.getWidth() - this.rightOffset;
        if (judgeTrentValid()) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(countYMax(this.stepTrent.getLeftChartData()), countYMax(this.stepTrent.getRightChartData())), 1);
            this.yMax = iCoerceAtLeast;
            Pair<SingleChartData, SingleChartData> pairTransferData = transferData(height - f4, iCoerceAtLeast);
            SingleChartData singleChartDataComponent1 = pairTransferData.component1();
            SingleChartData singleChartDataComponent2 = pairTransferData.component2();
            drawRightLine(canvas, this.yMax, f5, f4, width2, height);
            drawBarChart(canvas, singleChartDataComponent1, f5, f4, f7, height);
            String first = this.stepTrent.getLeftChartData().getChartTitleAndColor().getFirst();
            String first2 = this.stepTrent.getRightChartData().getChartTitleAndColor().getFirst();
            drawBottomText(canvas, this.stepTrent.getLeftChartData().getChartTitleAndColor().getSecond().intValue(), first, f5, height, f7, canvas.getHeight());
            drawBarChart(canvas, singleChartDataComponent2, f8, f4, width2, height);
            drawBottomText(canvas, this.stepTrent.getRightChartData().getChartTitleAndColor().getSecond().intValue(), first2, f8, height, width2, canvas.getHeight());
            drawRightText(canvas, this.yMax, width2, f4, canvas.getWidth() - this.leftOffset, height);
        }
    }

    public final void refreshData(@NotNull StepTrent stepTrent, boolean drawRightLine) {
        Intrinsics.checkNotNullParameter(stepTrent, "stepTrent");
        this.stepTrent = stepTrent;
        this.drawRightLine = drawRightLine;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fgp
            @Override // java.lang.Runnable
            public final void run() {
                WeekMultiTrentChart.refreshData$lambda$1(this.i);
            }
        });
    }

    public final void setBarSpacePercent(float f) {
        this.barSpacePercent = f;
    }

    public final void setBottomOffset(float f) {
        this.bottomOffset = f;
    }

    public final void setBoundary(float f) {
        this.boundary = f;
    }

    public final void setCenterSpace(float f) {
        this.centerSpace = f;
    }

    public final void setDrawRightLine(boolean z) {
        this.drawRightLine = z;
    }

    public final void setLeftOffset(float f) {
        this.leftOffset = f;
    }

    public final void setPhaseY(float phaseY) {
        this.phaseY = phaseY;
        invalidate();
    }

    public final void setRightOffset(float f) {
        this.rightOffset = f;
    }

    public final void setStepTrent(@NotNull StepTrent stepTrent) {
        Intrinsics.checkNotNullParameter(stepTrent, "<set-?>");
        this.stepTrent = stepTrent;
    }

    public final void setTopOffset(float f) {
        this.topOffset = f;
    }

    public final void setYMax(int i) {
        this.yMax = i;
    }

    public final void setYMin(int i) {
        this.yMin = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekMultiTrentChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.stepTrent = new StepTrent(new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), CollectionsKt.listOf(new RightLineMsg("", 0, "", ViewCompat.MEASURED_STATE_MASK)));
        this.bottomOffset = oth.a(getContext(), 16.0f);
        this.rightOffset = oth.a(getContext(), 64.0f);
        this.leftOffset = oth.a(getContext(), 0.0f);
        this.topOffset = oth.a(getContext(), 2.0f);
        this.boundary = oth.a(getContext(), 2.0f);
        this.barSpacePercent = 1.0f;
        this.centerSpace = oth.a(getContext(), 6.0f);
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekMultiTrentChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.stepTrent = new StepTrent(new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), new SingleChartData(new Pair("", numValueOf), CollectionsKt.emptyList()), CollectionsKt.listOf(new RightLineMsg("", 0, "", ViewCompat.MEASURED_STATE_MASK)));
        this.bottomOffset = oth.a(getContext(), 16.0f);
        this.rightOffset = oth.a(getContext(), 64.0f);
        this.leftOffset = oth.a(getContext(), 0.0f);
        this.topOffset = oth.a(getContext(), 2.0f);
        this.boundary = oth.a(getContext(), 2.0f);
        this.barSpacePercent = 1.0f;
        this.centerSpace = oth.a(getContext(), 6.0f);
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
    }
}
