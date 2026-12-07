package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.datahandler.PeriodDataHandler;
import com.heytap.health.menstrual_period.view.CircleStyle;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0003$\u0010\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001d\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u001a2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!0\u00042\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/odc;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "Ljava/util/HashMap;", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/odc$a;", "Lkotlin/collections/HashMap;", "g", "(Ljava/util/List;)Ljava/util/HashMap;", "date", "cycleMonthData", "Lcom/heytap/health/menstrual_period/view/CircleStyle;", "c", "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/odc$a;)Lcom/heytap/health/menstrual_period/view/CircleStyle;", "", "isPeriod", "", "b", "(Lcom/oplus/aiunit/vision/odc$a;Ljava/time/LocalDate;Z)V", "d", "(Lcom/oplus/aiunit/vision/odc$a;Ljava/time/LocalDate;)Z", "cycle", "Lkotlin/Triple;", "Lcom/oplus/aiunit/vision/odc$c;", "Lcom/oplus/aiunit/vision/odc$b;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/xh4;)Lkotlin/Triple;", "startDate", "endDate", "Lkotlin/Pair;", "f", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "oriCycleList", "Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "Lkotlin/Lazy;", "getPeriodDataHandler", "()Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "periodDataHandler", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthDataTransfer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthDataTransfer.kt\ncom/heytap/health/menstrual_period/datahandler/MonthDataTransfer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,293:1\n1869#2,2:294\n1869#2:296\n1869#2,2:297\n1870#2:299\n1869#2,2:300\n230#2,2:303\n1011#2,2:305\n774#2:307\n865#2,2:308\n1563#2:310\n1634#2,3:311\n1563#2:314\n1634#2,3:315\n774#2:318\n865#2,2:319\n1869#2:321\n774#2:322\n865#2,2:323\n1870#2:325\n1563#2:326\n1634#2,3:327\n1869#2:330\n1869#2,2:331\n1870#2:333\n1#3:302\n*S KotlinDebug\n*F\n+ 1 MonthDataTransfer.kt\ncom/heytap/health/menstrual_period/datahandler/MonthDataTransfer\n*L\n31#1:294,2\n113#1:296\n119#1:297,2\n113#1:299\n137#1:300,2\n176#1:303,2\n204#1:305,2\n208#1:307\n208#1:308,2\n216#1:310\n216#1:311,3\n229#1:314\n229#1:315,3\n231#1:318\n231#1:319,2\n232#1:321\n234#1:322\n234#1:323,2\n232#1:325\n243#1:326\n243#1:327,3\n263#1:330\n264#1:331,2\n263#1:333\n*E\n"})
/* loaded from: classes10.dex */
public final class odc {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public List<Cycle> oriCycleList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy periodDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ndc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return odc.e();
        }
    });

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/odc$a;", "", "", "Lcom/oplus/aiunit/vision/odc$c;", "periodList", "Lcom/oplus/aiunit/vision/odc$b;", "ovulation", "Ljava/time/LocalDate;", "ovulationDays", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.odc$a, reason: from toString */
    public static final /* data */ class CycleMonthData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SimplePeriod> periodList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SimpleOvulation> ovulation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LocalDate> ovulationDays;

        public CycleMonthData(@NotNull List<SimplePeriod> periodList, @NotNull List<SimpleOvulation> ovulation, @NotNull List<LocalDate> ovulationDays) {
            Intrinsics.checkNotNullParameter(periodList, "periodList");
            Intrinsics.checkNotNullParameter(ovulation, "ovulation");
            Intrinsics.checkNotNullParameter(ovulationDays, "ovulationDays");
            this.periodList = periodList;
            this.ovulation = ovulation;
            this.ovulationDays = ovulationDays;
        }

        @NotNull
        public final List<SimpleOvulation> a() {
            return this.ovulation;
        }

        @NotNull
        public final List<LocalDate> b() {
            return this.ovulationDays;
        }

        @NotNull
        public final List<SimplePeriod> c() {
            return this.periodList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CycleMonthData)) {
                return false;
            }
            CycleMonthData cycleMonthData = (CycleMonthData) other;
            return Intrinsics.areEqual(this.periodList, cycleMonthData.periodList) && Intrinsics.areEqual(this.ovulation, cycleMonthData.ovulation) && Intrinsics.areEqual(this.ovulationDays, cycleMonthData.ovulationDays);
        }

        public int hashCode() {
            return (((this.periodList.hashCode() * 31) + this.ovulation.hashCode()) * 31) + this.ovulationDays.hashCode();
        }

        @NotNull
        public String toString() {
            return "CycleMonthData(periodList=" + this.periodList + ", ovulation=" + this.ovulation + ", ovulationDays=" + this.ovulationDays + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/odc$b;", "", "Ljava/time/LocalDate;", "startDate", "endDate", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDate;", "b", "()Ljava/time/LocalDate;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.odc$b, reason: from toString */
    public static final /* data */ class SimpleOvulation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate startDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate endDate;

        public SimpleOvulation(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            this.startDate = startDate;
            this.endDate = endDate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleOvulation)) {
                return false;
            }
            SimpleOvulation simpleOvulation = (SimpleOvulation) other;
            return Intrinsics.areEqual(this.startDate, simpleOvulation.startDate) && Intrinsics.areEqual(this.endDate, simpleOvulation.endDate);
        }

        public int hashCode() {
            return (this.startDate.hashCode() * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "SimpleOvulation(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MonthDataTransfer.kt\ncom/heytap/health/menstrual_period/datahandler/MonthDataTransfer\n*L\n1#1,328:1\n204#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((SimplePeriod) t).getStartDate(), ((SimplePeriod) t2).getStartDate());
        }
    }

    public static final PeriodDataHandler e() {
        return new PeriodDataHandler();
    }

    public final void b(@NotNull CycleMonthData cycleMonthData, @NotNull LocalDate date, boolean isPeriod) {
        Intrinsics.checkNotNullParameter(cycleMonthData, "cycleMonthData");
        Intrinsics.checkNotNullParameter(date, "date");
        if (isPeriod) {
            if (!d(cycleMonthData, date)) {
                cycleMonthData.c().add(new SimplePeriod(date, date, System.currentTimeMillis(), null, 8, null));
            }
        } else if (d(cycleMonthData, date)) {
            for (SimplePeriod simplePeriod : cycleMonthData.c()) {
                if (y45.n(date, simplePeriod.getStartDate(), simplePeriod.getEndDate())) {
                    if (Intrinsics.areEqual(simplePeriod.getStartDate(), simplePeriod.getEndDate()) && Intrinsics.areEqual(date, simplePeriod.getStartDate())) {
                        cycleMonthData.c().remove(simplePeriod);
                        return;
                    }
                    if (Intrinsics.areEqual(date, simplePeriod.getStartDate())) {
                        LocalDate localDatePlusDays = simplePeriod.getStartDate().plusDays(1L);
                        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                        simplePeriod.e(localDatePlusDays);
                    } else if (Intrinsics.areEqual(date, simplePeriod.getEndDate())) {
                        LocalDate localDateMinusDays = simplePeriod.getEndDate().minusDays(1L);
                        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                        simplePeriod.d(localDateMinusDays);
                    } else {
                        cycleMonthData.c().remove(simplePeriod);
                        List<SimplePeriod> listC = cycleMonthData.c();
                        LocalDate startDate = simplePeriod.getStartDate();
                        LocalDate localDateMinusDays2 = date.minusDays(1L);
                        Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                        int i = 8;
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        PeriodCloseStatus periodCloseStatus = null;
                        listC.add(new SimplePeriod(startDate, localDateMinusDays2, System.currentTimeMillis(), periodCloseStatus, i, defaultConstructorMarker));
                        List<SimplePeriod> listC2 = cycleMonthData.c();
                        LocalDate localDatePlusDays2 = date.plusDays(1L);
                        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                        listC2.add(new SimplePeriod(localDatePlusDays2, simplePeriod.getEndDate(), System.currentTimeMillis(), periodCloseStatus, i, defaultConstructorMarker));
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        List<SimplePeriod> listC3 = cycleMonthData.c();
        if (listC3.size() > 1) {
            CollectionsKt.sortWith(listC3, new d());
        }
    }

    @NotNull
    public final CircleStyle c(@NotNull LocalDate date, @NotNull CycleMonthData cycleMonthData) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(cycleMonthData, "cycleMonthData");
        for (SimplePeriod simplePeriod : cycleMonthData.c()) {
            if (y45.n(date, simplePeriod.getStartDate(), simplePeriod.getEndDate())) {
                return simplePeriod.getCloseStatus() == PeriodCloseStatus.PREDICT ? c73.a(date) ? CircleStyle.PredictPeriodFuture : CircleStyle.PredictPeriod : CircleStyle.Period;
            }
        }
        Iterator<LocalDate> it = cycleMonthData.b().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), date)) {
                return c73.a(date) ? CircleStyle.OvulationDayFuture : CircleStyle.OvulationDay;
            }
        }
        for (SimpleOvulation simpleOvulation : cycleMonthData.a()) {
            if (y45.n(date, simpleOvulation.getStartDate(), simpleOvulation.getEndDate())) {
                return c73.a(date) ? CircleStyle.OvulationFuture : CircleStyle.Ovulation;
            }
        }
        return c73.a(date) ? CircleStyle.Future : CircleStyle.NormalDay;
    }

    public final boolean d(@NotNull CycleMonthData cycleMonthData, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(cycleMonthData, "cycleMonthData");
        Intrinsics.checkNotNullParameter(date, "date");
        List<SimplePeriod> listC = cycleMonthData.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            SimplePeriod simplePeriod = (SimplePeriod) obj;
            if (y45.n(date, simplePeriod.getStartDate(), simplePeriod.getEndDate())) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public final List<Pair<LocalDate, LocalDate>> f(LocalDate startDate, LocalDate endDate) {
        LocalDate localDateJ = y45.j(startDate);
        ArrayList arrayList = new ArrayList();
        while (localDateJ.isBefore(endDate)) {
            arrayList.add(TuplesKt.to(startDate, localDateJ));
            startDate = localDateJ.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(startDate, "plusDays(...)");
            localDateJ = y45.j(startDate);
        }
        arrayList.add(TuplesKt.to(startDate, endDate));
        return arrayList;
    }

    @NotNull
    public final HashMap<LocalDate, CycleMonthData> g(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        this.oriCycleList = cycleList;
        HashMap<LocalDate, CycleMonthData> map = new HashMap<>();
        Iterator<T> it = cycleList.iterator();
        while (it.hasNext()) {
            Triple<List<SimplePeriod>, List<SimpleOvulation>, List<LocalDate>> tripleH = h((Cycle) it.next());
            List<SimplePeriod> listComponent1 = tripleH.component1();
            List<SimpleOvulation> listComponent2 = tripleH.component2();
            List<LocalDate> listComponent3 = tripleH.component3();
            for (SimplePeriod simplePeriod : listComponent1) {
                LocalDate localDateW = y45.w(simplePeriod.getStartDate());
                if (map.containsKey(localDateW)) {
                    CycleMonthData cycleMonthData = map.get(localDateW);
                    Intrinsics.checkNotNull(cycleMonthData);
                    cycleMonthData.c().add(simplePeriod);
                } else {
                    map.put(localDateW, new CycleMonthData(CollectionsKt.mutableListOf(simplePeriod), new ArrayList(), new ArrayList()));
                }
            }
            for (SimpleOvulation simpleOvulation : listComponent2) {
                LocalDate localDateW2 = y45.w(simpleOvulation.getStartDate());
                if (map.containsKey(localDateW2)) {
                    CycleMonthData cycleMonthData2 = map.get(localDateW2);
                    Intrinsics.checkNotNull(cycleMonthData2);
                    cycleMonthData2.a().add(simpleOvulation);
                } else {
                    map.put(localDateW2, new CycleMonthData(new ArrayList(), CollectionsKt.mutableListOf(simpleOvulation), new ArrayList()));
                }
            }
            if (!listComponent3.isEmpty()) {
                LocalDate localDateW3 = y45.w(listComponent3.get(0));
                if (map.containsKey(localDateW3)) {
                    CycleMonthData cycleMonthData3 = map.get(localDateW3);
                    Intrinsics.checkNotNull(cycleMonthData3);
                    cycleMonthData3.b().add(listComponent3.get(0));
                } else {
                    map.put(localDateW3, new CycleMonthData(new ArrayList(), new ArrayList(), CollectionsKt.mutableListOf(listComponent3.get(0))));
                }
            }
        }
        if (map.isEmpty()) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            map.put(y45.w(localDateNow), new CycleMonthData(new ArrayList(), new ArrayList(), new ArrayList()));
        }
        return map;
    }

    public final Triple<List<SimplePeriod>, List<SimpleOvulation>, List<LocalDate>> h(Cycle cycle) {
        List<Period> listE = cycle.e();
        ArrayList arrayList = new ArrayList();
        for (Period period : listE) {
            long jK = Intrinsics.areEqual(period, CollectionsKt.last((List) listE)) ? y45.k() : 0L;
            long startDate = period.getStartDate() + jK;
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
            LocalDate localDateZ = y45.z(startDate, zoneIdSystemDefault);
            long endDate = period.getEndDate() + jK;
            ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault2, "systemDefault(...)");
            Iterator<T> it = f(localDateZ, y45.z(endDate, zoneIdSystemDefault2)).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(new SimplePeriod((LocalDate) pair.component1(), (LocalDate) pair.component2(), period.getModifiedTime(), period.getCloseStatus()));
            }
        }
        zzd ovulation = cycle.getOvulation();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (ovulation != null) {
            long startDate2 = ovulation.getStartDate();
            ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault3, "systemDefault(...)");
            LocalDate localDateZ2 = y45.z(startDate2, zoneIdSystemDefault3);
            long endDate2 = ovulation.getEndDate();
            ZoneId zoneIdSystemDefault4 = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault4, "systemDefault(...)");
            Iterator<T> it2 = f(localDateZ2, y45.z(endDate2, zoneIdSystemDefault4)).iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                arrayList2.add(new SimpleOvulation((LocalDate) pair2.component1(), (LocalDate) pair2.component2()));
            }
            Long ovulationDay = ovulation.getOvulationDay();
            if (ovulationDay != null) {
                long jLongValue = ovulationDay.longValue();
                ZoneId zoneIdSystemDefault5 = ZoneId.systemDefault();
                Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault5, "systemDefault(...)");
                arrayList3.add(y45.z(jLongValue, zoneIdSystemDefault5));
            }
        }
        return new Triple<>(arrayList, arrayList2, arrayList3);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u0015\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/odc$c;", "", "Ljava/time/LocalDate;", "startDate", "endDate", "", "modifiedTime", "Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "closeStatus", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;JLcom/heytap/health/menstrual/data/PeriodCloseStatus;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDate;", "c", "()Ljava/time/LocalDate;", "e", "(Ljava/time/LocalDate;)V", "b", "d", "J", "getModifiedTime", "()J", "setModifiedTime", "(J)V", "Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "()Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "setCloseStatus", "(Lcom/heytap/health/menstrual/data/PeriodCloseStatus;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.odc$c, reason: from toString */
    public static final /* data */ class SimplePeriod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public LocalDate startDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public LocalDate endDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public long modifiedTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public PeriodCloseStatus closeStatus;

        public SimplePeriod(@NotNull LocalDate startDate, @NotNull LocalDate endDate, long j, @Nullable PeriodCloseStatus periodCloseStatus) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            this.startDate = startDate;
            this.endDate = endDate;
            this.modifiedTime = j;
            this.closeStatus = periodCloseStatus;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final PeriodCloseStatus getCloseStatus() {
            return this.closeStatus;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final void d(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.endDate = localDate;
        }

        public final void e(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.startDate = localDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimplePeriod)) {
                return false;
            }
            SimplePeriod simplePeriod = (SimplePeriod) other;
            return Intrinsics.areEqual(this.startDate, simplePeriod.startDate) && Intrinsics.areEqual(this.endDate, simplePeriod.endDate) && this.modifiedTime == simplePeriod.modifiedTime && this.closeStatus == simplePeriod.closeStatus;
        }

        public int hashCode() {
            int iHashCode = ((((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + Long.hashCode(this.modifiedTime)) * 31;
            PeriodCloseStatus periodCloseStatus = this.closeStatus;
            return iHashCode + (periodCloseStatus == null ? 0 : periodCloseStatus.hashCode());
        }

        @NotNull
        public String toString() {
            return "SimplePeriod(startDate=" + this.startDate + ", endDate=" + this.endDate + ", modifiedTime=" + this.modifiedTime + ", closeStatus=" + this.closeStatus + ")";
        }

        public /* synthetic */ SimplePeriod(LocalDate localDate, LocalDate localDate2, long j, PeriodCloseStatus periodCloseStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(localDate, localDate2, j, (i & 8) != 0 ? null : periodCloseStatus);
        }
    }
}
