package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.heytap.health.core.widget.charts.CrossAnalysisChart;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.health.insight.SignsDataContent;
import com.heytap.health.insight.net.DataType;
import com.heytap.health.insight.net.InsightNetConstant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002$.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0010H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u00020\"*\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\"*\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J\u001f\u0010)\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/lc4;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;", "chart", "", "c", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;)V", "Lcom/oplus/aiunit/vision/lc4$a;", "chartData", "crossChart", "g", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/oplus/aiunit/vision/lc4$a;Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;)V", "", "Lcom/github/mikephil/charting/data/BarEntry;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/lc4$a;Lcom/heytap/health/health/insight/DevSignsData;)Ljava/util/List;", "", "rightData", "Lcom/github/mikephil/charting/data/Entry;", "j", "(Lcom/oplus/aiunit/vision/lc4$a;[FLcom/heytap/health/health/insight/DevSignsData;)Ljava/util/List;", "", "values", "f", "(Ljava/util/List;)[F", "", "timeList", "Lkotlin/Pair;", "e", "(Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;", "", "divide", "b", "(FF)F", "d", "minuteValue", "baseTime", "k", "(FJ)J", "crossData", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/health/insight/DevSignsData;)Lcom/oplus/aiunit/vision/lc4$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "maxMinReZero", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCross7DaysChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cross7DaysChartCompat.kt\ncom/heytap/health/insight/crossAna/Cross7DaysChartCompat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1563#2:264\n1634#2,3:265\n1563#2:268\n1634#2,3:269\n1563#2:272\n1634#2,3:273\n1563#2:276\n1634#2,3:277\n1573#2:281\n1604#2,4:282\n1563#2:286\n1634#2,3:287\n1563#2:290\n1634#2,3:291\n230#2,2:294\n230#2,2:296\n1563#2:298\n1634#2,3:299\n1563#2:302\n1634#2,3:303\n1563#2:306\n1634#2,3:307\n1563#2:310\n1634#2,3:311\n1563#2:314\n1634#2,3:315\n1#3:280\n*S KotlinDebug\n*F\n+ 1 Cross7DaysChartCompat.kt\ncom/heytap/health/insight/crossAna/Cross7DaysChartCompat\n*L\n58#1:264\n58#1:265,3\n61#1:268\n61#1:269,3\n132#1:272\n132#1:273,3\n154#1:276\n154#1:277,3\n195#1:281\n195#1:282,4\n212#1:286\n212#1:287,3\n236#1:290\n236#1:291,3\n239#1:294,2\n241#1:296,2\n244#1:298\n244#1:299,3\n245#1:302\n245#1:303,3\n246#1:306\n246#1:307,3\n247#1:310\n247#1:311,3\n248#1:314\n248#1:315,3\n*E\n"})
/* loaded from: classes10.dex */
public final class lc4 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public int maxMinReZero;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/lc4$a;", "", "", "", "timeList", "", "leftData", "", "leftBase", "rightData", "rightBase", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "c", "d", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.lc4$a, reason: from toString */
    public static final /* data */ class ChartData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Long> timeList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> leftData;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Float> leftBase;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Long> rightData;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Long> rightBase;

        public ChartData(@NotNull List<Long> timeList, @NotNull List<Integer> leftData, @NotNull List<Float> leftBase, @NotNull List<Long> rightData, @NotNull List<Long> rightBase) {
            Intrinsics.checkNotNullParameter(timeList, "timeList");
            Intrinsics.checkNotNullParameter(leftData, "leftData");
            Intrinsics.checkNotNullParameter(leftBase, "leftBase");
            Intrinsics.checkNotNullParameter(rightData, "rightData");
            Intrinsics.checkNotNullParameter(rightBase, "rightBase");
            this.timeList = timeList;
            this.leftData = leftData;
            this.leftBase = leftBase;
            this.rightData = rightData;
            this.rightBase = rightBase;
        }

        @NotNull
        public final List<Float> a() {
            return this.leftBase;
        }

        @NotNull
        public final List<Integer> b() {
            return this.leftData;
        }

        @NotNull
        public final List<Long> c() {
            return this.rightBase;
        }

        @NotNull
        public final List<Long> d() {
            return this.rightData;
        }

        @NotNull
        public final List<Long> e() {
            return this.timeList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChartData)) {
                return false;
            }
            ChartData chartData = (ChartData) other;
            return Intrinsics.areEqual(this.timeList, chartData.timeList) && Intrinsics.areEqual(this.leftData, chartData.leftData) && Intrinsics.areEqual(this.leftBase, chartData.leftBase) && Intrinsics.areEqual(this.rightData, chartData.rightData) && Intrinsics.areEqual(this.rightBase, chartData.rightBase);
        }

        public int hashCode() {
            return (((((((this.timeList.hashCode() * 31) + this.leftData.hashCode()) * 31) + this.leftBase.hashCode()) * 31) + this.rightData.hashCode()) * 31) + this.rightBase.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChartData(timeList=" + this.timeList + ", leftData=" + this.leftData + ", leftBase=" + this.leftBase + ", rightData=" + this.rightData + ", rightBase=" + this.rightBase + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lc4$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            return w0h.h(com.heytap.health.health.impl.R$plurals.health_insight_score, (int) value);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lc4$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCross7DaysChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cross7DaysChartCompat.kt\ncom/heytap/health/insight/crossAna/Cross7DaysChartCompat$setChartData$4$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,263:1\n1742#2,6:264\n*S KotlinDebug\n*F\n+ 1 Cross7DaysChartCompat.kt\ncom/heytap/health/insight/crossAna/Cross7DaysChartCompat$setChartData$4$1\n*L\n84#1:264,6\n*E\n"})
    public static final class d extends ValueFormatter {
        public final /* synthetic */ ChartData b;

        public d(ChartData chartData) {
            this.b = chartData;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Intrinsics.checkNotNullParameter(axis, "axis");
            float[] mEntries = axis.mEntries;
            Intrinsics.checkNotNullExpressionValue(mEntries, "mEntries");
            int length = mEntries.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (mEntries[i] == value) {
                    break;
                }
                i++;
            }
            String strC = z45.C(lc4.this.k(value, this.b.e().get(i).longValue()));
            Intrinsics.checkNotNullExpressionValue(strC, "xxHxxM(...)");
            return strC;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lc4$e", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends ValueFormatter {
        public final /* synthetic */ ChartData a;

        public e(ChartData chartData) {
            this.a = chartData;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            LocalDate localDateMinusDays = z45.t(((Number) CollectionsKt.last((List) this.a.e())).longValue()).plusDays(1L).minusDays((long) (7 - (1 + value)));
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jX = z45.x(localDateMinusDays);
            return value == 0.0f ? vgp.e(jX) : vgp.c(jX);
        }
    }

    public final float b(float f, float f2) {
        float f3 = f / f2;
        if (f % f2 == 0.0f) {
            f3++;
        }
        return ((float) Math.ceil(f3)) * f2;
    }

    public final void c(@NotNull DevSignsData devSignsData, @NotNull CrossAnalysisChart chart) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Intrinsics.checkNotNullParameter(chart, "chart");
        ChartData chartDataH = h(devSignsData);
        if (chartDataH == null) {
            return;
        }
        g(devSignsData, chartDataH, chart);
    }

    public final float d(float f, float f2) {
        float f3 = f / f2;
        if (f % f2 == 0.0f) {
            f3--;
        }
        return ((float) Math.floor(f3)) * f2;
    }

    public final Pair<float[], float[]> e(List<Long> timeList, List<Long> values) {
        List<Long> list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(Float.valueOf(z45.w(((Number) obj).longValue() - timeList.get(i).longValue())));
            i = i2;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        float fD = d(fFloatValue, 30.0f);
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue2 = ((Number) it2.next()).floatValue();
        while (it2.hasNext()) {
            fFloatValue2 = Math.max(fFloatValue2, ((Number) it2.next()).floatValue());
        }
        float fB = b(fFloatValue2, 30.0f);
        this.maxMinReZero = (int) fB;
        f2b.o("Cross7DaysChartCompat", "getInSleepAxisValues relativeMins:" + arrayList + ", maxMin:" + fB);
        float[] fArr = {0.0f, Math.abs(fD - fB)};
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Float.valueOf(Math.abs(((Number) it3.next()).floatValue() - fB)));
        }
        Pair<float[], float[]> pair = TuplesKt.to(CollectionsKt.toFloatArray(arrayList2), fArr);
        String string = Arrays.toString(pair.getFirst());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = Arrays.toString(pair.getSecond());
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        f2b.o("Cross7DaysChartCompat", "getInSleepAxisValues entries:" + string + ", yAxis:" + string2);
        return pair;
    }

    public final float[] f(List<Integer> values) {
        Iterator<T> it = values.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue = ((Number) it.next()).intValue();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (iIntValue < iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        float f = 0;
        float fB = (int) b(iIntValue, 10.0f);
        return new float[]{f, (fB + f) / 2, fB};
    }

    public final void g(DevSignsData devSignsData, ChartData chartData, CrossAnalysisChart crossChart) {
        List<Long> listE = chartData.e();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(z45.u(((Number) it.next()).longValue()));
        }
        f2b.o("Cross7DaysChartCompat", "setChartData,date:" + arrayList);
        List<Long> listD = chartData.d();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        Iterator<T> it2 = listD.iterator();
        while (it2.hasNext()) {
            arrayList2.add(z45.u(((Number) it2.next()).longValue()));
        }
        f2b.o("Cross7DaysChartCompat", "setChartData,sleepInTime:" + arrayList2);
        YAxis axisLeft = crossChart.getAxisLeft();
        float[] fArrF = f(chartData.b());
        axisLeft.setAxisMinimum(ArraysKt.first(fArrF));
        axisLeft.setAxisMaximum(ArraysKt.last(fArrF));
        crossChart.setYAxisLeftValues(fArrF);
        axisLeft.setValueFormatter(new c());
        crossChart.setLeftYAxisValueOffsets(-10.0f, 10.0f);
        Pair<float[], float[]> pairE = e(chartData.e(), chartData.d());
        float[] fArrComponent1 = pairE.component1();
        float[] fArrComponent2 = pairE.component2();
        YAxis axisRight = crossChart.getAxisRight();
        axisRight.setAxisMinimum(ArraysKt.first(fArrComponent2));
        axisRight.setAxisMaximum(ArraysKt.last(fArrComponent2));
        crossChart.setYAxisRightValues(fArrComponent2);
        axisRight.setValueFormatter(new d(chartData));
        long jLongValue = ((Number) CollectionsKt.last((List) chartData.c())).longValue();
        long jM = z45.m(System.currentTimeMillis()) + TimeUnit.MINUTES.toMillis(jLongValue);
        float fAbs = Math.abs(jLongValue - this.maxMinReZero);
        String strC = z45.C(jM);
        Intrinsics.checkNotNullExpressionValue(strC, "xxHxxM(...)");
        crossChart.addRightHighlightLimitLine(fAbs, strC);
        float fAbs2 = Math.abs(TimeUnit.DAYS.toMinutes(1L) - this.maxMinReZero);
        if (fAbs2 > crossChart.getAxisRight().getAxisMinimum() && fAbs2 < crossChart.getAxisRight().getAxisMaximum()) {
            String strC2 = z45.C(z45.m(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(strC2, "xxHxxM(...)");
            crossChart.addRightNormalLimitLine(fAbs2, strC2);
        }
        crossChart.setRightYAxisValueOffsets(-10.0f, 10.0f);
        crossChart.getXAxis().setValueFormatter(new e(chartData));
        crossChart.setCombinedData(i(chartData, devSignsData), j(chartData, fArrComponent1, devSignsData));
    }

    public final ChartData h(DevSignsData crossData) {
        SignsDataContent signsDataContent = crossData.getSignsDataContent();
        Intrinsics.checkNotNull(signsDataContent);
        List<String> timeList = signsDataContent.getTimeList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(timeList, 10));
        Iterator<T> it = timeList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        SignsDataContent signsDataContent2 = crossData.getSignsDataContent();
        Intrinsics.checkNotNull(signsDataContent2);
        List<DevSingleSigns> details = signsDataContent2.getDetails();
        for (DevSingleSigns devSingleSigns : details) {
            if (devSingleSigns.getSignsDataType() == DataType.SCORE.getType()) {
                for (DevSingleSigns devSingleSigns2 : details) {
                    if (devSingleSigns2.getSignsDataType() != devSingleSigns.getSignsDataType()) {
                        try {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                LocalDate localDateMinusDays = z45.t(((Number) it2.next()).longValue()).minusDays(1L);
                                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                                arrayList2.add(Long.valueOf(z45.m(z45.x(localDateMinusDays))));
                            }
                            List<String> valueList = devSingleSigns.getValueList();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueList, 10));
                            Iterator<T> it3 = valueList.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(Integer.valueOf(Integer.parseInt((String) it3.next())));
                            }
                            List<String> baseLines = devSingleSigns.getBaseLines();
                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baseLines, 10));
                            Iterator<T> it4 = baseLines.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(Float.valueOf(Float.parseFloat((String) it4.next())));
                            }
                            List<String> valueList2 = devSingleSigns2.getValueList();
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueList2, 10));
                            Iterator<T> it5 = valueList2.iterator();
                            while (it5.hasNext()) {
                                arrayList5.add(Long.valueOf(Long.parseLong((String) it5.next())));
                            }
                            List<String> baseLines2 = devSingleSigns2.getBaseLines();
                            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baseLines2, 10));
                            Iterator<T> it6 = baseLines2.iterator();
                            while (it6.hasNext()) {
                                arrayList6.add(Long.valueOf(Long.parseLong((String) it6.next())));
                            }
                            return new ChartData(arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
                        } catch (Exception e2) {
                            f2b.g("Cross7DaysChartCompat", "isDataRight net data is wrong:" + e2.getMessage());
                            return null;
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<BarEntry> i(ChartData chartData, DevSignsData devSignsData) {
        boolean z;
        long jLongValue = ((Number) CollectionsKt.last((List) chartData.e())).longValue();
        IntRange intRangeUntil = RangesKt.until(0, 7);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            LocalDate localDateMinusDays = z45.t(jLongValue).minusDays(7 - (iNextInt + 1));
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            int iIndexOf = chartData.e().indexOf(Long.valueOf(z45.x(localDateMinusDays)));
            int iIntValue = iIndexOf == -1 ? -1 : chartData.b().get(iIndexOf).intValue();
            float f = iNextInt;
            float f2 = iIndexOf == -1 ? -99.0f : iIntValue;
            if (iIntValue == -1) {
                z = false;
            } else {
                z = true;
                if (Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.CROSS_CODE_SLEEP_IN_LOW.getKey())) {
                    if (iIntValue < chartData.a().get(iIndexOf).floatValue()) {
                    }
                } else if (iIntValue > chartData.a().get(iIndexOf).floatValue()) {
                }
            }
            arrayList.add(new BarEntry(f, f2, Boolean.valueOf(z)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Entry> j(ChartData chartData, float[] rightData, DevSignsData devSignsData) {
        boolean z;
        long jLongValue = ((Number) CollectionsKt.last((List) chartData.e())).longValue();
        IntRange intRangeUntil = RangesKt.until(0, 7);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            LocalDate localDateMinusDays = z45.t(jLongValue).minusDays(7 - (iNextInt + 1));
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            int iIndexOf = chartData.e().indexOf(Long.valueOf(z45.x(localDateMinusDays)));
            float f = iIndexOf == -1 ? -1.0f : rightData[iIndexOf];
            float f2 = iNextInt;
            float f3 = iIndexOf == -1 ? -99.0f : f;
            if (f == -1.0f) {
                z = false;
            } else {
                z = true;
                if (Intrinsics.areEqual(devSignsData.getCode(), InsightNetConstant.CROSS_CODE_SLEEP_IN_LOW.getKey())) {
                    if (f < Math.abs(chartData.c().get(iIndexOf).longValue() - this.maxMinReZero)) {
                    }
                } else if (f > Math.abs(chartData.c().get(iIndexOf).longValue() - this.maxMinReZero)) {
                }
            }
            arrayList.add(new Entry(f2, f3, Boolean.valueOf(z)));
        }
        return arrayList;
    }

    public final long k(float minuteValue, long baseTime) {
        return TimeUnit.MINUTES.toMillis((long) (this.maxMinReZero - minuteValue)) + baseTime;
    }
}
