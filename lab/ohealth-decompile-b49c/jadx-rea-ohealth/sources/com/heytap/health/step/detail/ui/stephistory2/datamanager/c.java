package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.step.R$color;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.xt7;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0013\u001a\u00020\u00062\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0010j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00112\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0010j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0018\u0010\u0019JG\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\"\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0010j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00112\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00152\"\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0010j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00152\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0%2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/c;", "", "<init>", "()V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/zdl;", "statMap", "startDate", "endDate", "Lkotlin/Function2;", "", "dayIncrement", "dayCount", "e", "(Ljava/util/concurrent/ConcurrentHashMap;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lcom/oplus/aiunit/vision/zdl;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "monthStatMap", "k", "(Ljava/util/HashMap;Ljava/time/LocalDate;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/zdl;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/concurrent/ConcurrentHashMap;Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/concurrent/ConcurrentHashMap;)Ljava/util/HashMap;", "monthStat", "j", "(Ljava/util/HashMap;Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/HashMap;)Ljava/util/List;", "Lcom/heytap/health/step/detail/bean/StepChartType;", "chartType", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "d", "(Ljava/util/concurrent/ConcurrentHashMap;Lcom/heytap/health/step/detail/bean/StepChartType;)Ljava/util/List;", "", "chartData", "", "c", "(Ljava/util/List;Lcom/heytap/health/step/detail/bean/StepChartType;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRangeDateDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RangeDateDataHandler.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/RangeDateDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1869#2,2:197\n1869#2,2:199\n1563#2:201\n1634#2,3:202\n1869#2,2:206\n1869#2,2:208\n1563#2:210\n1634#2,3:211\n1869#2,2:214\n1011#2,2:216\n1#3:205\n*S KotlinDebug\n*F\n+ 1 RangeDateDataHandler.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/RangeDateDataHandler\n*L\n34#1:197,2\n61#1:199,2\n76#1:201\n76#1:202,3\n94#1:206,2\n110#1:208,2\n131#1:210\n131#1:211,3\n141#1:214,2\n147#1:216,2\n*E\n"})
/* loaded from: classes11.dex */
public final class c {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RangeDateDataHandler.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/RangeDateDataHandler\n*L\n1#1,328:1\n147#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((TimeStampedData) t).getTimestamp()), Long.valueOf(((TimeStampedData) t2).getTimestamp()));
        }
    }

    public static /* synthetic */ StepStat f(c cVar, ConcurrentHashMap concurrentHashMap, LocalDate localDate, LocalDate localDate2, Function2 function2, Function2 function22, int i, Object obj) {
        if ((i & 8) != 0) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.blf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return com.heytap.health.step.detail.ui.stephistory2.datamanager.c.g((LocalDate) obj2, ((Integer) obj3).intValue());
                }
            };
        }
        Function2 function23 = function2;
        if ((i & 16) != 0) {
            function22 = new Function2() { // from class: com.oplus.aiunit.vision.clf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(com.heytap.health.step.detail.ui.stephistory2.datamanager.c.h((LocalDate) obj2, (LocalDate) obj3));
                }
            };
        }
        return cVar.e(concurrentHashMap, localDate, localDate2, function23, function22);
    }

    public static final LocalDate g(LocalDate date, int i) {
        Intrinsics.checkNotNullParameter(date, "date");
        return date.plusDays(i);
    }

    public static final int h(LocalDate startDate1, LocalDate endDate1) {
        Intrinsics.checkNotNullParameter(startDate1, "startDate1");
        Intrinsics.checkNotNullParameter(endDate1, "endDate1");
        return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.b(startDate1, endDate1);
    }

    public final void c(List<TimeStampedData> chartData, StepChartType chartType) {
        int iA;
        LocalDate localDateJ = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(StepDetailBaseFrag.INSTANCE.a());
        StepChartType stepChartType = StepChartType.MONTH;
        if (chartType == stepChartType) {
            a.Companion c0392a = a.INSTANCE;
            iA = c0392a.a(localDateJ, c0392a.o()) + 30;
        } else {
            a.Companion c0392a2 = a.INSTANCE;
            iA = c0392a2.a(localDateJ, c0392a2.s()) + 6;
        }
        LocalDate localDateO = chartType == stepChartType ? a.INSTANCE.o() : a.INSTANCE.s();
        if (chartData.isEmpty()) {
            LocalDate localDateMinusDays = localDateO.minusDays(iA);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jM = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusDays);
            int i = R$color.step_29CD68;
            chartData.add(new TimeStampedData(jM, -1.0f, xt7.b(i)));
            chartData.add(new TimeStampedData(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateO), -1.0f, xt7.b(i)));
            return;
        }
        long timestamp = chartData.get(chartData.size() - 1).getTimestamp();
        a.Companion c0392a3 = a.INSTANCE;
        LocalDate localDateJ2 = c0392a3.j(timestamp);
        long timestamp2 = chartData.get(0).getTimestamp();
        long jP = c0392a3.p(localDateO);
        LocalDate localDateMinusDays2 = localDateO.minusDays(iA);
        if (localDateMinusDays2.isBefore(c0392a3.j(timestamp2))) {
            Intrinsics.checkNotNull(localDateMinusDays2);
            chartData.add(0, new TimeStampedData(c0392a3.p(localDateMinusDays2), -1.0f, xt7.b(R$color.step_29CD68)));
        }
        if (localDateJ2.isBefore(localDateO)) {
            chartData.add(new TimeStampedData(jP, -1.0f, xt7.b(R$color.step_29CD68)));
        }
    }

    @NotNull
    public final List<TimeStampedData> d(@NotNull ConcurrentHashMap<LocalDate, StepStat> statMap, @NotNull StepChartType chartType) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        ArrayList arrayList = new ArrayList();
        Collection<StepStat> collectionValues = statMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(new TimeStampedData(((StepStat) it.next()).getTimeStamp(), r1.getStep(), xt7.b(R$color.step_29CD68)));
        }
        c(arrayList, chartType);
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new b());
        }
        return arrayList;
    }

    @NotNull
    public final StepStat e(@NotNull ConcurrentHashMap<LocalDate, StepStat> statMap, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull Function2<? super LocalDate, ? super Integer, LocalDate> dayIncrement, @NotNull Function2<? super LocalDate, ? super LocalDate, Integer> dayCount) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(dayIncrement, "dayIncrement");
        Intrinsics.checkNotNullParameter(dayCount, "dayCount");
        StepStat stepStat = new StepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(startDate), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
        Iterator<Integer> it = RangesKt.until(0, dayCount.invoke(startDate, endDate).intValue()).iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            LocalDate localDateInvoke = dayIncrement.invoke(startDate, Integer.valueOf(((IntIterator) it).nextInt()));
            StepStat stepStat2 = statMap.get(localDateInvoke);
            if (stepStat2 == null) {
                stepStat2 = new StepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateInvoke), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
            }
            stepStat.z(stepStat.getStep() + stepStat2.getStep());
            int i4 = 1;
            i += stepStat2.getStep() > 0 ? 1 : 0;
            stepStat.v(stepStat.getDuration() + stepStat2.getDuration());
            stepStat.t(stepStat.getCalorie() + stepStat2.getCalorie());
            stepStat.u(stepStat.getDistance() + stepStat2.getDistance());
            stepStat.r(stepStat.getAltitude() + stepStat2.getAltitude());
            stepStat.y(stepStat.getReachGoalDays() + ((stepStat2.getStep() < stepStat2.getStepGoal() || stepStat2.getStepGoal() <= 0) ? 0 : 1));
            stepStat.A(stepStat.getStepAverageHeartRate() + stepStat2.getStepAverageHeartRate());
            i3 += stepStat2.getAltitude() > 0 ? 1 : 0;
            if (stepStat2.getDistance() <= 0.0f) {
                i4 = 0;
            }
            i2 += i4;
        }
        if (i > 0) {
            stepStat.s((int) (stepStat.getStep() / i));
        }
        stepStat.C(i);
        stepStat.E(i2);
        stepStat.D(i3);
        return stepStat;
    }

    @NotNull
    public final List<StepStat> i(@NotNull ConcurrentHashMap<LocalDate, StepStat> statMap, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        IntRange intRangeUntil = RangesKt.until(0, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.b(startDate, endDate));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            LocalDate localDatePlusDays = startDate.plusDays(((IntIterator) it).nextInt());
            StepStat stepStat = statMap.get(localDatePlusDays);
            if (stepStat != null) {
                if (stepStat.getStep() > 0) {
                    stepStat.C(1);
                }
                if (stepStat.getAltitude() > 0) {
                    stepStat.D(1);
                }
                if (stepStat.getDistance() > 0.0f) {
                    stepStat.E(1);
                }
            } else {
                Intrinsics.checkNotNull(localDatePlusDays);
                stepStat = new StepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDatePlusDays), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
            }
            arrayList.add(stepStat);
        }
        return arrayList;
    }

    @NotNull
    public final List<StepStat> j(@NotNull HashMap<LocalDate, StepStat> monthStat, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(monthStat, "monthStat");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        ArrayList arrayList = new ArrayList();
        LocalDate localDateI = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(startDate);
        LocalDate localDateI2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(endDate);
        Intrinsics.checkNotNull(localDateI);
        Intrinsics.checkNotNull(localDateI2);
        Iterator<Integer> it = RangesKt.until(0, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.f(localDateI, localDateI2) + 1).iterator();
        while (it.hasNext()) {
            LocalDate localDatePlusMonths = localDateI.plusMonths(((IntIterator) it).nextInt());
            StepStat stepStat = monthStat.get(localDatePlusMonths);
            if (stepStat == null) {
                Intrinsics.checkNotNull(localDatePlusMonths);
                stepStat = new StepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDatePlusMonths), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
            }
            arrayList.add(stepStat);
        }
        return arrayList;
    }

    @NotNull
    public final StepStat k(@NotNull HashMap<LocalDate, StepStat> monthStatMap, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(monthStatMap, "monthStatMap");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Iterator<Integer> it = new IntRange(0, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.f(startDate, endDate)).iterator();
        int step = 0;
        int totalStepValidDays = 0;
        while (it.hasNext()) {
            LocalDate localDatePlusMonths = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(startDate).plusMonths(((IntIterator) it).nextInt());
            StepStat stepStat = monthStatMap.get(localDatePlusMonths);
            step += stepStat != null ? stepStat.getStep() : 0;
            StepStat stepStat2 = monthStatMap.get(localDatePlusMonths);
            totalStepValidDays += stepStat2 != null ? stepStat2.getTotalStepValidDays() : 0;
        }
        return new StepStat(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(startDate), step, step / RangesKt.coerceAtLeast(totalStepValidDays, 1), 0, totalStepValidDays, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262120, null);
    }

    @NotNull
    public final List<HealthSingleBarEntry> l(@NotNull HashMap<LocalDate, StepStat> monthStat) {
        Intrinsics.checkNotNullParameter(monthStat, "monthStat");
        if (monthStat.isEmpty()) {
            return CollectionsKt.listOf(new HealthSingleBarEntry(0.0f, -1.0f));
        }
        LocalDate localDateI = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(a.INSTANCE.v());
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateMinusMonths = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDateNow).minusMonths(11);
        if (!monthStat.isEmpty()) {
            Set<LocalDate> setKeySet = monthStat.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            LocalDate localDate = (LocalDate) it.next();
            while (it.hasNext()) {
                LocalDate localDate2 = (LocalDate) it.next();
                if (localDate.compareTo(localDate2) > 0) {
                    localDate = localDate2;
                }
            }
            Intrinsics.checkNotNullExpressionValue(localDate, "minOf(...)");
            LocalDate localDateI2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDate);
            Intrinsics.checkNotNull(localDateMinusMonths);
            localDateMinusMonths = (LocalDate) RangesKt.coerceAtMost(localDateI2, localDateMinusMonths);
        }
        Intrinsics.checkNotNull(localDateMinusMonths);
        Intrinsics.checkNotNull(localDateI);
        IntRange intRangeUntil = RangesKt.until(0, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.f(localDateMinusMonths, localDateI) + 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            LocalDate localDatePlusMonths = localDateMinusMonths.plusMonths(iNextInt);
            float averageStep = monthStat.get(localDatePlusMonths) != null ? r5.getAverageStep() : 0.0f;
            Intrinsics.checkNotNull(localDatePlusMonths);
            arrayList.add(new HealthSingleBarEntry(iNextInt, averageStep, new TimeStampedData(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDatePlusMonths), averageStep), xt7.b(R$color.step_29CD68)));
        }
        return arrayList;
    }

    @NotNull
    public final HashMap<LocalDate, StepStat> m(@NotNull ConcurrentHashMap<LocalDate, StepStat> statMap) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        HashMap<LocalDate, StepStat> map = new HashMap<>();
        if (statMap.isEmpty()) {
            return new HashMap<>();
        }
        Set<LocalDate> setKeySet = statMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        LocalDate localDate = (LocalDate) it.next();
        while (it.hasNext()) {
            LocalDate localDate2 = (LocalDate) it.next();
            if (localDate.compareTo(localDate2) > 0) {
                localDate = localDate2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(localDate, "minOf(...)");
        LocalDate localDateI = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDate);
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateI2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDateNow);
        Intrinsics.checkNotNull(localDateI);
        Intrinsics.checkNotNull(localDateI2);
        Iterator<Integer> it2 = RangesKt.until(0, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.f(localDateI, localDateI2) + 1).iterator();
        while (it2.hasNext()) {
            LocalDate localDatePlusMonths = localDateI.plusMonths(((IntIterator) it2).nextInt());
            Intrinsics.checkNotNull(localDatePlusMonths);
            LocalDate localDateI3 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDatePlusMonths);
            Intrinsics.checkNotNullExpressionValue(localDateI3, "startOfMonth(...)");
            c cVar = this;
            map.put(localDatePlusMonths, f(cVar, statMap, localDateI3, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.d(localDatePlusMonths), null, null, 24, null));
            this = cVar;
        }
        return map;
    }
}
