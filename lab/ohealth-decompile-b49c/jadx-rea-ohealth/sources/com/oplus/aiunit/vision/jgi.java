package com.oplus.aiunit.vision;

import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.insight.net.DataType;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/jgi;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "chart", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/SignsCombinedChart;)V", "signsChart", "Lcom/oplus/aiunit/vision/jgi$a;", "chartData", "e", "(Lcom/heytap/health/core/widget/charts/SignsCombinedChart;Lcom/oplus/aiunit/vision/jgi$a;)V", "", "startIndex", "", "b", "(ILcom/oplus/aiunit/vision/jgi$a;)[I", "", "values", "", "c", "(Ljava/util/List;)[F", "", "baseLines", "Lkotlin/Pair;", "d", "(Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;", "f", "(Lcom/heytap/health/health/insight/DevSignsData;)Lcom/oplus/aiunit/vision/jgi$a;", "Ljava/util/List;", "wristYAxis", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignsChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignsChartCompat.kt\ncom/heytap/health/insight/signs/SignsChartCompat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1573#2:214\n1604#2,4:215\n1878#2,3:224\n1878#2,3:228\n230#2,2:231\n1563#2:233\n1634#2,3:234\n230#2,2:237\n230#2,2:239\n1563#2:241\n1634#2,3:242\n1563#2:245\n1634#2,3:246\n1563#2:249\n1634#2,3:250\n1563#2:253\n1634#2,3:254\n1563#2:257\n1634#2,3:258\n1563#2:261\n1634#2,3:262\n11368#3:219\n11494#3,4:220\n1#4:227\n*S KotlinDebug\n*F\n+ 1 SignsChartCompat.kt\ncom/heytap/health/insight/signs/SignsChartCompat\n*L\n112#1:214\n112#1:215,4\n140#1:224,3\n166#1:228,3\n178#1:231,2\n186#1:233\n186#1:234,3\n189#1:237,2\n191#1:239,2\n195#1:241\n195#1:242,3\n196#1:245\n196#1:246,3\n197#1:249\n197#1:250,3\n198#1:253\n198#1:254,3\n199#1:257\n199#1:258,3\n200#1:261\n200#1:262,3\n120#1:219\n120#1:220,4\n*E\n"})
/* loaded from: classes10.dex */
public final class jgi {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> wristYAxis = CollectionsKt.listOf((Object[]) new Integer[]{2, 4, 6, 8});

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/jgi$a;", "", "", "", "timeList", "", "leftData", "", "leftBase", "leftSafeUpper", "rightData", "rightBase", "rightSafeUpper", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "f", "()Ljava/util/List;", "b", "c", "getLeftBase", "d", "e", "g", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jgi$a, reason: from toString */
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
        public final List<Float> leftSafeUpper;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Float> rightData;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Float> rightBase;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Float> rightSafeUpper;

        public ChartData(@NotNull List<Long> timeList, @NotNull List<Integer> leftData, @NotNull List<Float> leftBase, @NotNull List<Float> leftSafeUpper, @NotNull List<Float> rightData, @NotNull List<Float> rightBase, @NotNull List<Float> rightSafeUpper) {
            Intrinsics.checkNotNullParameter(timeList, "timeList");
            Intrinsics.checkNotNullParameter(leftData, "leftData");
            Intrinsics.checkNotNullParameter(leftBase, "leftBase");
            Intrinsics.checkNotNullParameter(leftSafeUpper, "leftSafeUpper");
            Intrinsics.checkNotNullParameter(rightData, "rightData");
            Intrinsics.checkNotNullParameter(rightBase, "rightBase");
            Intrinsics.checkNotNullParameter(rightSafeUpper, "rightSafeUpper");
            this.timeList = timeList;
            this.leftData = leftData;
            this.leftBase = leftBase;
            this.leftSafeUpper = leftSafeUpper;
            this.rightData = rightData;
            this.rightBase = rightBase;
            this.rightSafeUpper = rightSafeUpper;
        }

        @NotNull
        public final List<Integer> a() {
            return this.leftData;
        }

        @NotNull
        public final List<Float> b() {
            return this.leftSafeUpper;
        }

        @NotNull
        public final List<Float> c() {
            return this.rightBase;
        }

        @NotNull
        public final List<Float> d() {
            return this.rightData;
        }

        @NotNull
        public final List<Float> e() {
            return this.rightSafeUpper;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChartData)) {
                return false;
            }
            ChartData chartData = (ChartData) other;
            return Intrinsics.areEqual(this.timeList, chartData.timeList) && Intrinsics.areEqual(this.leftData, chartData.leftData) && Intrinsics.areEqual(this.leftBase, chartData.leftBase) && Intrinsics.areEqual(this.leftSafeUpper, chartData.leftSafeUpper) && Intrinsics.areEqual(this.rightData, chartData.rightData) && Intrinsics.areEqual(this.rightBase, chartData.rightBase) && Intrinsics.areEqual(this.rightSafeUpper, chartData.rightSafeUpper);
        }

        @NotNull
        public final List<Long> f() {
            return this.timeList;
        }

        public int hashCode() {
            return (((((((((((this.timeList.hashCode() * 31) + this.leftData.hashCode()) * 31) + this.leftBase.hashCode()) * 31) + this.leftSafeUpper.hashCode()) * 31) + this.rightData.hashCode()) * 31) + this.rightBase.hashCode()) * 31) + this.rightSafeUpper.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChartData(timeList=" + this.timeList + ", leftData=" + this.leftData + ", leftBase=" + this.leftBase + ", leftSafeUpper=" + this.leftSafeUpper + ", rightData=" + this.rightData + ", rightBase=" + this.rightBase + ", rightSafeUpper=" + this.rightSafeUpper + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/jgi$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            if (value == 0.0f) {
                return w0h.j(com.heytap.health.health.impl.R$string.health_insight_wrist_base_line);
            }
            if (value > 0.0f) {
                return "+" + ((int) value) + "°C";
            }
            return "-" + ((int) Math.abs(value)) + "°C";
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/jgi$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends ValueFormatter {
        public final /* synthetic */ int a;
        public final /* synthetic */ ChartData b;

        public d(int i, ChartData chartData) {
            this.a = i;
            this.b = chartData;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            String strJ;
            int i = ((int) value) - this.a;
            ChartData chartData = this.b;
            if (i >= 0) {
                long jLongValue = chartData.f().get(i).longValue();
                strJ = Intrinsics.areEqual(z45.t(jLongValue), LocalDate.now()) ? w0h.j(com.heytap.health.base.R$string.lib_base_today_short_text) : z45.a(jLongValue);
            } else {
                strJ = "";
            }
            Intrinsics.checkNotNullExpressionValue(strJ, "let(...)");
            return strJ;
        }
    }

    public final void a(@NotNull DevSignsData devSignsData, @NotNull SignsCombinedChart chart) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Intrinsics.checkNotNullParameter(chart, "chart");
        e(chart, f(devSignsData));
    }

    public final int[] b(int startIndex, ChartData chartData) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : chartData.a()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((Number) obj).intValue() > chartData.b().get(i).floatValue() && chartData.d().get(i).floatValue() > chartData.e().get(i).floatValue()) {
                arrayList.add(Integer.valueOf(i + startIndex));
            }
            i = i2;
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public final float[] c(List<Integer> values) {
        List<Integer> list = values;
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue = ((Number) it.next()).intValue();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (iIntValue > iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue3 = ((Number) it2.next()).intValue();
        while (it2.hasNext()) {
            int iIntValue4 = ((Number) it2.next()).intValue();
            if (iIntValue3 < iIntValue4) {
                iIntValue3 = iIntValue4;
            }
        }
        return new float[]{RangesKt.coerceAtLeast(((iIntValue - 10) / 10) * 10, 0), RangesKt.coerceAtLeast(((iIntValue3 + 10) / 10) * 10, 1)};
    }

    public final Pair<float[], float[]> d(List<Float> values, List<Float> baseLines) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : values) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue() - baseLines.get(i).floatValue();
            if (fFloatValue > ((Number) CollectionsKt.last((List) this.wristYAxis)).intValue()) {
                fFloatValue = ((Number) CollectionsKt.last((List) this.wristYAxis)).intValue();
            } else if (fFloatValue < ((Number) CollectionsKt.last((List) this.wristYAxis)).intValue() * (-1)) {
                fFloatValue = -((Number) CollectionsKt.last((List) this.wristYAxis)).intValue();
            }
            arrayList.add(Float.valueOf(fFloatValue));
            i = i2;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fAbs = Math.abs(((Number) it.next()).floatValue());
        while (it.hasNext()) {
            fAbs = Math.max(fAbs, Math.abs(((Number) it.next()).floatValue()));
        }
        for (Number number : this.wristYAxis) {
            if (number.intValue() >= fAbs) {
                return TuplesKt.to(CollectionsKt.toFloatArray(arrayList), new float[]{-r6, 0.0f, number.intValue()});
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void e(SignsCombinedChart signsChart, ChartData chartData) {
        f2b.o("SignsChartCompat", "setChartData");
        YAxis axisLeft = signsChart.getAxisLeft();
        float[] fArrC = c(chartData.a());
        int i = 0;
        axisLeft.setAxisMinimum(fArrC[0]);
        axisLeft.setAxisMaximum(fArrC[1]);
        axisLeft.setLabelCount(3, true);
        signsChart.setLeftYAxisValueOffsets(-5.0f, 5.0f);
        Pair<float[], float[]> pairD = d(chartData.d(), chartData.c());
        float[] fArrComponent1 = pairD.component1();
        float[] fArrComponent2 = pairD.component2();
        YAxis axisRight = signsChart.getAxisRight();
        axisRight.setAxisMinimum(fArrComponent2[0]);
        axisRight.setAxisMaximum(fArrComponent2[2]);
        axisRight.setLabelCount(3, true);
        signsChart.setRightYAxisValueOffsets(-5.0f, 5.0f);
        axisRight.removeAllLimitLines();
        LimitLine limitLine = new LimitLine(0.0f, w0h.j(com.heytap.health.health.impl.R$string.health_insight_wrist_base_line));
        limitLine.setLineColor(Color.parseColor("#E1E1E1"));
        limitLine.setLineWidth(0.66f);
        limitLine.setTextColor(Color.parseColor("#66000000"));
        limitLine.enableDashedLine(4.0f, 5.0f, 0.0f);
        limitLine.setTextSize(8.0f);
        axisRight.addLimitLine(limitLine);
        axisRight.setValueFormatter(new c());
        List<Integer> listA = chartData.a();
        int size = 7 - chartData.f().size();
        signsChart.getXAxis().setValueFormatter(new d(size, chartData));
        List<Integer> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new Entry(i2 + size, ((Number) obj).intValue(), chartData.f().get(i2)));
            i2 = i3;
        }
        ArrayList arrayList2 = new ArrayList(fArrComponent1.length);
        int length = fArrComponent1.length;
        int i4 = 0;
        while (i < length) {
            arrayList2.add(new Entry(i4 + size, fArrComponent1[i], chartData.f().get(i4)));
            i++;
            i4++;
        }
        signsChart.setCombinedData(arrayList, arrayList2, signsChart.getAxisLeft().mAxisMaximum, b(size, chartData));
    }

    public final ChartData f(DevSignsData devSignsData) {
        List<String> timeList = devSignsData.getSignsDataContent().getTimeList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(timeList, 10));
        Iterator<T> it = timeList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        List<DevSingleSigns> details = devSignsData.getSignsDataContent().getDetails();
        for (DevSingleSigns devSingleSigns : details) {
            if (devSingleSigns.getSignsDataType() == DataType.SLEEP_HR.getType()) {
                for (DevSingleSigns devSingleSigns2 : details) {
                    if (devSingleSigns2.getSignsDataType() != devSingleSigns.getSignsDataType()) {
                        List<String> valueList = devSingleSigns.getValueList();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueList, 10));
                        Iterator<T> it2 = valueList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                        }
                        List<String> baseLines = devSingleSigns.getBaseLines();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baseLines, 10));
                        Iterator<T> it3 = baseLines.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(Float.valueOf(Float.parseFloat((String) it3.next())));
                        }
                        List<String> safeUpperLimits = devSingleSigns.getSafeUpperLimits();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(safeUpperLimits, 10));
                        Iterator<T> it4 = safeUpperLimits.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(Float.valueOf(Float.parseFloat((String) it4.next())));
                        }
                        List<String> valueList2 = devSingleSigns2.getValueList();
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueList2, 10));
                        Iterator<T> it5 = valueList2.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(Float.valueOf(Float.parseFloat((String) it5.next())));
                        }
                        List<String> baseLines2 = devSingleSigns2.getBaseLines();
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baseLines2, 10));
                        Iterator<T> it6 = baseLines2.iterator();
                        while (it6.hasNext()) {
                            arrayList6.add(Float.valueOf(Float.parseFloat((String) it6.next())));
                        }
                        List<String> safeUpperLimits2 = devSingleSigns2.getSafeUpperLimits();
                        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(safeUpperLimits2, 10));
                        Iterator<T> it7 = safeUpperLimits2.iterator();
                        while (it7.hasNext()) {
                            arrayList7.add(Float.valueOf(Float.parseFloat((String) it7.next())));
                        }
                        return new ChartData(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
