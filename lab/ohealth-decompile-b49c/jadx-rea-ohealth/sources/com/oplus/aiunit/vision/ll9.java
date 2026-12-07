package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJa\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ll9;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "", "chartVisibleTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/mi9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;JLcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/mi9;", "startTime", "endTime", "chartLowestVisibleTime", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "lineList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "dataList", "Lkotlin/Triple;", "", "", "b", "(JJJLjava/util/List;Ljava/util/List;)Lkotlin/Triple;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvYearTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvYearTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvYearTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1869#2,2:186\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 HrvYearTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvYearTransform\n*L\n46#1:186,2\n169#1:188,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ll9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/ll9$a;", "", "<init>", "()V", "", "windowStartTime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)J", "", "TAG", "Ljava/lang/String;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ll9$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(long windowStartTime) {
            Instant instantOfEpochMilli = Instant.ofEpochMilli(windowStartTime);
            wv8 wv8Var = wv8.a;
            return LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c()).plusYears(1L).toLocalDate().atStartOfDay().atZone(wv8Var.c()).toInstant().toEpochMilli() - 1000;
        }

        public Companion() {
        }
    }

    @NotNull
    public final mi9 a(@NotNull List<PhysicalMentalStat> hrvStatList, long chartVisibleTime, @NotNull HrvDataType hrvDataType) {
        ArrayList arrayList;
        boolean z;
        long jU;
        long jA;
        float minHrv;
        float maxHrv;
        int avgHrv;
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        f2b.o("HrvYearTransform", "buildChartData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (hrvStatList.isEmpty()) {
            arrayList = arrayList2;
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
                long jA2 = h55.a(physicalMentalStat.getDate());
                TimeStampedCandleData timeStampedCandleData = new TimeStampedCandleData(jA2, minHrv, maxHrv);
                if (physicalMentalStat.getStressReminder() > 0) {
                    timeStampedCandleData.setExpandStr(String.valueOf(physicalMentalStat.getStressReminder()));
                }
                arrayList3.add(timeStampedCandleData);
                arrayList2.add(new TimeStampedData(jA2, f));
            }
            jCurrentTimeMillis = arrayList3.get(0).getTimestamp();
            jCurrentTimeMillis2 = arrayList3.get(arrayList3.size() - 1).getTimestamp();
            wv8 wv8Var = wv8.a;
            f2b.o("HrvYearTransform", "firstDataTime:" + wv8Var.q(jCurrentTimeMillis, "yyyyMMdd HH:mm") + "/lastDataTime:" + wv8Var.q(jCurrentTimeMillis2, "yyyyMMdd HH:mm"));
            arrayList = arrayList2;
            z = false;
        }
        wv8 wv8Var2 = wv8.a;
        long jU2 = wv8Var2.u(jCurrentTimeMillis);
        Companion companion = INSTANCE;
        long jA3 = companion.a(wv8Var2.u(jCurrentTimeMillis2));
        if (chartVisibleTime > 0) {
            jU = wv8Var2.u(chartVisibleTime);
            jA = companion.a(jU);
        } else {
            jU = wv8Var2.u(jA3);
            jA = jA3;
        }
        boolean z2 = z;
        long jT = wv8Var2.t(System.currentTimeMillis());
        if (jT < jA3) {
            jT = jA3;
        }
        long j = jT;
        f2b.o("HrvYearTransform", "later chartStartTime:" + wv8Var2.q(jU2, "yyyy-MM-dd HH:mm") + "/chartEndTime:" + wv8Var2.q(jT, "yyyy-MM-dd HH:mm") + "/!" + jA3 + "/lowestVisibleTime:" + wv8Var2.q(jU, "YYYY-MM-dd HH:mm") + "/highestVisibleTime:" + wv8Var2.q(jA, "yyyy-MM-dd HH:mm"));
        long j2 = jU;
        Triple<List<TimeStampedData>, List<TimeStampedCandleData>, Integer> tripleB = b(jU2, j, j2, arrayList, arrayList3);
        mi9 mi9Var = new mi9(tripleB.getFirst(), tripleB.getSecond(), hrvStatList, z2, jU2, j, j2, jA);
        mi9Var.j(tripleB.getThird().intValue());
        return mi9Var;
    }

    public final Triple<List<TimeStampedData>, List<TimeStampedCandleData>, Integer> b(long startTime, long endTime, long chartLowestVisibleTime, List<TimeStampedData> lineList, List<TimeStampedCandleData> dataList) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
        wv8 wv8Var = wv8.a;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c());
        long totalMonths = Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), wv8Var.c()).toLocalDate().atStartOfDay().toLocalDate().withDayOfMonth(1)).toTotalMonths();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        if (0 <= totalMonths) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusMonths(j).atZone(wv8.a.c()).toInstant().toEpochMilli();
                arrayList.add(new TimeStampedCandleData(epochMilli, -10.0f, -10.0f));
                if (chartLowestVisibleTime == epochMilli) {
                    i = (int) j;
                }
                if (j == totalMonths) {
                    break;
                }
                j++;
            }
        }
        for (TimeStampedCandleData timeStampedCandleData : dataList) {
            arrayList.set((int) Period.between(localDateTimeOfInstant.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedCandleData.getTimestamp()), wv8.a.c()).toLocalDate().withDayOfMonth(1)).toTotalMonths(), timeStampedCandleData);
        }
        if (lineList.isEmpty()) {
            lineList.add(new TimeStampedData(startTime, -10.0f));
            lineList.add(new TimeStampedData(endTime, -10.0f));
        }
        return new Triple<>(lineList, arrayList, Integer.valueOf(i));
    }
}
