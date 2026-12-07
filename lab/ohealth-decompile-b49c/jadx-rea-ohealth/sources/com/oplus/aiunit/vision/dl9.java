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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJS\u0010\u0016\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00150\u00142\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/dl9;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "", "chartVisibleTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/mi9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;JLcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/mi9;", "startTime", "endTime", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "lineList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "dataList", "Lkotlin/Pair;", "", "b", "(JJLjava/util/List;Ljava/util/List;)Lkotlin/Pair;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvWeekTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvWeekTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvWeekTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1869#2,2:172\n1869#2,2:174\n*S KotlinDebug\n*F\n+ 1 HrvWeekTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvWeekTransform\n*L\n37#1:172,2\n155#1:174,2\n*E\n"})
/* loaded from: classes10.dex */
public final class dl9 {
    @NotNull
    public final mi9 a(@NotNull List<PhysicalMentalStat> hrvStatList, long chartVisibleTime, @NotNull HrvDataType hrvDataType) {
        String str;
        ArrayList arrayList;
        long jS;
        long jR;
        boolean z;
        long j;
        long j2;
        float minHrv;
        float maxHrv;
        int avgHrv;
        HrvDataType hrvDataType2 = hrvDataType;
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        Intrinsics.checkNotNullParameter(hrvDataType2, "hrvDataType");
        f2b.o("HrvWeekTransform", "buildChartData chartVisibleTime:" + chartVisibleTime);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "yyyyMMdd HH:mm";
        if (hrvStatList.isEmpty()) {
            str = "yyyyMMdd HH:mm";
            arrayList = arrayList2;
            wv8 wv8Var = wv8.a;
            jS = wv8Var.s(jCurrentTimeMillis);
            jR = wv8Var.r(jCurrentTimeMillis);
            z = true;
            j = jS;
            j2 = jR;
        } else {
            for (PhysicalMentalStat physicalMentalStat : hrvStatList) {
                if (hrvDataType2 == HrvDataType.SLEEP) {
                    minHrv = physicalMentalStat.getMinSleepHrv();
                    maxHrv = physicalMentalStat.getMaxSleepHrv();
                    avgHrv = physicalMentalStat.getAvgSleepHrv();
                } else {
                    minHrv = physicalMentalStat.getMinHrv();
                    maxHrv = physicalMentalStat.getMaxHrv();
                    avgHrv = physicalMentalStat.getAvgHrv();
                }
                float f = avgHrv;
                String str3 = str2;
                long jA = h55.a(physicalMentalStat.getDate());
                TimeStampedCandleData timeStampedCandleData = new TimeStampedCandleData(jA, minHrv, maxHrv);
                if (physicalMentalStat.getStressReminder() > 0) {
                    timeStampedCandleData.setExpandStr(String.valueOf(physicalMentalStat.getStressReminder()));
                }
                arrayList3.add(timeStampedCandleData);
                arrayList2.add(new TimeStampedData(jA, f));
                hrvDataType2 = hrvDataType;
                str2 = str3;
            }
            long timestamp = arrayList3.get(0).getTimestamp();
            long timestamp2 = arrayList3.get(arrayList3.size() - 1).getTimestamp();
            wv8 wv8Var2 = wv8.a;
            str = str2;
            String strQ = wv8Var2.q(timestamp, str);
            String strQ2 = wv8Var2.q(timestamp2, str);
            StringBuilder sb = new StringBuilder();
            arrayList = arrayList2;
            sb.append("firstDataTime:");
            sb.append(strQ);
            sb.append("/lastDataTime:");
            sb.append(strQ2);
            f2b.o("HrvWeekTransform", sb.toString());
            long jS2 = wv8Var2.s(timestamp);
            long jR2 = wv8Var2.r(timestamp2);
            long jR3 = wv8Var2.r(jCurrentTimeMillis);
            if (jR3 < jR2) {
                jR3 = jR2;
            }
            if (chartVisibleTime > 0) {
                long jS3 = wv8Var2.s(chartVisibleTime);
                jR = wv8Var2.r(chartVisibleTime);
                jS = jS3;
            } else {
                jS = wv8Var2.s(jR2);
                jR = wv8Var2.r(jR2);
            }
            z = false;
            j = jS2;
            j2 = jR3;
        }
        wv8 wv8Var3 = wv8.a;
        String strQ3 = wv8Var3.q(j, str);
        String strQ4 = wv8Var3.q(j2, str);
        String strQ5 = wv8Var3.q(jS, str);
        String strQ6 = wv8Var3.q(jR, str);
        StringBuilder sb2 = new StringBuilder();
        long j3 = jR;
        sb2.append("later chartStartTime:");
        sb2.append(strQ3);
        sb2.append("/chartEndTime:");
        sb2.append(strQ4);
        sb2.append("/lowestVisibleTime:");
        sb2.append(strQ5);
        sb2.append("/highestVisibleTime:");
        sb2.append(strQ6);
        f2b.o("HrvWeekTransform", sb2.toString());
        long j4 = j2;
        Pair<List<TimeStampedData>, List<TimeStampedCandleData>> pairB = b(j, j4, arrayList, arrayList3);
        return new mi9(pairB.getFirst(), pairB.getSecond(), hrvStatList, z, j, j4, jS, j3);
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
