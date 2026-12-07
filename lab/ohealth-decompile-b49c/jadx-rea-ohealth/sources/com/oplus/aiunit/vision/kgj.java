package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/kgj;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "Lcom/oplus/aiunit/vision/kwi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/kwi;", "", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/oplus/aiunit/vision/ufj;", "c", "(JJLjava/util/List;)Lcom/oplus/aiunit/vision/ufj;", "startTime", "endTime", "Lcom/heytap/health/core/widget/charts/data/SleepBarData;", "dataList", "Lkotlin/Pair;", "", "d", "(JJJLjava/util/List;)Lkotlin/Pair;", "curList", "beforeList", "sleepTimeMonthBean", "", "b", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/ufj;)V", "e", "(JJLjava/util/List;)Ljava/util/List;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepYearDataTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepYearDataTransform.kt\ncom/heytap/health/sleep/year/model/SleepYearDataTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1869#2,2:366\n1869#2,2:368\n1869#2,2:370\n1869#2,2:372\n1869#2,2:374\n1869#2,2:376\n*S KotlinDebug\n*F\n+ 1 SleepYearDataTransform.kt\ncom/heytap/health/sleep/year/model/SleepYearDataTransform\n*L\n38#1:366,2\n154#1:368,2\n202#1:370,2\n232#1:372,2\n285#1:374,2\n354#1:376,2\n*E\n"})
/* loaded from: classes11.dex */
public final class kgj {
    @NotNull
    public final kwi a(@NotNull List<SleepDataStat> sleepDataStatList) {
        boolean z;
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        f2b.o("SleepWeekDataTransform", "buildChartData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (sleepDataStatList.isEmpty()) {
            z = true;
        } else {
            for (Iterator it = sleepDataStatList.iterator(); it.hasNext(); it = it) {
                SleepDataStat sleepDataStat = (SleepDataStat) it.next();
                SleepBarData sleepBarData = new SleepBarData();
                sleepBarData.setTimestamp(h55.a(sleepDataStat.getDate()));
                long j = 60;
                long j2 = 1000;
                sleepBarData.setDeepSleep(sleepDataStat.getTotalDeepSleepTime() * j * j2);
                sleepBarData.setLightSleep(sleepDataStat.getTotalLightlySleepTime() * j * j2);
                sleepBarData.setEyeMovement(sleepDataStat.getTotalRemTime() * j * j2);
                sleepBarData.setAwake(sleepDataStat.getTotalWakeUpTime() * j * j2);
                arrayList.add(sleepBarData);
            }
            z = false;
            jCurrentTimeMillis = ((SleepBarData) arrayList.get(0)).getTimestamp();
            jCurrentTimeMillis2 = ((SleepBarData) arrayList.get(arrayList.size() - 1)).getTimestamp();
            wv8 wv8Var = wv8.a;
            f2b.o("SleepWeekDataTransform", "firstDataTime:" + wv8Var.q(jCurrentTimeMillis, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var.q(jCurrentTimeMillis2, "yyyyMMdd HH:mm"));
        }
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long j3 = 1000;
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis2), zoneIdSystemDefault).toLocalDate().plusYears(1L).with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - j3;
        long epochMilli3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli2), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli4 = LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), zoneIdSystemDefault).toLocalDate().plusYears(1L).with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - j3;
        if (epochMilli4 < epochMilli2) {
            epochMilli4 = epochMilli2;
        }
        wv8 wv8Var2 = wv8.a;
        String strQ = wv8Var2.q(epochMilli, "YYYY-MM-dd HH:mm");
        String strQ2 = wv8Var2.q(epochMilli2, "YYYY-MM-dd HH:mm");
        String strQ3 = wv8Var2.q(epochMilli3, "YYYY-MM-dd HH:mm");
        String strQ4 = wv8Var2.q(epochMilli4, "YYYY-MM-dd HH:mm");
        StringBuilder sb = new StringBuilder();
        long j4 = epochMilli4;
        sb.append("later firstDataTime:");
        sb.append(strQ);
        sb.append("/lastDataTime:");
        sb.append(strQ2);
        sb.append("/lowestVisibleTime:");
        sb.append(strQ3);
        sb.append("/chartEndTime:");
        sb.append(strQ4);
        f2b.o("SleepYearDataTransform", sb.toString());
        Pair<List<SleepBarData>, Integer> pairD = d(epochMilli, j4, epochMilli3, arrayList);
        kwi kwiVar = new kwi(pairD.getFirst(), sleepDataStatList, z, epochMilli, j4, epochMilli3, epochMilli2);
        kwiVar.i(pairD.getSecond().intValue());
        return kwiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(List<? extends SleepDataStat> curList, List<? extends SleepDataStat> beforeList, ufj sleepTimeMonthBean) {
        long j;
        long j2;
        long j3;
        long fallAsleep;
        long j4;
        List<? extends SleepDataStat> list = curList;
        long j5 = 0;
        int i = 0;
        if (list == null || list.isEmpty()) {
            j = 0;
            j2 = 720;
            j3 = 1200;
        } else {
            long sleepOut = 0;
            long fallAsleep2 = 0;
            int i2 = 0;
            int i3 = 0;
            int totalDeepSleepTime = 0;
            int totalLightlySleepTime = 0;
            int totalRemTime = 0;
            int totalWakeUpTime = 0;
            j2 = 720;
            for (SleepDataStat sleepDataStat : curList) {
                sleepDataStat.getTotalSleepTime();
                totalDeepSleepTime += (int) sleepDataStat.getTotalDeepSleepTime();
                totalLightlySleepTime += (int) sleepDataStat.getTotalLightlySleepTime();
                totalRemTime += (int) sleepDataStat.getTotalRemTime();
                totalWakeUpTime += (int) sleepDataStat.getTotalWakeUpTime();
                if (sleepDataStat.getTotalSleepTime() > j5) {
                    i3++;
                    if (sleepDataStat.getFallAsleep() >= 1200) {
                        fallAsleep2 += sleepDataStat.getFallAsleep();
                        i2++;
                        j4 = j5;
                    } else if (sleepDataStat.getFallAsleep() >= 720) {
                        j4 = j5;
                        fallAsleep2 += sleepDataStat.getFallAsleep() + 1440;
                        i2++;
                    } else {
                        j4 = j5;
                        f2b.o("SleepYearDataTransform", "date:" + sleepDataStat.getDate() + "/cur sleepInTime error:" + sleepDataStat.getFallAsleep());
                    }
                    sleepOut += sleepDataStat.getSleepOut() < 1200 ? sleepDataStat.getSleepOut() + 1440 : sleepDataStat.getSleepOut();
                } else {
                    j4 = j5;
                }
                j5 = j4;
            }
            j = j5;
            j3 = 1200;
            ofj ofjVar = new ofj();
            if (i3 > 0) {
                ofjVar.j(totalDeepSleepTime / i3);
                ofjVar.k(totalLightlySleepTime / i3);
                ofjVar.l(totalRemTime / i3);
                ofjVar.m(totalWakeUpTime / i3);
                ofjVar.a();
                sleepTimeMonthBean.f((int) (sleepOut / i3));
            }
            if (i2 > 0) {
                sleepTimeMonthBean.e((int) (fallAsleep2 / i2));
            }
            sleepTimeMonthBean.g(ofjVar);
        }
        List<? extends SleepDataStat> list2 = beforeList;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i4 = 0;
        long sleepOut2 = j;
        long j6 = sleepOut2;
        for (SleepDataStat sleepDataStat2 : beforeList) {
            if (sleepDataStat2.getTotalSleepTime() > j) {
                i++;
                if (sleepDataStat2.getFallAsleep() >= j3) {
                    fallAsleep = sleepDataStat2.getFallAsleep();
                } else if (sleepDataStat2.getFallAsleep() >= j2) {
                    fallAsleep = sleepDataStat2.getFallAsleep() + 1440;
                } else {
                    f2b.o("SleepYearDataTransform", "date:" + sleepDataStat2.getDate() + "/before sleepInTime error:" + sleepDataStat2.getFallAsleep());
                    sleepOut2 += sleepDataStat2.getSleepOut() >= j3 ? sleepDataStat2.getSleepOut() + 1440 : sleepDataStat2.getSleepOut();
                }
                j6 += fallAsleep;
                i4++;
                sleepOut2 += sleepDataStat2.getSleepOut() >= j3 ? sleepDataStat2.getSleepOut() + 1440 : sleepDataStat2.getSleepOut();
            }
        }
        if (i > 0) {
            sleepTimeMonthBean.c((int) (sleepOut2 / i));
        }
        if (i4 > 0) {
            sleepTimeMonthBean.b((int) (j6 / i4));
        }
    }

    @NotNull
    public final ufj c(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<? extends SleepDataStat> sleepDataStatList) {
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).minusMonths(12L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).minusMonths(12L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!sleepDataStatList.isEmpty()) {
            int iK = h55.k(epochMilli);
            int iK2 = h55.k(epochMilli2);
            int iK3 = h55.k(chartLowestVisibleTime);
            int iK4 = h55.k(chartHighestVisibleTime);
            f2b.o("SleepYearDataTransform", "fetchSleepAverageData beforeStartTime:" + iK + "/beforeEndTime:" + iK2 + "/startTime:" + iK3 + "/endTime:" + iK4);
            for (SleepDataStat sleepDataStat : sleepDataStatList) {
                int date = sleepDataStat.getDate();
                if (iK <= date && date <= iK2) {
                    arrayList.add(sleepDataStat);
                }
                int date2 = sleepDataStat.getDate();
                if (iK3 <= date2 && date2 <= iK4) {
                    arrayList2.add(sleepDataStat);
                }
            }
        }
        ufj ufjVar = new ufj();
        ufjVar.d(e(chartLowestVisibleTime, chartHighestVisibleTime, arrayList2));
        b(arrayList2, arrayList, ufjVar);
        return ufjVar;
    }

    public final Pair<List<SleepBarData>, Integer> d(long startTime, long endTime, long chartLowestVisibleTime, List<? extends SleepBarData> dataList) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long totalMonths = Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().withDayOfMonth(1)).toTotalMonths();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        if (0 <= totalMonths) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusMonths(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                arrayList.add(new SleepBarData(epochMilli, 0L, 0L, 0L, 0L));
                if (chartLowestVisibleTime == epochMilli) {
                    i = (int) j;
                }
                if (j == totalMonths) {
                    break;
                }
                j++;
            }
        }
        for (SleepBarData sleepBarData : dataList) {
            arrayList.set((int) Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(sleepBarData.getTimestamp()), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths(), sleepBarData);
        }
        return new Pair<>(arrayList, Integer.valueOf(i));
    }

    public final List<SleepDataStat> e(long startTime, long endTime, List<? extends SleepDataStat> dataList) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long totalMonths = Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().withDayOfMonth(1)).toTotalMonths();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= totalMonths) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusMonths(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                SleepDataStat sleepDataStat = new SleepDataStat();
                sleepDataStat.setDate(wv8.a.d(epochMilli));
                arrayList.add(sleepDataStat);
                if (j == totalMonths) {
                    break;
                }
                j++;
            }
        }
        for (SleepDataStat sleepDataStat2 : dataList) {
            arrayList.set((int) Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(wv8.a.f(sleepDataStat2.getDate())), zoneIdSystemDefault).toLocalDate().withDayOfMonth(1)).toTotalMonths(), sleepDataStat2);
        }
        return arrayList;
    }
}
