package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jxj;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "bloodDataList", "Lcom/heytap/databaseengine/model/Spo2Warning;", "spo2WarningList", "Lcom/oplus/aiunit/vision/dp1;", "b", "(JJLjava/util/List;Ljava/util/List;)Ljava/util/List;", "spo2List", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "d", "(Ljava/util/List;)Ljava/util/List;", "dayBean", "", "f", "(Lcom/oplus/aiunit/vision/dp1;Ljava/util/List;)V", "itemDayData", "e", "(Lcom/oplus/aiunit/vision/dp1;)V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpo2Transform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spo2Transform.kt\ncom/heytap/health/bloodoxygen/model/Spo2Transform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1869#2,2:195\n*S KotlinDebug\n*F\n+ 1 Spo2Transform.kt\ncom/heytap/health/bloodoxygen/model/Spo2Transform\n*L\n106#1:195,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jxj {
    public static final int c(TimeStampedData o1, TimeStampedData o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Intrinsics.compare(o2.getTimestamp(), o1.getTimestamp());
    }

    @NotNull
    public final List<dp1> b(long startTime, long endTime, @NotNull List<? extends BloodOxygenSaturation> bloodDataList, @NotNull List<? extends Spo2Warning> spo2WarningList) {
        List<TimeStampedData> list;
        Intrinsics.checkNotNullParameter(bloodDataList, "bloodDataList");
        Intrinsics.checkNotNullParameter(spo2WarningList, "spo2WarningList");
        f2b.o("Spo2Transform", "buildSpo2DataList:" + bloodDataList.size() + "/" + spo2WarningList.size());
        List<TimeStampedData> listD = d(bloodDataList);
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        long jAbs = Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeAtStartOfDay.toLocalDate().toEpochDay());
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (j < jAbs) {
            dp1 dp1Var = new dp1();
            long j2 = j + 1;
            LocalDate localDate = localDateTimeAtStartOfDay.plusDays(j2).toLocalDate();
            LocalTime localTime = LocalTime.MIN;
            long j3 = jAbs;
            long epochMilli = LocalDateTime.of(localDate, localTime).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long epochMilli2 = LocalDateTime.of(localDateTimeAtStartOfDay.plusDays(j + 2).toLocalDate(), localTime).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            dp1Var.insertUndueDataList(epochMilli, epochMilli2);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            while (true) {
                if (i >= listD.size()) {
                    list = listD;
                    break;
                }
                TimeStampedData timeStampedData = listD.get(i);
                long timestamp = timeStampedData.getTimestamp();
                if (epochMilli > timestamp || timestamp >= epochMilli2) {
                    list = listD;
                    if (timeStampedData.getTimestamp() >= epochMilli2) {
                        break;
                    }
                } else {
                    arrayList2.add(timeStampedData);
                    list = listD;
                    if (timeStampedData.getHeartRateType() == 3) {
                        arrayList3.add(timeStampedData);
                    }
                }
                i++;
                listD = list;
            }
            if (arrayList2.isEmpty()) {
                e(dp1Var);
            } else {
                f(dp1Var, arrayList2);
            }
            Collections.sort(arrayList3, new Comparator() { // from class: com.oplus.aiunit.vision.ixj
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return jxj.c((TimeStampedData) obj, (TimeStampedData) obj2);
                }
            });
            if (arrayList3.size() > 50) {
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                for (int i4 = 50; i3 < i4; i4 = 50) {
                    Object obj = arrayList3.get(i3);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    arrayList4.add((TimeStampedData) obj);
                    i3++;
                }
                dp1Var.o(arrayList4);
            } else {
                dp1Var.o(arrayList3);
            }
            ArrayList arrayList5 = new ArrayList();
            if (!spo2WarningList.isEmpty()) {
                while (i2 < spo2WarningList.size()) {
                    Spo2Warning spo2Warning = spo2WarningList.get(i2);
                    if (spo2Warning.getStartTimestamp() < epochMilli || spo2Warning.getWorkoutStartTime() >= epochMilli2) {
                        if (spo2Warning.getWorkoutStartTime() > epochMilli2) {
                            break;
                        }
                    } else {
                        arrayList5.add(spo2Warning);
                    }
                    i2++;
                }
            }
            dp1Var.p(arrayList5);
            BloodOxygenSaturation bloodOxygenSaturation = null;
            long dataCreatedTimestamp = 0;
            for (BloodOxygenSaturation bloodOxygenSaturation2 : bloodDataList) {
                long dataCreatedTimestamp2 = bloodOxygenSaturation2.getDataCreatedTimestamp();
                if (epochMilli <= dataCreatedTimestamp2 && dataCreatedTimestamp2 < epochMilli2 && bloodOxygenSaturation2.getDataCreatedTimestamp() > dataCreatedTimestamp) {
                    dataCreatedTimestamp = bloodOxygenSaturation2.getDataCreatedTimestamp();
                    bloodOxygenSaturation = bloodOxygenSaturation2;
                }
                bloodOxygenSaturation2.getDataCreatedTimestamp();
            }
            dp1Var.l(bloodOxygenSaturation);
            arrayList.add(dp1Var);
            jAbs = j3;
            j = j2;
            listD = list;
        }
        return arrayList;
    }

    public final List<TimeStampedData> d(List<? extends BloodOxygenSaturation> spo2List) {
        ArrayList arrayList = new ArrayList();
        for (BloodOxygenSaturation bloodOxygenSaturation : spo2List) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(bloodOxygenSaturation.getDataCreatedTimestamp());
            timeStampedData.setY(bloodOxygenSaturation.getBloodOxygenSaturationValue());
            timeStampedData.setHeartRateType(bloodOxygenSaturation.getBloodOxygenSaturationType());
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    public final void e(dp1 itemDayData) {
        itemDayData.a().clear();
        itemDayData.a().add(new HeartRateData(itemDayData.d(), 0, 0));
        itemDayData.a().add(new HeartRateData(itemDayData.c(), 0, 0));
    }

    public final void f(dp1 dayBean, List<? extends TimeStampedData> spo2List) {
        long jB = dayBean.b();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (jB < dayBean.getChartEndTime()) {
            long j = 3600000 + jB;
            int y = 0;
            int y2 = 0;
            while (i3 < spo2List.size()) {
                TimeStampedData timeStampedData = spo2List.get(i3);
                long timestamp = timeStampedData.getTimestamp();
                if (jB <= timestamp && timestamp < j) {
                    if (timeStampedData.getY() < y || y == 0) {
                        y = (int) timeStampedData.getY();
                    }
                    if (timeStampedData.getY() > y2) {
                        y2 = (int) timeStampedData.getY();
                    }
                }
                if (timeStampedData.getTimestamp() >= j) {
                    break;
                } else {
                    i3++;
                }
            }
            if (y > 0 && y2 > 0) {
                arrayList.add(new HeartRateData(jB, y, y2));
                if (y2 > i) {
                    i = y2;
                }
                if (y < i2 || i2 == 0) {
                    i2 = y;
                }
            }
            jB = j;
        }
        dayBean.m(i);
        dayBean.n(i2);
        dayBean.k(arrayList);
    }
}
