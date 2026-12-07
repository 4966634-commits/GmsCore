package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012JQ\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/hj9;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "sleepDayStatList", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "hrvList", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/gj9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Ljava/util/List;", "curDayMinTimestamp", "sleepStartTime", "sleepEndTime", "curSleepDayStat", "curHrvStat", "curHrvList", "c", "(JJJLcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;Ljava/util/List;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/gj9;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "b", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;Ljava/util/List;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Ljava/util/List;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvDayDataTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvDayDataTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvDayDataTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1869#2,2:227\n1869#2:229\n1869#2,2:230\n1870#2:232\n1869#2,2:233\n*S KotlinDebug\n*F\n+ 1 HrvDayDataTransform.kt\ncom/heytap/health/hrv/hrv/model/HrvDayDataTransform\n*L\n158#1:227,2\n208#1:229\n209#1:230,2\n208#1:232\n218#1:233,2\n*E\n"})
/* loaded from: classes10.dex */
public final class hj9 {
    @NotNull
    public final List<SleepHeartRateDayBean> a(long startTime, long endTime, @NotNull List<SleepDayStat> sleepDayStatList, @NotNull List<PhysicalMentalStat> hrvStatList, @NotNull List<PhysicalMentalStatus> hrvList, @NotNull HrvDataType hrvDataType) {
        SleepDayStat sleepDayStat;
        List<SleepDayStat> sleepDayStatList2 = sleepDayStatList;
        List<PhysicalMentalStat> hrvStatList2 = hrvStatList;
        List<PhysicalMentalStatus> hrvList2 = hrvList;
        HrvDataType hrvDataType2 = hrvDataType;
        Intrinsics.checkNotNullParameter(sleepDayStatList2, "sleepDayStatList");
        Intrinsics.checkNotNullParameter(hrvStatList2, "hrvStatList");
        Intrinsics.checkNotNullParameter(hrvList2, "hrvList");
        Intrinsics.checkNotNullParameter(hrvDataType2, "hrvDataType");
        long jM = wv8.a.m(startTime, endTime);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        ArrayList arrayList = new ArrayList();
        long j = 0;
        while (j < jM) {
            long epochMilli = localDateTimeOfInstant.plusDays(j).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            long j2 = j + 1;
            long epochMilli2 = localDateTimeOfInstant.plusDays(j2).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            wv8 wv8Var = wv8.a;
            ZoneId zoneId = zoneIdSystemDefault;
            int iD = wv8Var.d(epochMilli2);
            LocalDateTime localDateTime = localDateTimeOfInstant;
            ArrayList arrayList2 = arrayList;
            long jB = wv8Var.b(epochMilli2);
            long jA = wv8Var.a(epochMilli2);
            int size = sleepDayStatList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    sleepDayStat = null;
                    break;
                }
                SleepDayStat sleepDayStat2 = sleepDayStatList2.get(i);
                if (sleepDayStat2.getDate() == iD) {
                    sleepDayStat = sleepDayStat2;
                    break;
                }
                i++;
            }
            int size2 = hrvStatList2.size();
            int i2 = 0;
            PhysicalMentalStat physicalMentalStat = null;
            while (i2 < size2) {
                PhysicalMentalStat physicalMentalStat2 = hrvStatList2.get(i2);
                int i3 = i2;
                if (physicalMentalStat2.getDate() == iD) {
                    physicalMentalStat = physicalMentalStat2;
                }
                i2 = i3 + 1;
            }
            ArrayList arrayList3 = new ArrayList();
            int size3 = hrvList2.size();
            int i4 = 0;
            while (i4 < size3) {
                PhysicalMentalStatus physicalMentalStatus = hrvList2.get(i4);
                if (physicalMentalStatus.getValue() > 0) {
                    if (hrvDataType2 == HrvDataType.SLEEP) {
                        long dataCreatedTimestamp = physicalMentalStatus.getDataCreatedTimestamp();
                        if (epochMilli <= dataCreatedTimestamp && dataCreatedTimestamp < epochMilli2) {
                            arrayList3.add(physicalMentalStatus);
                        }
                    } else {
                        long dataCreatedTimestamp2 = physicalMentalStatus.getDataCreatedTimestamp();
                        if (jB <= dataCreatedTimestamp2 && dataCreatedTimestamp2 < jA) {
                            arrayList3.add(physicalMentalStatus);
                        }
                    }
                }
                i4++;
                hrvList2 = hrvList;
            }
            arrayList2.add(c(jB, epochMilli, epochMilli2, sleepDayStat, physicalMentalStat, arrayList3, hrvDataType2));
            hrvList2 = hrvList;
            hrvDataType2 = hrvDataType;
            zoneIdSystemDefault = zoneId;
            arrayList = arrayList2;
            localDateTimeOfInstant = localDateTime;
            j = j2;
            sleepDayStatList2 = sleepDayStatList;
            hrvStatList2 = hrvStatList;
        }
        return arrayList;
    }

    public final List<TimeStampedData> b(SleepDayStat curSleepDayStat, List<PhysicalMentalStatus> curHrvList, HrvDataType hrvDataType) {
        ArrayList arrayList = new ArrayList();
        if (hrvDataType != HrvDataType.SLEEP) {
            Iterator<T> it = curHrvList.iterator();
            while (it.hasNext()) {
                arrayList.add(new TimeStampedData(((PhysicalMentalStatus) it.next()).getDataCreatedTimestamp(), r11.getValue()));
            }
        } else if (curSleepDayStat != null) {
            for (SleepDayFrgData sleepDayFrgData : curSleepDayStat.getSleepDayFrgDataList()) {
                for (PhysicalMentalStatus physicalMentalStatus : curHrvList) {
                    long sleepInTime = sleepDayFrgData.getSleepInTime();
                    long sleepOutTime = sleepDayFrgData.getSleepOutTime();
                    long dataCreatedTimestamp = physicalMentalStatus.getDataCreatedTimestamp();
                    if (sleepInTime <= dataCreatedTimestamp && dataCreatedTimestamp <= sleepOutTime && physicalMentalStatus.getDataCreatedTimestamp() < curSleepDayStat.getSleepOutTime()) {
                        arrayList.add(new TimeStampedData(physicalMentalStatus.getDataCreatedTimestamp(), physicalMentalStatus.getValue()));
                    }
                }
            }
        }
        return arrayList;
    }

    public final SleepHeartRateDayBean c(long curDayMinTimestamp, long sleepStartTime, long sleepEndTime, SleepDayStat curSleepDayStat, PhysicalMentalStat curHrvStat, List<PhysicalMentalStatus> curHrvList, HrvDataType hrvDataType) {
        if (curSleepDayStat == null && hrvDataType == HrvDataType.SLEEP) {
            f2b.o("HrvDayDataTransform", "no sleep:" + curDayMinTimestamp);
            SleepHeartRateDayBean sleepHeartRateDayBean = new SleepHeartRateDayBean();
            sleepHeartRateDayBean.n(curDayMinTimestamp);
            sleepHeartRateDayBean.v(sleepStartTime);
            sleepHeartRateDayBean.u(sleepEndTime);
            sleepHeartRateDayBean.m(sleepStartTime);
            sleepHeartRateDayBean.l(sleepEndTime);
            return sleepHeartRateDayBean;
        }
        int avgSleepHrv = curHrvStat != null ? curHrvStat.getAvgSleepHrv() : 0;
        if (hrvDataType == HrvDataType.SLEEP && avgSleepHrv <= 0) {
            f2b.o("HrvDayDataTransform", "date:" + curDayMinTimestamp + ", avgSleepHrv equal 0");
            SleepHeartRateDayBean sleepHeartRateDayBean2 = new SleepHeartRateDayBean();
            sleepHeartRateDayBean2.n(curDayMinTimestamp);
            sleepHeartRateDayBean2.v(sleepStartTime);
            sleepHeartRateDayBean2.u(sleepEndTime);
            sleepHeartRateDayBean2.m(sleepStartTime);
            sleepHeartRateDayBean2.l(sleepEndTime);
            return sleepHeartRateDayBean2;
        }
        List<TimeStampedData> listB = b(curSleepDayStat, curHrvList, hrvDataType);
        int y = 0;
        int y2 = 0;
        for (TimeStampedData timeStampedData : listB) {
            if (y == 0 || y > timeStampedData.getY()) {
                y = (int) timeStampedData.getY();
            }
            if (y2 < timeStampedData.getY()) {
                y2 = (int) timeStampedData.getY();
            }
        }
        SleepHeartRateDayBean sleepHeartRateDayBean3 = new SleepHeartRateDayBean();
        sleepHeartRateDayBean3.n(curDayMinTimestamp);
        sleepHeartRateDayBean3.v(sleepStartTime);
        sleepHeartRateDayBean3.u(sleepEndTime);
        sleepHeartRateDayBean3.f().addAll(listB);
        sleepHeartRateDayBean3.t(listB.isEmpty());
        sleepHeartRateDayBean3.o(curHrvStat);
        if (hrvDataType == HrvDataType.SLEEP) {
            sleepHeartRateDayBean3.r(y2);
            sleepHeartRateDayBean3.s(y);
            sleepHeartRateDayBean3.k(curHrvStat != null ? curHrvStat.getAvgSleepHrv() : 0);
            sleepHeartRateDayBean3.q(curHrvStat != null ? curHrvStat.getHrvReasonableRangeLow() : 0);
            sleepHeartRateDayBean3.p(curHrvStat != null ? curHrvStat.getHrvReasonableRangeHigh() : 0);
            sleepHeartRateDayBean3.m(curSleepDayStat != null ? curSleepDayStat.getSleepInTime() : sleepStartTime);
            sleepHeartRateDayBean3.l(curSleepDayStat != null ? curSleepDayStat.getSleepOutTime() : sleepEndTime);
            return sleepHeartRateDayBean3;
        }
        sleepHeartRateDayBean3.r(y2);
        sleepHeartRateDayBean3.s(y);
        sleepHeartRateDayBean3.k(curHrvStat != null ? curHrvStat.getAvgHrv() : 0);
        sleepHeartRateDayBean3.q(0);
        sleepHeartRateDayBean3.p(0);
        sleepHeartRateDayBean3.m(curDayMinTimestamp);
        sleepHeartRateDayBean3.l(curDayMinTimestamp + 86400000);
        return sleepHeartRateDayBean3;
    }
}
