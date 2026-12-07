package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/dy0;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "R", "()[F", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "C", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "", "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvgVAmplitudeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvgVAmplitudeCard.kt\ncom/heytap/sports/home/card/sporthighordercard/AvgVAmplitudeCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1056#2:114\n1563#2:115\n1634#2,3:116\n1#3:119\n*S KotlinDebug\n*F\n+ 1 AvgVAmplitudeCard.kt\ncom/heytap/sports/home/card/sporthighordercard/AvgVAmplitudeCard\n*L\n59#1:114\n61#1:115\n61#1:116,3\n*E\n"})
/* loaded from: classes7.dex */
public final class dy0 extends jdk {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AvgVAmplitudeCard.kt\ncom/heytap/sports/home/card/sporthighordercard/AvgVAmplitudeCard\n*L\n1#1,328:1\n60#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    private final float[] R() {
        float f;
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.cy0
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return dy0.S(i, d);
                }
            });
        }
        Iterator<T> it = v().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((TimeStampedData) it.next()).getY();
        while (it.hasNext()) {
            y = Math.max(y, ((TimeStampedData) it.next()).getY());
        }
        Iterator<T> it2 = v().iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float y2 = ((TimeStampedData) it2.next()).getY();
        while (it2.hasNext()) {
            y2 = Math.min(y2, ((TimeStampedData) it2.next()).getY());
        }
        if (y == y2) {
            float f2 = 1;
            float f3 = y + f2;
            float f4 = y2 - f2;
            f = f4 >= 0.0f ? f4 : 0.0f;
            return new float[]{f, ((f3 - f) / 2) + f, f3};
        }
        float f5 = 1;
        float f6 = y2 - f5;
        float f7 = y + f5;
        f = f6 >= 0.0f ? f6 : 0.0f;
        return new float[]{f, ((f7 - f) / 2) + f, f7};
    }

    public static final String S(int i, double d) {
        return c3d.h((int) d);
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_avg_vertical_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        O(string);
        return zpk.INSTANCE.a(u(), context);
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        return R();
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean D() {
        return !getStatCardBean().b().isEmpty();
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean E() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        pqc.a().a("moduleid", 6).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mutableMapOf(TuplesKt.to("type", "running_posture_vertical_amplitude")));
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(com.heytap.sports.R$color.sports_amount_barcolor);
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600014;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public List<TimeStampedData> v() {
        List<Pair> listSortedWith = CollectionsKt.sortedWith(getStatCardBean().b(), new a());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Pair pair : listSortedWith) {
            arrayList.add(new TimeStampedData(((Number) pair.getFirst()).longValue(), (float) (((Number) pair.getSecond()).doubleValue() / 10)));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String w(@NotNull Context context, @NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        String strB = d3d.b(new BigDecimal(String.valueOf(entry.getY())).setScale(1, RoundingMode.DOWN).doubleValue(), 1);
        Intrinsics.checkNotNullExpressionValue(strB, "formatDecimal(...)");
        return strB;
    }
}
