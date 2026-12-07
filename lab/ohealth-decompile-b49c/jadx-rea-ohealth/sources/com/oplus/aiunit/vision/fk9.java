package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/fk9;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "dayStatList", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)I", "", "chartLowestVisibleTime", "chartHighestVisibleTime", "hrvStatList", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "Lcom/oplus/aiunit/vision/xk9;", "b", "(JJLjava/util/List;Lcom/heytap/health/healthbase/util/HealthFrgType;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/xk9;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvSameTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvSameTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvSameTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1869#2,2:192\n1869#2,2:194\n1869#2,2:196\n1869#2,2:198\n*S KotlinDebug\n*F\n+ 1 HrvSameTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvSameTransform\n*L\n24#1:192,2\n85#1:194,2\n102#1:196,2\n142#1:198,2\n*E\n"})
/* loaded from: classes10.dex */
public final class fk9 {
    public final int a(@NotNull List<PhysicalMentalStat> dayStatList, @NotNull HrvDataType hrvDataType) {
        int avgHrv;
        Intrinsics.checkNotNullParameter(dayStatList, "dayStatList");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        int i = 0;
        int i2 = 0;
        for (PhysicalMentalStat physicalMentalStat : dayStatList) {
            if (hrvDataType == HrvDataType.ALL_DAY) {
                if (physicalMentalStat.getAvgHrv() > 0) {
                    avgHrv = physicalMentalStat.getAvgHrv();
                    i2 += avgHrv;
                    i++;
                }
            } else if (physicalMentalStat.getAvgSleepHrv() > 0) {
                avgHrv = physicalMentalStat.getAvgSleepHrv();
                i2 += avgHrv;
                i++;
            }
        }
        if (i > 0) {
            return i2 / i;
        }
        return 0;
    }

    @NotNull
    public final xk9 b(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<PhysicalMentalStat> hrvStatList, @NotNull HealthFrgType healthFrgType, @NotNull HrvDataType hrvDataType) {
        long epochMilli;
        long epochMilli2;
        int avgHrv;
        int avgHrv2;
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (healthFrgType == HealthFrgType.WEEK) {
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        } else if (healthFrgType == HealthFrgType.MONTH) {
            epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        } else {
            epochMilli = 0;
            epochMilli2 = 0;
        }
        ArrayList<PhysicalMentalStat> arrayList = new ArrayList();
        ArrayList<PhysicalMentalStat> arrayList2 = new ArrayList();
        for (PhysicalMentalStat physicalMentalStat : hrvStatList) {
            long jF = wv8.a.f(physicalMentalStat.getDate());
            if (epochMilli <= jF && jF <= epochMilli2) {
                arrayList.add(physicalMentalStat);
            }
            if (chartLowestVisibleTime <= jF && jF <= chartHighestVisibleTime) {
                arrayList2.add(physicalMentalStat);
            }
        }
        int i = 0;
        int minHrv = 0;
        int maxHrv = 0;
        int avgHrv3 = 0;
        int i2 = 0;
        int i3 = 0;
        int avgHrv4 = 0;
        for (PhysicalMentalStat physicalMentalStat2 : arrayList2) {
            if (hrvDataType == HrvDataType.ALL_DAY) {
                if (minHrv == 0 || minHrv > physicalMentalStat2.getMinHrv()) {
                    minHrv = physicalMentalStat2.getMinHrv();
                }
                if (maxHrv < physicalMentalStat2.getMaxHrv()) {
                    maxHrv = physicalMentalStat2.getMaxHrv();
                }
                if (avgHrv3 == 0 || avgHrv3 > physicalMentalStat2.getAvgHrv()) {
                    avgHrv3 = physicalMentalStat2.getAvgHrv();
                }
                if (avgHrv4 < physicalMentalStat2.getAvgHrv()) {
                    avgHrv4 = physicalMentalStat2.getAvgHrv();
                }
                if (physicalMentalStat2.getAvgHrv() > 0) {
                    avgHrv2 = physicalMentalStat2.getAvgHrv();
                    i3 += avgHrv2;
                    i2++;
                }
            } else {
                if (minHrv == 0 || minHrv > physicalMentalStat2.getMinSleepHrv()) {
                    minHrv = physicalMentalStat2.getMinSleepHrv();
                }
                if (maxHrv < physicalMentalStat2.getMaxSleepHrv()) {
                    maxHrv = physicalMentalStat2.getMaxSleepHrv();
                }
                if (avgHrv3 == 0 || avgHrv3 > physicalMentalStat2.getAvgSleepHrv()) {
                    avgHrv3 = physicalMentalStat2.getAvgSleepHrv();
                }
                if (avgHrv4 < physicalMentalStat2.getAvgSleepHrv()) {
                    avgHrv4 = physicalMentalStat2.getAvgSleepHrv();
                }
                if (physicalMentalStat2.getAvgSleepHrv() > 0) {
                    avgHrv2 = physicalMentalStat2.getAvgSleepHrv();
                    i3 += avgHrv2;
                    i2++;
                }
            }
        }
        int i4 = 0;
        for (PhysicalMentalStat physicalMentalStat3 : arrayList) {
            if (hrvDataType == HrvDataType.ALL_DAY) {
                if (physicalMentalStat3.getAvgHrv() > 0) {
                    avgHrv = physicalMentalStat3.getAvgHrv();
                    i += avgHrv;
                    i4++;
                }
            } else if (physicalMentalStat3.getAvgSleepHrv() > 0) {
                avgHrv = physicalMentalStat3.getAvgSleepHrv();
                i += avgHrv;
                i4++;
            }
        }
        Object obj = !arrayList2.isEmpty() ? arrayList2.get(arrayList2.size() - 1) : null;
        ai9 ai9Var = new ai9();
        if (i2 > 0) {
            ai9Var.f(i3 / i2);
        }
        if (i4 > 0) {
            ai9Var.e(i / i4);
        }
        PhysicalMentalStat physicalMentalStat4 = (PhysicalMentalStat) obj;
        if (physicalMentalStat4 != null && hrvDataType == HrvDataType.SLEEP) {
            ai9Var.h(physicalMentalStat4.getHrvReasonableRangeLow());
            ai9Var.g(physicalMentalStat4.getHrvReasonableRangeHigh());
        }
        xk9 xk9Var = new xk9();
        xk9Var.n(arrayList2.isEmpty());
        xk9Var.m(minHrv);
        xk9Var.k(maxHrv);
        xk9Var.l(avgHrv3);
        xk9Var.j(avgHrv4);
        xk9Var.i(ai9Var.getIntervalLow());
        xk9Var.h(ai9Var.getIntervalHigh());
        xk9Var.g(ai9Var);
        return xk9Var;
    }
}
