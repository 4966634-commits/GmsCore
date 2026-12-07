package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJS\u0010\u0016\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00150\u00142\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ck9;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "", "chartVisibleTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/mi9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;JLcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/mi9;", "startTime", "endTime", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "lineList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "dataList", "Lkotlin/Pair;", "", "b", "(JJLjava/util/List;Ljava/util/List;)Lkotlin/Pair;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvMonthTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvMonthTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvMonthTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1869#2,2:172\n1869#2,2:174\n*S KotlinDebug\n*F\n+ 1 HrvMonthTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvMonthTransform\n*L\n31#1:172,2\n154#1:174,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ck9 {
    @NotNull
    public final mi9 a(@NotNull List<PhysicalMentalStat> hrvStatList, long chartVisibleTime, @NotNull HrvDataType hrvDataType) {
        ArrayList arrayList;
        boolean z;
        float minHrv;
        float maxHrv;
        int avgHrv;
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        f2b.o("HrvMonthTransform", "buildChartData chartVisibleTime:" + chartVisibleTime);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (hrvStatList.isEmpty()) {
            arrayList = arrayList3;
            z = true;
        } else {
            for (PhysicalMentalStat physicalMentalStat : hrvStatList) {
                if (hrvDataType == HrvDataType.SLEEP) {
                    minHrv = physicalMentalStat.getMinSleepHrv();
                    maxHrv = physicalMentalStat.getMaxSleepHrv();
                    avgHrv = physicalMentalStat.getAvgSleepHrv();
                } else {
                    minHrv = physicalMentalStat.getMinHrv();
                    maxHrv = physicalMentalStat.getMaxHrv();
                    avgHrv = physicalMentalStat.getAvgHrv();
                }
                float f = avgHrv;
                long jA = h55.a(physicalMentalStat.getDate());
                TimeStampedCandleData timeStampedCandleData = new TimeStampedCandleData(jA, minHrv, maxHrv);
                if (physicalMentalStat.getStressReminder() > 0) {
                    timeStampedCandleData.setExpandStr(String.valueOf(physicalMentalStat.getStressReminder()));
                }
                arrayList3.add(timeStampedCandleData);
                arrayList2.add(new TimeStampedData(jA, f));
            }
            jCurrentTimeMillis = arrayList3.get(0).getTimestamp();
            jCurrentTimeMillis2 = arrayList3.get(arrayList3.size() - 1).getTimestamp();
            wv8 wv8Var = wv8.a;
            f2b.o("HrvMonthTransform", "firstDataTime:" + wv8Var.q(jCurrentTimeMillis, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var.q(jCurrentTimeMillis2, "yyyyMMdd HH:mm"));
            arrayList = arrayList3;
            z = false;
        }
        wv8 wv8Var2 = wv8.a;
        long jL = wv8Var2.l(jCurrentTimeMillis);
        long jK = wv8Var2.k(jCurrentTimeMillis2);
        long jL2 = chartVisibleTime > 0 ? wv8Var2.l(chartVisibleTime) : wv8Var2.l(jK);
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(jL2), wv8Var2.c()).toLocalDate().plusDays(31L).atStartOfDay().atZone(wv8Var2.c()).toInstant().toEpochMilli() - 1;
        if (jK < epochMilli) {
            jK = epochMilli;
        }
        long jK2 = wv8Var2.k(System.currentTimeMillis());
        if (jK2 < jK) {
            jK2 = jK;
        }
        String strQ = wv8Var2.q(jL, "yyyyMMdd HH:mm");
        String strQ2 = wv8Var2.q(jK2, "yyyyMMdd HH:mm");
        String strQ3 = wv8Var2.q(jL2, "yyyyMMdd HH:mm");
        String strQ4 = wv8Var2.q(epochMilli, "yyyyMMdd HH:mm");
        StringBuilder sb = new StringBuilder();
        long j = jL2;
        sb.append("later chartStartTime:");
        sb.append(strQ);
        sb.append("/chartEndTime:");
        sb.append(strQ2);
        sb.append("/lowestVisibleTime:");
        sb.append(strQ3);
        sb.append("/highestVisibleTime:");
        sb.append(strQ4);
        f2b.o("HrvMonthTransform", sb.toString());
        Pair<List<TimeStampedData>, List<TimeStampedCandleData>> pairB = b(jL, jK2, arrayList2, arrayList);
        return new mi9(pairB.getFirst(), pairB.getSecond(), hrvStatList, z, jL, jK2, j, epochMilli);
    }

    public final Pair<List<TimeStampedData>, List<TimeStampedCandleData>> b(long startTime, long endTime, List<TimeStampedData> lineList, List<TimeStampedCandleData> dataList) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
        wv8 wv8Var = wv8.a;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c());
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), wv8Var.c()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= epochDay) {
            while (true) {
                arrayList.add(new TimeStampedCandleData(localDateTimeOfInstant.plusDays(j).atZone(wv8.a.c()).toInstant().toEpochMilli(), -10.0f, -10.0f));
                if (j == epochDay) {
                    break;
                }
                j++;
            }
        }
        for (TimeStampedCandleData timeStampedCandleData : dataList) {
            arrayList.set((int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedCandleData.getTimestamp()), wv8.a.c()).toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay()), timeStampedCandleData);
        }
        if (lineList.isEmpty()) {
            lineList.add(new TimeStampedData(startTime, -10.0f));
            lineList.add(new TimeStampedData(endTime, -10.0f));
        }
        return new Pair<>(lineList, arrayList);
    }
}
