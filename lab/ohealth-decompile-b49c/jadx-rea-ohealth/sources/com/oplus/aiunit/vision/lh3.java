package com.oplus.aiunit.vision;

import android.graphics.drawable.GradientDrawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.google.gson.Gson;
import com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.heytap.health.insight.constant.Constant$ChartDataType;
import com.heytap.health.insight.net.Axis;
import com.heytap.health.insight.net.AxisValue;
import com.heytap.health.insight.net.BarDataAttr;
import com.heytap.health.insight.net.Data;
import com.heytap.health.insight.net.FillDrawable;
import com.heytap.health.insight.net.LimitValue;
import com.heytap.health.insight.net.LineDataAttr;
import com.heytap.health.insight.net.SignsChartBean;
import com.heytap.health.insight.net.StackValues;
import com.heytap.health.insight.net.Value;
import com.heytap.health.insight.newChart.InsightChartHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\fJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/lh3;", "", "<init>", "()V", "Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;", "chart", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;)V", "Lcom/heytap/health/insight/net/SignsChartBean;", "devSignsData", "f", "(Lcom/heytap/health/insight/net/SignsChartBean;Lcom/heytap/health/core/widget/charts/ControllableOffsetCombinedChart;)V", "chartData", "combinedChart", "q", "Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "", "Lcom/heytap/health/insight/net/Data;", "dataList", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/core/widget/charts/SignsCombinedChart;Ljava/util/List;)V", "Lcom/github/mikephil/charting/data/LineDataSet;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Lcom/heytap/health/core/widget/charts/SignsCombinedChart;)Ljava/util/List;", "Lcom/github/mikephil/charting/data/BarDataSet;", "g", "data", "lineDataSet", "d", "(Lcom/heytap/health/insight/net/Data;Lcom/github/mikephil/charting/data/LineDataSet;)V", "signsCombinedChart", "c", "(Lcom/heytap/health/insight/net/Data;Lcom/heytap/health/core/widget/charts/SignsCombinedChart;)V", "", "attr", "Lcom/heytap/health/insight/net/LineDataAttr;", TtmlNode.TAG_P, "(Ljava/lang/String;)Lcom/heytap/health/insight/net/LineDataAttr;", "Lcom/heytap/health/insight/net/BarDataAttr;", "o", "(Ljava/lang/String;)Lcom/heytap/health/insight/net/BarDataAttr;", "", "n", "(Lcom/heytap/health/insight/net/Data;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/github/mikephil/charting/data/CombinedData;", "r", "(Lcom/github/mikephil/charting/data/CombinedData;)V", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/insight/newChart/InsightChartHelper;", "chartHelper", "Lcom/google/gson/Gson;", "b", "j", "()Lcom/google/gson/Gson;", "gson", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombinedChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1563#2:243\n1634#2,3:244\n1563#2:247\n1634#2,3:248\n1563#2:251\n1634#2,3:252\n1869#2,2:255\n774#2:258\n865#2,2:259\n1563#2:261\n1634#2,2:262\n1563#2:264\n1634#2,3:265\n1563#2:268\n1634#2,3:269\n1056#2:272\n1636#2:273\n774#2:274\n865#2,2:275\n1563#2:277\n1634#2,2:278\n1563#2:280\n1634#2,2:281\n1563#2:283\n1634#2,3:284\n1636#2:287\n1563#2:288\n1634#2,2:289\n1563#2:291\n1634#2,3:292\n1636#2:295\n1056#2:296\n1636#2:297\n1#3:257\n*S KotlinDebug\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat\n*L\n67#1:243\n67#1:244,3\n92#1:247\n92#1:248,3\n99#1:251\n99#1:252,3\n107#1:255,2\n154#1:258\n154#1:259,2\n157#1:261\n157#1:262,2\n158#1:264\n158#1:265,3\n159#1:268\n159#1:269,3\n161#1:272\n157#1:273\n170#1:274\n170#1:275,2\n171#1:277\n171#1:278,2\n172#1:280\n172#1:281,2\n174#1:283\n174#1:284,3\n172#1:287\n177#1:288\n177#1:289,2\n179#1:291\n179#1:292,3\n177#1:295\n183#1:296\n171#1:297\n*E\n"})
/* loaded from: classes10.dex */
public final class lh3 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy chartHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jh3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return lh3.e();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kh3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return lh3.k();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat\n*L\n1#1,328:1\n183#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Float.valueOf(((BarEntry) t).getX()), Float.valueOf(((BarEntry) t2).getX()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat\n*L\n1#1,328:1\n161#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Float.valueOf(((Entry) t).getX()), Float.valueOf(((Entry) t2).getX()));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lh3$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCombinedChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n295#2,2:243\n*S KotlinDebug\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$1$1$1\n*L\n78#1:243,2\n*E\n"})
    public static final class d extends ValueFormatter {
        public final /* synthetic */ AxisValue a;

        public d(AxisValue axisValue) {
            this.a = axisValue;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Object next;
            String desc;
            List<Value> values = this.a.getValues();
            if (values != null) {
                Iterator<T> it = values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Value) next).getValue() == value) {
                        break;
                    }
                }
                Value value2 = (Value) next;
                if (value2 != null && (desc = value2.getDesc()) != null) {
                    return desc;
                }
            }
            return String.valueOf(value);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lh3$e", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCombinedChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$2$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n295#2,2:243\n*S KotlinDebug\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$2$1$3\n*L\n111#1:243,2\n*E\n"})
    public static final class e extends ValueFormatter {
        public final /* synthetic */ AxisValue a;

        public e(AxisValue axisValue) {
            this.a = axisValue;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Object next;
            String desc;
            List<Value> values = this.a.getValues();
            if (values != null) {
                Iterator<T> it = values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Value) next).getValue() == value) {
                        break;
                    }
                }
                Value value2 = (Value) next;
                if (value2 != null && (desc = value2.getDesc()) != null) {
                    return desc;
                }
            }
            return String.valueOf(value);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/lh3$f", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCombinedChartCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n295#2,2:243\n*S KotlinDebug\n*F\n+ 1 CombinedChartCompat.kt\ncom/heytap/health/insight/newChart/CombinedChartCompat$setCombinedChartData$3$1\n*L\n124#1:243,2\n*E\n"})
    public static final class f extends ValueFormatter {
        public final /* synthetic */ AxisValue a;

        public f(AxisValue axisValue) {
            this.a = axisValue;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            List<Value> values;
            Object next;
            String desc;
            AxisValue axisValue = this.a;
            if (axisValue == null || (values = axisValue.getValues()) == null) {
                return "";
            }
            Iterator<T> it = values.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Value) next).getValue() == value) {
                    break;
                }
            }
            Value value2 = (Value) next;
            return (value2 == null || (desc = value2.getDesc()) == null) ? "" : desc;
        }
    }

    public static final InsightChartHelper e() {
        return new InsightChartHelper();
    }

    public static final Gson k() {
        return new Gson();
    }

    public final void c(Data data, SignsCombinedChart signsCombinedChart) {
        BarDataAttr barDataAttrO;
        String attrs = data.getAttrs();
        if (attrs == null || (barDataAttrO = o(attrs)) == null) {
            return;
        }
        signsCombinedChart.setBarRadius(o96.a(barDataAttrO.getBarRadius()));
    }

    public final void d(Data data, LineDataSet lineDataSet) {
        LineDataAttr lineDataAttrP;
        String attrs = data.getAttrs();
        if (attrs == null || (lineDataAttrP = p(attrs)) == null || lineDataAttrP.getFillDrawable() == null) {
            return;
        }
        lineDataSet.setDrawFilled(true);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        FillDrawable fillDrawable = lineDataAttrP.getFillDrawable();
        Intrinsics.checkNotNull(fillDrawable);
        int startColor = (int) fillDrawable.getStartColor();
        FillDrawable fillDrawable2 = lineDataAttrP.getFillDrawable();
        Intrinsics.checkNotNull(fillDrawable2);
        lineDataSet.setFillDrawable(new GradientDrawable(orientation, new int[]{startColor, (int) fillDrawable2.getEndColor()}));
    }

    public final void f(@NotNull SignsChartBean devSignsData, @NotNull ControllableOffsetCombinedChart chart) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Intrinsics.checkNotNullParameter(chart, "chart");
        q(devSignsData, chart);
    }

    public final List<BarDataSet> g(List<Data> dataList, SignsCombinedChart chart) {
        Collection collectionListOf;
        BarEntry barEntry;
        List<com.heytap.health.insight.net.Entry> entries;
        if (dataList == null) {
            return null;
        }
        ArrayList<Data> arrayList = new ArrayList();
        for (Object obj : dataList) {
            Data data = (Data) obj;
            if (m(data) && (entries = data.getEntries()) != null && !entries.isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Data data2 : arrayList) {
            List<com.heytap.health.insight.net.Entry> entries2 = data2.getEntries();
            Intrinsics.checkNotNull(entries2);
            List<com.heytap.health.insight.net.Entry> list = entries2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.heytap.health.insight.net.Entry entry : list) {
                if (n(data2)) {
                    float x = entry.getX();
                    List<StackValues> ys = entry.getYs();
                    Intrinsics.checkNotNull(ys);
                    List<StackValues> list2 = ys;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(Float.valueOf(((StackValues) it.next()).getValue()));
                    }
                    barEntry = new BarEntry(x, CollectionsKt.toFloatArray(arrayList4));
                } else {
                    barEntry = new BarEntry(entry.getX(), entry.getY());
                }
                arrayList3.add(barEntry);
            }
            List<com.heytap.health.insight.net.Entry> entries3 = data2.getEntries();
            Intrinsics.checkNotNull(entries3);
            List<com.heytap.health.insight.net.Entry> list3 = entries3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (com.heytap.health.insight.net.Entry entry2 : list3) {
                if (n(data2)) {
                    List<StackValues> ys2 = entry2.getYs();
                    Intrinsics.checkNotNull(ys2);
                    List<StackValues> list4 = ys2;
                    collectionListOf = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        collectionListOf.add(Integer.valueOf((int) ((StackValues) it2.next()).getColor()));
                    }
                } else {
                    collectionListOf = CollectionsKt.listOf(Integer.valueOf((int) entry2.getColor()));
                }
                arrayList5.add(collectionListOf);
            }
            BarDataSet barDataSet = chart.getBarDataSet(CollectionsKt.sortedWith(arrayList3, new b()), i().a(data2.getAxisDependency()), CollectionsKt.flatten(arrayList5));
            c(data2, chart);
            arrayList2.add(barDataSet);
        }
        return arrayList2;
    }

    public final List<LineDataSet> h(List<Data> dataList, SignsCombinedChart chart) {
        List<com.heytap.health.insight.net.Entry> entries;
        if (dataList == null) {
            return null;
        }
        ArrayList<Data> arrayList = new ArrayList();
        for (Object obj : dataList) {
            Data data = (Data) obj;
            if (data.getType() == Constant$ChartDataType.LINE.getType() && (entries = data.getEntries()) != null && !entries.isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Data data2 : arrayList) {
            List<com.heytap.health.insight.net.Entry> entries2 = data2.getEntries();
            Intrinsics.checkNotNull(entries2);
            List<com.heytap.health.insight.net.Entry> list = entries2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.heytap.health.insight.net.Entry entry : list) {
                arrayList3.add(new Entry(entry.getX(), entry.getY()));
            }
            List<com.heytap.health.insight.net.Entry> entries3 = data2.getEntries();
            Intrinsics.checkNotNull(entries3);
            List<com.heytap.health.insight.net.Entry> list2 = entries3;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList4.add(Integer.valueOf((int) ((com.heytap.health.insight.net.Entry) it.next()).getColor()));
            }
            LineDataSet lineDataSet = chart.getLineDataSet(CollectionsKt.sortedWith(arrayList3, new c()), i().a(data2.getAxisDependency()), (int) data2.getColor(), arrayList4);
            d(data2, lineDataSet);
            arrayList2.add(lineDataSet);
        }
        return arrayList2;
    }

    public final InsightChartHelper i() {
        return (InsightChartHelper) this.chartHelper.getValue();
    }

    public final Gson j() {
        return (Gson) this.gson.getValue();
    }

    public final void l(@NotNull ControllableOffsetCombinedChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setAxisMinimum(0.0f);
        CombinedData combinedData = new CombinedData();
        r(combinedData);
        chart.setData(combinedData);
    }

    public final boolean m(Data data) {
        return data.getType() == Constant$ChartDataType.BAR.getType() || n(data);
    }

    public final boolean n(Data data) {
        return data.getType() == Constant$ChartDataType.STACKED_BAR.getType();
    }

    public final BarDataAttr o(String attr) {
        if (attr != null) {
            try {
                return (BarDataAttr) j().fromJson(attr, BarDataAttr.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final LineDataAttr p(String attr) {
        if (attr != null) {
            try {
                return (LineDataAttr) j().fromJson(attr, LineDataAttr.class);
            } catch (Exception e2) {
                f2b.g("InsightCombinedChartCompat", "parseLineAttr error:" + e2.getMessage());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(SignsChartBean chartData, ControllableOffsetCombinedChart combinedChart) {
        float[] floatArray;
        List listSorted;
        float[] floatArray2;
        f2b.c("InsightCombinedChartCompat", "setCombinedChartData " + chartData);
        Axis axis = chartData.getAxis();
        AxisValue left = axis != null ? axis.getLeft() : null;
        combinedChart.getAxisLeft().setEnabled(left != null);
        if (left != null) {
            YAxis axisLeft = combinedChart.getAxisLeft();
            List<Value> values = left.getValues();
            if (values != null) {
                List<Value> list = values;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(((Value) it.next()).getValue()));
                }
                listSorted = CollectionsKt.sorted(arrayList);
            } else {
                listSorted = null;
            }
            axisLeft.setAxisMinimum(left.getMin());
            axisLeft.setAxisMaximum(left.getMax());
            if (listSorted == null || (floatArray2 = CollectionsKt.toFloatArray(listSorted)) == null) {
                floatArray2 = new float[]{left.getMin(), (left.getMin() + left.getMax()) / 2, left.getMax()};
            }
            combinedChart.setYAxisLeftValues(floatArray2);
            combinedChart.setLeftYAxisValueOffsets(-5.0f, 5.0f);
            axisLeft.setValueFormatter(new d(left));
        }
        Axis axis2 = chartData.getAxis();
        AxisValue right = axis2 != null ? axis2.getRight() : null;
        combinedChart.getAxisRight().setEnabled(right != null);
        if (right != null) {
            YAxis axisRight = combinedChart.getAxisRight();
            axisRight.setAxisMinimum(right.getMin());
            axisRight.setAxisMaximum(right.getMax());
            List<Value> values2 = right.getValues();
            if (values2 != null) {
                List<Value> list2 = values2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Float.valueOf(((Value) it2.next()).getValue()));
                }
                List listSorted2 = CollectionsKt.sorted(arrayList2);
                if (listSorted2 == null || (floatArray = CollectionsKt.toFloatArray(listSorted2)) == null) {
                    floatArray = new float[]{right.getMin(), (right.getMin() + right.getMax()) / 2, right.getMax()};
                }
                combinedChart.setYAxisRightValues(floatArray);
                combinedChart.setRightYAxisValueOffsets(-5.0f, 5.0f);
                axisRight.removeAllLimitLines();
                List<LimitValue> limits = right.getLimits();
                if (limits != null) {
                    List<LimitValue> list3 = limits;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (LimitValue limitValue : list3) {
                        LimitLine limitLine = new LimitLine(limitValue.getValue(), limitValue.getDesc());
                        limitLine.setLineColor((int) limitValue.getLineColor());
                        limitLine.setLineWidth(0.66f);
                        limitLine.setTextColor((int) limitValue.getTextColor());
                        limitLine.enableDashedLine(4.0f, 5.0f, 0.0f);
                        limitLine.setTextSize(8.0f);
                        arrayList3.add(limitLine);
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        axisRight.addLimitLine((LimitLine) it3.next());
                    }
                }
                axisRight.setValueFormatter(new e(right));
            }
        }
        XAxis xAxis = combinedChart.getXAxis();
        Axis axis3 = chartData.getAxis();
        AxisValue x = axis3 != null ? axis3.getX() : null;
        xAxis.setAxisMinimum((x != null ? x.getMin() : 0.0f) - 0.5f);
        xAxis.setAxisMaximum((x != null ? x.getMax() : 6.0f) + 0.5f);
        xAxis.setValueFormatter(new f(x));
        if (combinedChart instanceof SignsCombinedChart) {
            s((SignsCombinedChart) combinedChart, chartData.getDataSet());
        }
    }

    public final void r(CombinedData data) {
        data.setData(new LineData(new LineDataSet(CollectionsKt.listOf(new Entry(-1.0f, 0.0f)), "")));
        data.setData(new BarData(new BarDataSet(CollectionsKt.listOf(new BarEntry(-1.0f, 0.0f)), "")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(SignsCombinedChart chart, List<Data> dataList) {
        List<LineDataSet> listH = h(dataList, chart);
        List<BarDataSet> listG = g(dataList, chart);
        CombinedData combinedData = new CombinedData();
        List<LineDataSet> list = listH;
        if (list != null && !list.isEmpty()) {
            combinedData.setData(new LineData(listH));
        }
        List<BarDataSet> list2 = listG;
        if (list2 != null && !list2.isEmpty()) {
            BarData barData = new BarData(listG);
            barData.setBarWidth(0.42f);
            combinedData.setData(barData);
        }
        chart.setData(combinedData);
        if (((CombinedData) chart.getData()).getDataSetCount() == 0) {
            T data = chart.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            r((CombinedData) data);
        }
        chart.invalidate();
    }
}
