package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/w7j;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "Lcom/oplus/aiunit/vision/kwi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/oplus/aiunit/vision/kwi;", "", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/oplus/aiunit/vision/ufj;", "c", "(JJLjava/util/List;)Lcom/oplus/aiunit/vision/ufj;", "startTime", "endTime", "Lcom/heytap/health/core/widget/charts/data/SleepBarData;", "dataList", "d", "(JJLjava/util/List;)Ljava/util/List;", "curList", "beforeList", "sleepTimeMonthBean", "", "b", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/ufj;)V", "e", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepMonthDataTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepMonthDataTransform.kt\ncom/heytap/health/sleep/month/model/SleepMonthDataTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n1869#2,2:360\n1869#2,2:362\n1869#2,2:364\n1869#2,2:366\n1869#2,2:368\n1869#2,2:370\n*S KotlinDebug\n*F\n+ 1 SleepMonthDataTransform.kt\ncom/heytap/health/sleep/month/model/SleepMonthDataTransform\n*L\n35#1:360,2\n144#1:362,2\n213#1:364,2\n247#1:366,2\n291#1:368,2\n348#1:370,2\n*E\n"})
/* loaded from: classes11.dex */
public final class w7j {
    @NotNull
    public final kwi a(@NotNull List<SleepDataStat> sleepDataStatList) {
        boolean z;
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        f2b.o("SleepMonthDataTransform", "buildChartData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (sleepDataStatList.isEmpty()) {
            z = true;
        } else {
            for (SleepDataStat sleepDataStat : sleepDataStatList) {
                SleepBarData sleepBarData = new SleepBarData();
                sleepBarData.setTimestamp(wv8.a.f(sleepDataStat.getDate()));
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
            f2b.o("SleepMonthDataTransform", "firstDataTime:" + wv8Var.q(jCurrentTimeMillis, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var.q(jCurrentTimeMillis2, "yyyyMMdd HH:mm"));
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        wv8 wv8Var2 = wv8.a;
        long jK = wv8Var2.k(jCurrentTimeMillis2);
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(jK), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli2), zoneIdSystemDefault).toLocalDate().plusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1;
        if (jK >= epochMilli3) {
            epochMilli3 = jK;
        }
        long jK2 = wv8Var2.k(System.currentTimeMillis());
        if (jK2 < epochMilli3) {
            jK2 = epochMilli3;
        }
        boolean z2 = z;
        f2b.o("SleepMonthDataTransform", "later firstDataTime:" + wv8Var2.q(epochMilli, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var2.q(epochMilli3, "yyyyMMdd HH:mm") + "/lowestVisibleTime:" + wv8Var2.q(epochMilli2, "yyyyMMdd HH:mm"));
        long j3 = jK2;
        return new kwi(d(epochMilli, j3, arrayList), sleepDataStatList, z2, epochMilli, j3, epochMilli2, epochMilli3);
    }

    public final void b(List<? extends SleepDataStat> curList, List<? extends SleepDataStat> beforeList, ufj sleepTimeMonthBean) {
        long j;
        Iterator it;
        List<? extends SleepDataStat> list = curList;
        if (list == null || list.isEmpty()) {
            j = 0;
        } else {
            Iterator it2 = curList.iterator();
            int i = 0;
            int totalDeepSleepTime = 0;
            int totalLightlySleepTime = 0;
            int totalRemTime = 0;
            int totalWakeUpTime = 0;
            long jB = 0;
            int i2 = 0;
            long j2 = 0;
            while (it2.hasNext()) {
                SleepDataStat sleepDataStat = (SleepDataStat) it2.next();
                sleepDataStat.getTotalSleepTime();
                totalDeepSleepTime += (int) sleepDataStat.getTotalDeepSleepTime();
                totalLightlySleepTime += (int) sleepDataStat.getTotalLightlySleepTime();
                totalRemTime += (int) sleepDataStat.getTotalRemTime();
                totalWakeUpTime += (int) sleepDataStat.getTotalWakeUpTime();
                if (sleepDataStat.getTotalSleepTime() > 0) {
                    int i3 = i + 1;
                    int iA = v5j.a.a((int) sleepDataStat.getFallAsleep());
                    if (iA > 0) {
                        j2 += iA;
                        i2++;
                        it = it2;
                    } else {
                        it = it2;
                        f2b.o("SleepMonthDataTransform", "date:" + sleepDataStat.getDate() + "/cur sleepInTime error:" + sleepDataStat.getFallAsleep());
                    }
                    jB += r4.b((int) sleepDataStat.getSleepOut());
                    i = i3;
                } else {
                    it = it2;
                }
                it2 = it;
            }
            j = 0;
            ofj ofjVar = new ofj();
            if (i > 0) {
                ofjVar.j(totalDeepSleepTime / i);
                ofjVar.k(totalLightlySleepTime / i);
                ofjVar.l(totalRemTime / i);
                ofjVar.m(totalWakeUpTime / i);
                ofjVar.a();
                sleepTimeMonthBean.f((int) (jB / i));
            }
            if (i2 > 0) {
                sleepTimeMonthBean.e((int) (j2 / i2));
            }
            sleepTimeMonthBean.g(ofjVar);
        }
        List<? extends SleepDataStat> list2 = beforeList;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        long jB2 = j;
        long j3 = jB2;
        int i4 = 0;
        int i5 = 0;
        for (SleepDataStat sleepDataStat2 : beforeList) {
            if (sleepDataStat2.getTotalSleepTime() > j) {
                i5++;
                int iA2 = v5j.a.a((int) sleepDataStat2.getFallAsleep());
                if (iA2 > 0) {
                    j3 += iA2;
                    i4++;
                } else {
                    f2b.o("SleepMonthDataTransform", "date:" + sleepDataStat2.getDate() + "/before sleepInTime error:" + sleepDataStat2.getFallAsleep());
                }
                jB2 += r11.b((int) sleepDataStat2.getSleepOut());
            }
        }
        if (i5 > 0) {
            sleepTimeMonthBean.c((int) (jB2 / i5));
        }
        if (i4 > 0) {
            sleepTimeMonthBean.b((int) (j3 / i4));
        }
    }

    @NotNull
    public final ufj c(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<? extends SleepDataStat> sleepDataStatList) {
        long epochMilli;
        long epochMilli2;
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        wv8 wv8Var = wv8.a;
        if (wv8Var.v(chartLowestVisibleTime)) {
            epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000;
        } else {
            long epochMilli3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli2 = epochMilli3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!sleepDataStatList.isEmpty()) {
            int iD = wv8Var.d(epochMilli2);
            int iD2 = wv8Var.d(epochMilli);
            int iD3 = wv8Var.d(chartLowestVisibleTime);
            int iD4 = wv8Var.d(chartHighestVisibleTime);
            f2b.o("SleepMonthDataTransform", "fetchSleepAverageData beforeStartTime:" + iD + "/beforeEndTime:" + iD2 + "/startTime:" + iD3 + "/endTime:" + iD4);
            for (SleepDataStat sleepDataStat : sleepDataStatList) {
                int date = sleepDataStat.getDate();
                if (iD <= date && date <= iD2) {
                    arrayList.add(sleepDataStat);
                }
                int date2 = sleepDataStat.getDate();
                if (iD3 <= date2 && date2 <= iD4) {
                    arrayList2.add(sleepDataStat);
                }
            }
        }
        ufj ufjVar = new ufj();
        ufjVar.d(e(chartLowestVisibleTime, chartHighestVisibleTime, arrayList2));
        b(arrayList2, arrayList, ufjVar);
        return ufjVar;
    }

    public final List<SleepBarData> d(long startTime, long endTime, List<? extends SleepBarData> dataList) {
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

    public final List<SleepDataStat> e(long startTime, long endTime, List<? extends SleepDataStat> dataList) {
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
