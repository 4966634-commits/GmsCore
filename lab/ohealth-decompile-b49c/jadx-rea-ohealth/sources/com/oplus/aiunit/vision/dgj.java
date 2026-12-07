package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import com.oplus.aiunit.vision.abj;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\u00020!2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b\"\u0010#J3\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b$\u0010\u001b¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/dgj;", "", "<init>", "()V", "", "beforeChartLowestVisibleTime", "curLowestVisibleTime", "curHighestVisibleTime", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "Lcom/oplus/aiunit/vision/kwi;", "b", "(JJJLjava/util/List;)Lcom/oplus/aiunit/vision/kwi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/kwi;", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/oplus/aiunit/vision/lxi;", "e", "(JJLjava/util/List;)Lcom/oplus/aiunit/vision/lxi;", "startTime", "endTime", "Lcom/heytap/health/core/widget/charts/data/SleepBarData;", "dataList", "f", "(JJLjava/util/List;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ofj;", "c", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/ofj;", "leftList", "rightList", "Lcom/oplus/aiunit/vision/abj;", "d", "(Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/abj;", "g", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepWeekDataTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepWeekDataTransform.kt\ncom/heytap/health/sleep/week/model/SleepWeekDataTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,455:1\n1869#2,2:456\n1869#2,2:458\n1869#2,2:460\n1869#2,2:462\n1869#2,2:464\n1869#2,2:466\n1869#2,2:468\n1869#2,2:470\n*S KotlinDebug\n*F\n+ 1 SleepWeekDataTransform.kt\ncom/heytap/health/sleep/week/model/SleepWeekDataTransform\n*L\n25#1:456,2\n60#1:458,2\n182#1:460,2\n244#1:462,2\n312#1:464,2\n351#1:466,2\n374#1:468,2\n444#1:470,2\n*E\n"})
/* loaded from: classes11.dex */
public final class dgj {
    @NotNull
    public final kwi a(@NotNull List<SleepDataStat> sleepDataStatList) {
        long j;
        boolean z;
        long j2;
        long j3;
        long epochMilli;
        long j4;
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        f2b.o("SleepWeekDataTransform", "buildChartData");
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (sleepDataStatList.isEmpty()) {
            j = jCurrentTimeMillis;
            z = true;
            j2 = 1000;
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate();
            DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
            long epochMilli2 = localDate.with((TemporalAdjuster) dayOfWeek).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            j3 = 1;
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().plusWeeks(1L).with((TemporalAdjuster) dayOfWeek).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000;
            j4 = epochMilli2;
        } else {
            for (SleepDataStat sleepDataStat : sleepDataStatList) {
                SleepBarData sleepBarData = new SleepBarData();
                sleepBarData.setTimestamp(h55.a(sleepDataStat.getDate()));
                long j5 = 60;
                long j6 = 1000;
                sleepBarData.setDeepSleep(sleepDataStat.getTotalDeepSleepTime() * j5 * j6);
                sleepBarData.setLightSleep(sleepDataStat.getTotalLightlySleepTime() * j5 * j6);
                sleepBarData.setEyeMovement(sleepDataStat.getTotalRemTime() * j5 * j6);
                sleepBarData.setAwake(sleepDataStat.getTotalWakeUpTime() * j5 * j6);
                arrayList.add(sleepBarData);
                jCurrentTimeMillis = jCurrentTimeMillis;
            }
            j = jCurrentTimeMillis;
            j2 = 1000;
            long timestamp = ((SleepBarData) arrayList.get(0)).getTimestamp();
            long timestamp2 = ((SleepBarData) arrayList.get(arrayList.size() - 1)).getTimestamp();
            wv8 wv8Var = wv8.a;
            f2b.o("SleepWeekDataTransform", "firstDataTime:" + wv8Var.q(timestamp, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var.q(timestamp2, "yyyyMMdd HH:mm"));
            LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), zoneIdSystemDefault).toLocalDate();
            DayOfWeek dayOfWeek2 = DayOfWeek.MONDAY;
            long epochMilli3 = localDate2.with((TemporalAdjuster) dayOfWeek2).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp2), zoneIdSystemDefault).toLocalDate().plusWeeks(1L).with((TemporalAdjuster) dayOfWeek2).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000;
            j4 = epochMilli3;
            z = false;
            j3 = 1;
        }
        long epochMilli4 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().plusWeeks(j3).with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - j2;
        if (epochMilli4 < epochMilli) {
            epochMilli4 = epochMilli;
        }
        long epochMilli5 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), zoneIdSystemDefault).toLocalDate().minusDays(6L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        wv8 wv8Var2 = wv8.a;
        f2b.o("SleepWeekDataTransform", "later firstDataTime:" + wv8Var2.q(j4, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var2.q(epochMilli, "yyyyMMdd HH:mm") + "/lowestVisibleTime:" + wv8Var2.q(epochMilli5, "yyyyMMdd HH:mm"));
        long j7 = epochMilli4;
        return new kwi(f(j4, j7, arrayList), sleepDataStatList, z, j4, j7, epochMilli5, epochMilli);
    }

    @NotNull
    public final kwi b(long beforeChartLowestVisibleTime, long curLowestVisibleTime, long curHighestVisibleTime, @NotNull List<SleepDataStat> sleepDataStatList) {
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        f2b.o("SleepWeekDataTransform", "buildDataFromTimeRange");
        ArrayList arrayList = new ArrayList();
        for (SleepDataStat sleepDataStat : sleepDataStatList) {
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
        return new kwi(f(beforeChartLowestVisibleTime, curHighestVisibleTime, arrayList), sleepDataStatList, sleepDataStatList.isEmpty(), beforeChartLowestVisibleTime, curHighestVisibleTime, curLowestVisibleTime, curHighestVisibleTime);
    }

    public final ofj c(List<? extends SleepDataStat> dataList) {
        List<? extends SleepDataStat> list = dataList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        int totalDeepSleepTime = 0;
        int totalLightlySleepTime = 0;
        int totalRemTime = 0;
        int totalWakeUpTime = 0;
        for (SleepDataStat sleepDataStat : dataList) {
            sleepDataStat.getTotalSleepTime();
            totalDeepSleepTime += (int) sleepDataStat.getTotalDeepSleepTime();
            totalLightlySleepTime += (int) sleepDataStat.getTotalLightlySleepTime();
            totalRemTime += (int) sleepDataStat.getTotalRemTime();
            totalWakeUpTime += (int) sleepDataStat.getTotalWakeUpTime();
            if (sleepDataStat.getTotalSleepTime() > 0) {
                i++;
            }
        }
        ofj ofjVar = new ofj();
        if (i > 0) {
            ofjVar.j(totalDeepSleepTime / i);
            ofjVar.k(totalLightlySleepTime / i);
            ofjVar.l(totalRemTime / i);
            ofjVar.m(totalWakeUpTime / i);
            ofjVar.a();
        }
        return ofjVar;
    }

    public final abj d(List<? extends SleepDataStat> leftList, List<? extends SleepDataStat> rightList) {
        abj abjVar = new abj();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (SleepDataStat sleepDataStat : leftList) {
            if (sleepDataStat.getTotalSleepTime() > 0) {
                int iB = rzn.b(sleepDataStat.getCheckedSleepScore()) > 0 ? rzn.b(sleepDataStat.getCheckedSleepScore()) : rzn.b(sleepDataStat.getSleepScore());
                if (iB > 0) {
                    i += iB;
                    i2++;
                }
                arrayList.add(Integer.valueOf(iB));
            } else {
                arrayList.add(0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        int date = 0;
        int i4 = 0;
        int i5 = 0;
        for (SleepDataStat sleepDataStat2 : rightList) {
            if (sleepDataStat2.getTotalSleepTime() > 0) {
                int iB2 = rzn.b(sleepDataStat2.getCheckedSleepScore()) > 0 ? rzn.b(sleepDataStat2.getCheckedSleepScore()) : rzn.b(sleepDataStat2.getSleepScore());
                if (iB2 > 0) {
                    i5 += iB2;
                    i4++;
                }
                arrayList2.add(Integer.valueOf(iB2));
                if (iB2 > i3) {
                    date = sleepDataStat2.getDate();
                    i3 = iB2;
                }
            } else {
                arrayList2.add(0);
            }
        }
        abj.a aVar = new abj.a();
        aVar.c(i3);
        aVar.d(h55.a(date));
        abjVar.q(i2 > 0 ? i / i2 : 0);
        abjVar.m(i4 > 0 ? i5 / i4 : 0);
        abjVar.o(arrayList);
        abjVar.k(arrayList2);
        abjVar.r(aVar);
        return abjVar;
    }

    @NotNull
    public final lxi e(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<? extends SleepDataStat> sleepDataStatList) {
        long j;
        int i;
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        lxi lxiVar = new lxi();
        qfj qfjVar = new qfj();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (sleepDataStatList.isEmpty()) {
            j = epochMilli;
        } else {
            int iK = h55.k(epochMilli);
            int iK2 = h55.k(epochMilli2);
            int iK3 = h55.k(chartLowestVisibleTime);
            int iK4 = h55.k(chartHighestVisibleTime);
            f2b.o("SleepWeekDataTransform", "fetchSleepAverageData beforeStartTime:" + iK + "/beforeEndTime:" + iK2 + "/startTime:" + iK3 + "/endTime:" + iK4);
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            Iterator it = sleepDataStatList.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                SleepDataStat sleepDataStat = (SleepDataStat) it.next();
                long j2 = epochMilli;
                int date = sleepDataStat.getDate();
                if (iK > date || date > iK2) {
                    i = iK;
                } else {
                    i = iK;
                    if (wv8.a.w(h55.a(sleepDataStat.getDate()))) {
                        arrayList3.add(sleepDataStat);
                    } else {
                        arrayList4.add(sleepDataStat);
                    }
                    arrayList.add(sleepDataStat);
                }
                int date2 = sleepDataStat.getDate();
                if (iK3 <= date2 && date2 <= iK4) {
                    if (wv8.a.w(h55.a(sleepDataStat.getDate()))) {
                        arrayList5.add(sleepDataStat);
                    } else {
                        arrayList6.add(sleepDataStat);
                    }
                    arrayList2.add(sleepDataStat);
                }
                it = it2;
                epochMilli = j2;
                iK = i;
            }
            qfjVar.v(c(arrayList));
            qfjVar.w(c(arrayList3));
            qfjVar.x(c(arrayList4));
            qfjVar.p(c(arrayList2));
            qfjVar.q(c(arrayList5));
            qfjVar.r(c(arrayList6));
            epochMilli2 = epochMilli2;
            j = epochMilli;
        }
        List<SleepDataStat> listG = g(j, epochMilli2, arrayList);
        long j3 = epochMilli2;
        long j4 = j;
        List<SleepDataStat> listG2 = g(chartLowestVisibleTime, chartHighestVisibleTime, arrayList2);
        qfjVar.t(j4);
        qfjVar.s(j3);
        qfjVar.n(chartLowestVisibleTime);
        qfjVar.m(chartHighestVisibleTime);
        qfjVar.u(listG);
        qfjVar.o(listG2);
        lxiVar.d(qfjVar);
        abj abjVarD = d(listG, listG2);
        abjVarD.p(j4);
        abjVarD.n(j3);
        abjVarD.l(chartLowestVisibleTime);
        abjVarD.j(chartHighestVisibleTime);
        lxiVar.c(abjVarD);
        return lxiVar;
    }

    public final List<SleepBarData> f(long startTime, long endTime, List<? extends SleepBarData> dataList) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= epochDay) {
            while (true) {
                arrayList.add(new SleepBarData(localDateTimeOfInstant.plusDays(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli(), 0L, 0L, 0L, 0L));
                if (j == epochDay) {
                    break;
                }
                j++;
            }
        }
        for (SleepBarData sleepBarData : dataList) {
            arrayList.set((int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(sleepBarData.getTimestamp()), zoneIdSystemDefault).toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay()), sleepBarData);
        }
        return arrayList;
    }

    public final List<SleepDataStat> g(long startTime, long endTime, List<? extends SleepDataStat> dataList) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= epochDay) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusDays(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                SleepDataStat sleepDataStat = new SleepDataStat();
                sleepDataStat.setDate(wv8.a.d(epochMilli));
                arrayList.add(sleepDataStat);
                if (j == epochDay) {
                    break;
                }
                j++;
            }
        }
        for (SleepDataStat sleepDataStat2 : dataList) {
            arrayList.set((int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(wv8.a.f(sleepDataStat2.getDate())), zoneIdSystemDefault).toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay()), sleepDataStat2);
        }
        return arrayList;
    }
}
