package com.heytap.health.core.widget.charts.customChart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\u00020\u0001:\u0006NOPQRSB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0014J\u0016\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020(H\u0002J8\u0010*\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0002J8\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0002J@\u00101\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0002J8\u00105\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013H\u0002J\u001a\u00106\u001a\u0004\u0018\u0001072\u0006\u00103\u001a\u0002042\u0006\u00108\u001a\u00020\rH\u0002J\u001e\u00109\u001a\u00020!2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0;2\u0006\u0010<\u001a\u00020\u0013H\u0002J:\u0010=\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u00132\u0006\u0010>\u001a\u0002042\b\u0010?\u001a\u0004\u0018\u0001072\u0006\u0010@\u001a\u00020\u0013H\u0002J\b\u0010A\u001a\u00020\u0013H\u0002J$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0C2\u0006\u0010D\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\rH\u0002J \u0010E\u001a\u00020,2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u0013H\u0002J\u0010\u0010F\u001a\u00020\r2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u0013H\u0002J\u0006\u0010I\u001a\u00020!J\u000e\u0010L\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010M\u001a\u00020\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "Landroid/view/View;", "builder", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$Builder;", "<init>", "(Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$Builder;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBuilder", "()Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$Builder;", "setBuilder", "density", "", "getDensity", "()F", "yMax", "getYMax", "()I", "setYMax", "(I)V", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "phaseY", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "refreshData", "stepTrent", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "drawRightLine", "", "judgeTrentValid", "drawBarChart", "chartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "drawBottomText", "textColor", "text", "", "drawRightText", "buildRightTextLayout", "Landroid/text/StaticLayout;", "maxWidth", "adjustTextHeight", "textHeightList", "", "pairHeight", "drawRightTextPair", "number", "textLayout", "textNumberSpace", "getRightNumberHeight", "transferData", "Lkotlin/Pair;", "chartHeight", "transferSingleData", "countYMax", "dp", "dpValue", "animateY", "phaseYAnimator", "Landroid/animation/ObjectAnimator;", "setPhaseY", "getPhaseY", "Companion", "Builder", "StepTrent", "RightLineMsg", "SingleChartData", "SingleEntry", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekTrentChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekTrentChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekTrentChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n1878#2,3:520\n1878#2,3:523\n1068#2:526\n1869#2,2:527\n1563#2:529\n1634#2,3:530\n1563#2:533\n1634#2,3:534\n1878#2,3:537\n1563#2:540\n1634#2,2:541\n1563#2:543\n1634#2,3:544\n1636#2:547\n1869#2:548\n1869#2,2:549\n1870#2:551\n*S KotlinDebug\n*F\n+ 1 WeekTrentChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekTrentChart\n*L\n196#1:520,3\n223#1:523,3\n272#1:526\n273#1:527,2\n282#1:529\n282#1:530,3\n285#1:533\n285#1:534,3\n291#1:537,3\n415#1:540\n415#1:541,2\n417#1:543\n417#1:544,3\n415#1:547\n428#1:548\n432#1:549,2\n428#1:551\n*E\n"})
/* loaded from: classes10.dex */
public final class WeekTrentChart extends View {
    public static final float NUMBER_TEXT_SIZE = 14.0f;
    public static final float PAIR_SPACE_DP = 6.0f;
    public static final float TEXT_NUMBER_SPACE_DP = 2.0f;
    public static final float TEXT_SIZE = 8.0f;

    @Nullable
    private Builder builder;
    private final float density;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;
    private float phaseY;

    @Nullable
    private ObjectAnimator phaseYAnimator;
    private int yMax;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$RightLineMsg;", "", "textMsg", "", "value", "", "drawValueStr", "valueColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTextMsg", "()Ljava/lang/String;", "getValue", "()I", "getDrawValueStr", "getValueColor", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;", "", "chartTitle", "", "color", "", "data", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleEntry;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getChartTitle", "()Ljava/lang/String;", "getColor", "()I", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleEntry;", "", "barValue", "", "limitValues", "", "barColor", "limitLineColors", "", "<init>", "(ILjava/util/List;ILjava/util/List;)V", "getBarValue", "()I", "getLimitValues", "()Ljava/util/List;", "getBarColor", "getLimitLineColors", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "", "leftChartData", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;", "rightChartData", "rightMsgs", "", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$RightLineMsg;", "<init>", "(Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;Ljava/util/List;)V", "getLeftChartData", "()Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$SingleChartData;", "getRightChartData", "getRightMsgs", "()Ljava/util/List;", "setRightMsgs", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeekTrentChart(@NotNull Builder builder) {
        this(builder.getContext());
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    private final void adjustTextHeight(List<Integer> textHeightList, float pairHeight) {
        if (textHeightList.isEmpty()) {
            return;
        }
        if (textHeightList.size() <= 1) {
            textHeightList.set(0, Integer.valueOf(RangesKt.coerceAtLeast(textHeightList.get(0).intValue(), (int) (pairHeight / 2))));
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.abs(textHeightList.get(0).intValue() - textHeightList.get(1).intValue()), MathKt.roundToInt(dp(6.0f) + pairHeight));
        float f = pairHeight / 2;
        if (textHeightList.get(1).intValue() < f) {
            textHeightList.set(1, Integer.valueOf(MathKt.roundToInt(f)));
            textHeightList.set(0, Integer.valueOf(textHeightList.get(1).intValue() + iCoerceAtLeast));
        }
        if (textHeightList.get(0).intValue() - textHeightList.get(1).intValue() < iCoerceAtLeast) {
            textHeightList.set(0, Integer.valueOf(textHeightList.get(1).intValue() + iCoerceAtLeast));
        }
    }

    private final StaticLayout buildRightTextLayout(String text, int maxWidth) {
        if (StringsKt.isBlank(text)) {
            return null;
        }
        TextPaint textPaint = new TextPaint(this.paint);
        textPaint.setTextSize(dp(8.0f));
        textPaint.setTextAlign(Paint.Align.LEFT);
        return StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, maxWidth).setAlignment(getResources().getConfiguration().getLayoutDirection() == 1 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE).build();
    }

    private final int countYMax(SingleChartData chartData) {
        int iCoerceAtLeast = 0;
        for (SingleEntry singleEntry : chartData.getData()) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(singleEntry.getBarValue(), iCoerceAtLeast);
            Iterator<T> it = singleEntry.getLimitValues().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue > 0) {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue, iCoerceAtLeast);
                }
            }
        }
        return iCoerceAtLeast;
    }

    private final float dp(float dpValue) {
        return (dpValue * this.density) + 0.5f;
    }

    private final void drawBarChart(Canvas canvas, SingleChartData chartData, float left, float top, float right, float bottom) {
        int i;
        int i2;
        float f = 0.0f;
        this.path.reset();
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(chartData.getColor());
        canvas.drawLine(left, bottom, right, bottom, this.paint);
        this.paint.setStyle(Paint.Style.FILL);
        int size = chartData.getData().size();
        Builder builder = this.builder;
        Intrinsics.checkNotNull(builder);
        float f2 = 2;
        float boundary = (right - left) - (builder.getBoundary() * f2);
        Builder builder2 = this.builder;
        Intrinsics.checkNotNull(builder2);
        float barSpacePercent = boundary / (size + ((size - 1) * builder2.getBarSpacePercent()));
        Builder builder3 = this.builder;
        Intrinsics.checkNotNull(builder3);
        float barSpacePercent2 = barSpacePercent * builder3.getBarSpacePercent();
        Builder builder4 = this.builder;
        Intrinsics.checkNotNull(builder4);
        float boundary2 = left + builder4.getBoundary();
        int size2 = chartData.getData().size();
        int i3 = 0;
        while (i3 < size2) {
            float f3 = boundary2 + (i3 * (barSpacePercent + barSpacePercent2));
            float f4 = f3 + barSpacePercent;
            SingleEntry singleEntry = chartData.getData().get(i3);
            this.paint.setColor(singleEntry.getBarColor());
            this.path.addRoundRect(AnimatorUtil.INSTANCE.getAnimatedRectFByPhaseY(this.phaseY, f3, bottom - chartData.getData().get(i3).getBarValue(), f4, bottom), new float[]{dp(1.0f), dp(1.0f), dp(1.0f), dp(1.0f), f, f, f, f}, Path.Direction.CW);
            Canvas canvas2 = canvas;
            canvas2.drawPath(this.path, this.paint);
            this.path.reset();
            Builder builder5 = this.builder;
            Intrinsics.checkNotNull(builder5);
            if (!builder5.getDrawRightLine()) {
                int i4 = 0;
                for (Object obj : singleEntry.getLimitValues()) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue > 0) {
                        this.paint.setColor(singleEntry.getLimitLineColors().get(i4).intValue());
                        this.paint.setStrokeWidth(dp(2.0f));
                        float f5 = barSpacePercent2 / f2;
                        AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
                        float f6 = iIntValue;
                        i = size2;
                        Canvas canvas3 = canvas2;
                        i2 = i3;
                        canvas3.drawLine(f3 - f5, companion.getAnimatedTopByHeight(this.phaseY, f6, bottom), f5 + f4, companion.getAnimatedTopByHeight(this.phaseY, f6, bottom), this.paint);
                    } else {
                        i = size2;
                        i2 = i3;
                    }
                    size2 = i;
                    i3 = i2;
                    i4 = i5;
                    canvas2 = canvas;
                }
            }
            i3++;
            size2 = size2;
            f = 0.0f;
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
        Builder builder = this.builder;
        Intrinsics.checkNotNull(builder);
        if (builder.getDrawRightLine()) {
            Builder builder2 = this.builder;
            Intrinsics.checkNotNull(builder2);
            int i = 0;
            for (Object obj : builder2.getStepTrent().getRightMsgs()) {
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
        int height;
        WeekTrentChart weekTrentChart = this;
        weekTrentChart.paint.setStyle(Paint.Style.FILL);
        weekTrentChart.paint.setStrokeWidth(2.0f);
        weekTrentChart.paint.setTextSize(weekTrentChart.dp(14.0f));
        weekTrentChart.paint.setTextAlign(Paint.Align.RIGHT);
        float fDp = weekTrentChart.dp(2.0f);
        float fDp2 = weekTrentChart.dp(6.0f);
        ArrayList arrayList = new ArrayList();
        Builder builder = weekTrentChart.builder;
        Intrinsics.checkNotNull(builder);
        StepTrent stepTrent = builder.getStepTrent();
        Builder builder2 = weekTrentChart.builder;
        Intrinsics.checkNotNull(builder2);
        stepTrent.setRightMsgs(CollectionsKt.sortedWith(builder2.getStepTrent().getRightMsgs(), new Comparator() { // from class: com.heytap.health.core.widget.charts.customChart.WeekTrentChart$drawRightText$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WeekTrentChart.RightLineMsg) t2).getValue()), Integer.valueOf(((WeekTrentChart.RightLineMsg) t).getValue()));
            }
        }));
        Builder builder3 = weekTrentChart.builder;
        Intrinsics.checkNotNull(builder3);
        Iterator<T> it = builder3.getStepTrent().getRightMsgs().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((((RightLineMsg) it.next()).getValue() / yMax) * (bottom - top))));
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (right - left), 1);
        Builder builder4 = weekTrentChart.builder;
        Intrinsics.checkNotNull(builder4);
        List<RightLineMsg> rightMsgs = builder4.getStepTrent().getRightMsgs();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(rightMsgs, 10));
        Iterator<T> it2 = rightMsgs.iterator();
        while (it2.hasNext()) {
            arrayList2.add(weekTrentChart.buildRightTextLayout(((RightLineMsg) it2.next()).getTextMsg(), iCoerceAtLeast));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (true) {
            height = 0;
            if (!it3.hasNext()) {
                break;
            }
            StaticLayout staticLayout = (StaticLayout) it3.next();
            float rightNumberHeight = weekTrentChart.getRightNumberHeight() + fDp;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            }
            arrayList3.add(Float.valueOf(rightNumberHeight + height));
        }
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList3);
        weekTrentChart.adjustTextHeight(arrayList, fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f);
        Builder builder5 = weekTrentChart.builder;
        Intrinsics.checkNotNull(builder5);
        float f = 0.0f;
        for (Object obj : CollectionsKt.distinct(builder5.getStepTrent().getRightMsgs())) {
            int i = height + 1;
            if (height < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RightLineMsg rightLineMsg = (RightLineMsg) obj;
            if (rightLineMsg.getValue() > 0) {
                weekTrentChart.paint.setColor(rightLineMsg.getValueColor());
                StaticLayout staticLayout2 = (StaticLayout) arrayList2.get(height);
                if (staticLayout2 != null) {
                    staticLayout2.getPaint().setColor(rightLineMsg.getValueColor());
                }
                float fFloatValue = ((Number) arrayList3.get(height)).floatValue();
                float fFloatValue2 = (bottom - arrayList.get(height).floatValue()) + (fFloatValue / 2);
                if (fFloatValue2 < fFloatValue && f == 0.0f) {
                    fFloatValue2 = fFloatValue;
                }
                float f2 = fFloatValue2 - fFloatValue;
                if (f2 < 0.0f && f == 0.0f) {
                    fFloatValue2 = fFloatValue + 0.0f;
                    f2 = 0.0f;
                }
                float f3 = f + fDp2;
                if (f2 < f3) {
                    fFloatValue2 = f3 + fFloatValue;
                }
                float animatedTop = AnimatorUtil.INSTANCE.getAnimatedTop(weekTrentChart.phaseY, fFloatValue2, bottom);
                weekTrentChart.drawRightTextPair(canvas, right, animatedTop, rightLineMsg.getDrawValueStr(), staticLayout2, fDp);
                f = animatedTop;
            }
            weekTrentChart = this;
            height = i;
        }
    }

    private final void drawRightTextPair(Canvas canvas, float right, float bottom, String number, StaticLayout textLayout, float textNumberSpace) {
        this.paint.setTextSize(dp(14.0f));
        float f = bottom - (this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top);
        canvas.drawText(number, right, bottom - this.paint.getFontMetrics().descent, this.paint);
        if (textLayout == null) {
            return;
        }
        canvas.save();
        canvas.translate(right - textLayout.getWidth(), (f - textNumberSpace) - textLayout.getHeight());
        textLayout.draw(canvas);
        canvas.restore();
    }

    private final float getRightNumberHeight() {
        this.paint.setTextSize(dp(14.0f));
        return this.paint.getFontMetrics().bottom - this.paint.getFontMetrics().top;
    }

    private final boolean judgeTrentValid() {
        Builder builder = this.builder;
        Intrinsics.checkNotNull(builder);
        List<SingleEntry> data = builder.getStepTrent().getLeftChartData().getData();
        if (data == null || data.isEmpty()) {
            return false;
        }
        Builder builder2 = this.builder;
        Intrinsics.checkNotNull(builder2);
        List<SingleEntry> data2 = builder2.getStepTrent().getRightChartData().getData();
        if (data2 == null || data2.isEmpty()) {
            return false;
        }
        Builder builder3 = this.builder;
        Intrinsics.checkNotNull(builder3);
        List<RightLineMsg> rightMsgs = builder3.getStepTrent().getRightMsgs();
        return (rightMsgs == null || rightMsgs.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshData$lambda$1(WeekTrentChart weekTrentChart) {
        weekTrentChart.requestLayout();
        weekTrentChart.invalidate();
    }

    private final Pair<SingleChartData, SingleChartData> transferData(float chartHeight, int yMax) {
        Builder builder = this.builder;
        Intrinsics.checkNotNull(builder);
        SingleChartData singleChartDataTransferSingleData = transferSingleData(builder.getStepTrent().getLeftChartData(), yMax, chartHeight);
        Builder builder2 = this.builder;
        Intrinsics.checkNotNull(builder2);
        return TuplesKt.to(singleChartDataTransferSingleData, transferSingleData(builder2.getStepTrent().getRightChartData(), yMax, chartHeight));
    }

    private final SingleChartData transferSingleData(SingleChartData chartData, int yMax, float chartHeight) {
        String chartTitle = chartData.getChartTitle();
        int color = chartData.getColor();
        List<SingleEntry> data = chartData.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        for (SingleEntry singleEntry : data) {
            float f = yMax;
            int barValue = (int) ((singleEntry.getBarValue() / f) * chartHeight);
            List<Integer> limitValues = singleEntry.getLimitValues();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(limitValues, 10));
            Iterator<T> it = limitValues.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf((int) ((((Number) it.next()).intValue() / f) * chartHeight)));
            }
            arrayList.add(new SingleEntry(barValue, CollectionsKt.toMutableList((Collection) arrayList2), singleEntry.getBarColor(), singleEntry.getLimitLineColors()));
        }
        return new SingleChartData(chartTitle, color, arrayList);
    }

    public final void animateY() {
        ObjectAnimator objectAnimator = this.phaseYAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.phaseYAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(AnimatorUtil.INSTANCE.getHomeCardAnimateDur());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.heytap.health.core.widget.charts.customChart.WeekTrentChart$animateY$animator$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.this$0.phaseYAnimator == animation) {
                    this.this$0.phaseY = 1.0f;
                    this.this$0.invalidate();
                }
            }
        });
        this.phaseYAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    @Nullable
    public final Builder getBuilder() {
        return this.builder;
    }

    public final float getDensity() {
        return this.density;
    }

    public final float getPhaseY() {
        return this.phaseY;
    }

    public final int getYMax() {
        return this.yMax;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.builder != null && getWidth() > 0 && getHeight() > 0) {
            this.path.reset();
            float width = canvas.getWidth();
            Builder builder = this.builder;
            Intrinsics.checkNotNull(builder);
            float leftOffset = width - builder.getLeftOffset();
            Builder builder2 = this.builder;
            Intrinsics.checkNotNull(builder2);
            float rightOffset = leftOffset - builder2.getRightOffset();
            float f = 2;
            Builder builder3 = this.builder;
            Intrinsics.checkNotNull(builder3);
            float leftOffset2 = (rightOffset / f) + builder3.getLeftOffset();
            Builder builder4 = this.builder;
            Intrinsics.checkNotNull(builder4);
            float topOffset = builder4.getTopOffset();
            float height = canvas.getHeight();
            Builder builder5 = this.builder;
            Intrinsics.checkNotNull(builder5);
            float bottomOffset = height - builder5.getBottomOffset();
            Builder builder6 = this.builder;
            Intrinsics.checkNotNull(builder6);
            float leftOffset3 = builder6.getLeftOffset();
            Builder builder7 = this.builder;
            Intrinsics.checkNotNull(builder7);
            float centerSpace = leftOffset2 - (builder7.getCenterSpace() / f);
            Builder builder8 = this.builder;
            Intrinsics.checkNotNull(builder8);
            float centerSpace2 = (builder8.getCenterSpace() / f) + leftOffset2;
            float width2 = canvas.getWidth();
            Builder builder9 = this.builder;
            Intrinsics.checkNotNull(builder9);
            float rightOffset2 = width2 - builder9.getRightOffset();
            if (judgeTrentValid()) {
                Builder builder10 = this.builder;
                Intrinsics.checkNotNull(builder10);
                int iCountYMax = countYMax(builder10.getStepTrent().getLeftChartData());
                Builder builder11 = this.builder;
                Intrinsics.checkNotNull(builder11);
                int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iCountYMax, countYMax(builder11.getStepTrent().getRightChartData())), 1);
                this.yMax = iCoerceAtLeast;
                Pair<SingleChartData, SingleChartData> pairTransferData = transferData(bottomOffset - topOffset, iCoerceAtLeast);
                SingleChartData singleChartDataComponent1 = pairTransferData.component1();
                SingleChartData singleChartDataComponent2 = pairTransferData.component2();
                drawRightLine(canvas, this.yMax, leftOffset3, topOffset, rightOffset2, bottomOffset);
                drawBarChart(canvas, singleChartDataComponent1, leftOffset3, topOffset, centerSpace, bottomOffset);
                Builder builder12 = this.builder;
                Intrinsics.checkNotNull(builder12);
                String chartTitle = builder12.getStepTrent().getLeftChartData().getChartTitle();
                Builder builder13 = this.builder;
                Intrinsics.checkNotNull(builder13);
                String chartTitle2 = builder13.getStepTrent().getRightChartData().getChartTitle();
                Builder builder14 = this.builder;
                Intrinsics.checkNotNull(builder14);
                drawBottomText(canvas, builder14.getStepTrent().getLeftChartData().getColor(), chartTitle, leftOffset3, bottomOffset, centerSpace, canvas.getHeight());
                drawBarChart(canvas, singleChartDataComponent2, centerSpace2, topOffset, rightOffset2, bottomOffset);
                Builder builder15 = this.builder;
                Intrinsics.checkNotNull(builder15);
                drawBottomText(canvas, builder15.getStepTrent().getRightChartData().getColor(), chartTitle2, centerSpace2, bottomOffset, rightOffset2, canvas.getHeight());
                int i = this.yMax;
                float width3 = canvas.getWidth();
                Builder builder16 = this.builder;
                Intrinsics.checkNotNull(builder16);
                drawRightText(canvas, i, rightOffset2, topOffset, width3 - builder16.getLeftOffset(), bottomOffset);
            }
        }
    }

    public final void refreshData(@NotNull StepTrent stepTrent, boolean drawRightLine) {
        Intrinsics.checkNotNullParameter(stepTrent, "stepTrent");
        if (this.builder == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.builder = new Builder(context, stepTrent, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 1020, null);
        }
        Builder builder = this.builder;
        Intrinsics.checkNotNull(builder);
        builder.setStepTrent(stepTrent);
        Builder builder2 = this.builder;
        Intrinsics.checkNotNull(builder2);
        builder2.setDrawRightLine(drawRightLine);
        this.phaseY = 1.0f;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wgp
            @Override // java.lang.Runnable
            public final void run() {
                WeekTrentChart.refreshData$lambda$1(this.i);
            }
        });
    }

    public final void setBuilder(@Nullable Builder builder) {
        this.builder = builder;
    }

    public final void setPhaseY(float phaseY) {
        this.phaseY = phaseY;
        invalidate();
    }

    public final void setYMax(int i) {
        this.yMax = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrentChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010,\u001a\u00020-J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003Jm\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020>HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$Builder;", "", "context", "Landroid/content/Context;", "stepTrent", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "bottomOffset", "", "rightOffset", "leftOffset", "topOffset", "boundary", "barSpacePercent", "centerSpace", "drawRightLine", "", "<init>", "(Landroid/content/Context;Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;FFFFFFFZ)V", "getContext", "()Landroid/content/Context;", "getStepTrent", "()Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;", "setStepTrent", "(Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart$StepTrent;)V", "getBottomOffset", "()F", "setBottomOffset", "(F)V", "getRightOffset", "setRightOffset", "getLeftOffset", "setLeftOffset", "getTopOffset", "setTopOffset", "getBoundary", "setBoundary", "getBarSpacePercent", "setBarSpacePercent", "getCenterSpace", "setCenterSpace", "getDrawRightLine", "()Z", "setDrawRightLine", "(Z)V", "build", "Lcom/heytap/health/core/widget/charts/customChart/WeekTrentChart;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWeekTrentChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekTrentChart.kt\ncom/heytap/health/core/widget/charts/customChart/WeekTrentChart$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n1#2:520\n*E\n"})
    public static final /* data */ class Builder {
        private float barSpacePercent;
        private float bottomOffset;
        private float boundary;
        private float centerSpace;

        @NotNull
        private final Context context;
        private boolean drawRightLine;
        private float leftOffset;
        private float rightOffset;

        @NotNull
        private StepTrent stepTrent;
        private float topOffset;

        public Builder(@NotNull Context context, @NotNull StepTrent stepTrent, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(stepTrent, "stepTrent");
            this.context = context;
            this.stepTrent = stepTrent;
            this.bottomOffset = f;
            this.rightOffset = f2;
            this.leftOffset = f3;
            this.topOffset = f4;
            this.boundary = f5;
            this.barSpacePercent = f6;
            this.centerSpace = f7;
            this.drawRightLine = z;
        }

        public static /* synthetic */ Builder copy$default(Builder builder, Context context, StepTrent stepTrent, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                context = builder.context;
            }
            if ((i & 2) != 0) {
                stepTrent = builder.stepTrent;
            }
            if ((i & 4) != 0) {
                f = builder.bottomOffset;
            }
            if ((i & 8) != 0) {
                f2 = builder.rightOffset;
            }
            if ((i & 16) != 0) {
                f3 = builder.leftOffset;
            }
            if ((i & 32) != 0) {
                f4 = builder.topOffset;
            }
            if ((i & 64) != 0) {
                f5 = builder.boundary;
            }
            if ((i & 128) != 0) {
                f6 = builder.barSpacePercent;
            }
            if ((i & 256) != 0) {
                f7 = builder.centerSpace;
            }
            if ((i & 512) != 0) {
                z = builder.drawRightLine;
            }
            float f8 = f7;
            boolean z2 = z;
            float f9 = f5;
            float f10 = f6;
            float f11 = f3;
            float f12 = f4;
            return builder.copy(context, stepTrent, f, f2, f11, f12, f9, f10, f8, z2);
        }

        @NotNull
        public final Builder barSpacePercent(float barSpacePercent) {
            this.barSpacePercent = barSpacePercent;
            return this;
        }

        @NotNull
        public final Builder bottomOffset(float bottomOffset) {
            this.bottomOffset = bottomOffset;
            return this;
        }

        @NotNull
        public final Builder boundary(float boundary) {
            this.boundary = boundary;
            return this;
        }

        @NotNull
        public final WeekTrentChart build() {
            return new WeekTrentChart(this);
        }

        @NotNull
        public final Builder centerSpace(float centerSpace) {
            this.centerSpace = centerSpace;
            return this;
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getDrawRightLine() {
            return this.drawRightLine;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final StepTrent getStepTrent() {
            return this.stepTrent;
        }

        /* renamed from: component3, reason: from getter */
        public final float getBottomOffset() {
            return this.bottomOffset;
        }

        /* renamed from: component4, reason: from getter */
        public final float getRightOffset() {
            return this.rightOffset;
        }

        /* renamed from: component5, reason: from getter */
        public final float getLeftOffset() {
            return this.leftOffset;
        }

        /* renamed from: component6, reason: from getter */
        public final float getTopOffset() {
            return this.topOffset;
        }

        /* renamed from: component7, reason: from getter */
        public final float getBoundary() {
            return this.boundary;
        }

        /* renamed from: component8, reason: from getter */
        public final float getBarSpacePercent() {
            return this.barSpacePercent;
        }

        /* renamed from: component9, reason: from getter */
        public final float getCenterSpace() {
            return this.centerSpace;
        }

        @NotNull
        public final Builder copy(@NotNull Context context, @NotNull StepTrent stepTrent, float bottomOffset, float rightOffset, float leftOffset, float topOffset, float boundary, float barSpacePercent, float centerSpace, boolean drawRightLine) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(stepTrent, "stepTrent");
            return new Builder(context, stepTrent, bottomOffset, rightOffset, leftOffset, topOffset, boundary, barSpacePercent, centerSpace, drawRightLine);
        }

        @NotNull
        public final Builder drawRightLine(boolean drawRightLine) {
            this.drawRightLine = drawRightLine;
            return this;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.context, builder.context) && Intrinsics.areEqual(this.stepTrent, builder.stepTrent) && Float.compare(this.bottomOffset, builder.bottomOffset) == 0 && Float.compare(this.rightOffset, builder.rightOffset) == 0 && Float.compare(this.leftOffset, builder.leftOffset) == 0 && Float.compare(this.topOffset, builder.topOffset) == 0 && Float.compare(this.boundary, builder.boundary) == 0 && Float.compare(this.barSpacePercent, builder.barSpacePercent) == 0 && Float.compare(this.centerSpace, builder.centerSpace) == 0 && this.drawRightLine == builder.drawRightLine;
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

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final boolean getDrawRightLine() {
            return this.drawRightLine;
        }

        public final float getLeftOffset() {
            return this.leftOffset;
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

        public int hashCode() {
            return (((((((((((((((((this.context.hashCode() * 31) + this.stepTrent.hashCode()) * 31) + Float.hashCode(this.bottomOffset)) * 31) + Float.hashCode(this.rightOffset)) * 31) + Float.hashCode(this.leftOffset)) * 31) + Float.hashCode(this.topOffset)) * 31) + Float.hashCode(this.boundary)) * 31) + Float.hashCode(this.barSpacePercent)) * 31) + Float.hashCode(this.centerSpace)) * 31) + Boolean.hashCode(this.drawRightLine);
        }

        @NotNull
        public final Builder leftOffset(float leftOffset) {
            this.leftOffset = leftOffset;
            return this;
        }

        @NotNull
        public final Builder rightOffset(float rightOffset) {
            this.rightOffset = rightOffset;
            return this;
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

        @NotNull
        public String toString() {
            return "Builder(context=" + this.context + ", stepTrent=" + this.stepTrent + ", bottomOffset=" + this.bottomOffset + ", rightOffset=" + this.rightOffset + ", leftOffset=" + this.leftOffset + ", topOffset=" + this.topOffset + ", boundary=" + this.boundary + ", barSpacePercent=" + this.barSpacePercent + ", centerSpace=" + this.centerSpace + ", drawRightLine=" + this.drawRightLine + ")";
        }

        @NotNull
        public final Builder topOffset(float topOffset) {
            this.topOffset = topOffset;
            return this;
        }

        public /* synthetic */ Builder(Context context, StepTrent stepTrent, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, stepTrent, (i & 4) != 0 ? oth.a(context, 18.0f) : f, (i & 8) != 0 ? oth.a(context, 64.0f) : f2, (i & 16) != 0 ? oth.a(context, 16.0f) : f3, (i & 32) != 0 ? oth.a(context, 2.0f) : f4, (i & 64) != 0 ? oth.a(context, 2.0f) : f5, (i & 128) != 0 ? 1.0f : f6, (i & 256) != 0 ? oth.a(context, 6.0f) : f7, (i & 512) != 0 ? false : z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrentChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTrentChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.density = jf8.a().getResources().getDisplayMetrics().density;
    }
}
