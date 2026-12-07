package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.annotation.ColorInt;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.stress.R$array;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.bean.StressDayBean;
import com.heytap.health.stress.bean.StressTSData;
import com.heytap.health.stress.util.ChartType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class ijl {
    public static int a(List<StressDataStat> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        float averageStress = 0.0f;
        while (list.iterator().hasNext()) {
            averageStress += r1.next().getAverageStress();
        }
        return new BigDecimal(averageStress / list.size()).setScale(0, RoundingMode.HALF_UP).intValue();
    }

    public static float b(List<StressDataStat> list, ChartType chartType) {
        if (chartType == ChartType.DAY && list.size() < 12) {
            return 0.0f;
        }
        float fA = a(list);
        float f = 45.0f;
        if (fA > 45.0f) {
            fA = (fA + 100.0f) - 90.0f;
            f = 55.0f;
        }
        return new BigDecimal((fA / f) * 5.0f).setScale(1, RoundingMode.HALF_UP).floatValue();
    }

    public static List<eil> c(List<StressDataStat> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<StressDataStat> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g(it.next()));
        }
        rnl.c("StressDataHelper", "convertDataStatToCandleData end, size = " + arrayList.size());
        return arrayList;
    }

    public static StressBean d(List<StressDataStat> list, long j, long j2, ChartType chartType) {
        StressBean stressBean = new StressBean();
        stressBean.setDataStatList(list);
        List<eil> listC = c(list);
        boolean z = false;
        if (listC.size() > 0) {
            long timestamp = listC.get(0).getTimestamp();
            if (chartType == ChartType.WEEK) {
                if (timestamp < j) {
                    j = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                }
                rnl.c("StressDataHelper", "week fill data startTime:" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
            } else if (chartType == ChartType.MONTH) {
                if (timestamp < j) {
                    j = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                }
                rnl.c("StressDataHelper", "month fill data startTime:" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
            } else {
                j = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfYear()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                rnl.c("StressDataHelper", "year fill data startTime:" + i55.a(j, "yyyy-MM-dd HH:mm:ss"));
            }
        } else {
            eil eilVar = new eil();
            eilVar.setTimestamp(j2);
            eilVar.setMaximum(0);
            eilVar.setMinimum(0);
            listC.add(eilVar);
            z = true;
        }
        stressBean.setStressCandleDataList(i(j, listC, chartType));
        stressBean.setChartStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        stressBean.setShowEmptyChart(z);
        return stressBean;
    }

    public static List<StressTSData> e(List<StressDataStat> list) throws Resources.NotFoundException {
        int[] intArray = jf8.a().getResources().getIntArray(R$array.health_stress_color_array);
        ArrayList arrayList = new ArrayList();
        for (StressDataStat stressDataStat : list) {
            arrayList.add(h(stressDataStat, intArray[qll.b(stressDataStat.getAverageStress())]));
        }
        rnl.c("StressDataHelper", "convertDataStatToTimeStamped end, size = " + arrayList.size());
        return arrayList;
    }

    public static List<StressDayBean> f(long j, long j2, List<StressDataStat> list) throws Resources.NotFoundException {
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        long jAbs = Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeAtStartOfDay.toLocalDate().toEpochDay()) + 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            long j3 = i2;
            if (j3 >= jAbs) {
                rnl.c("StressDataHelper", "convertDayBeanList end, size = " + arrayList.size());
                return arrayList;
            }
            StressDayBean stressDayBean = new StressDayBean();
            long epochMilli = localDateTimeAtStartOfDay.plusDays(j3).withHour(i).withMinute(i).withSecond(i).withNano(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            i2++;
            long j4 = 1000;
            long epochMilli2 = localDateTimeAtStartOfDay.plusDays(i2).withHour(i).withMinute(i).withSecond(i).withNano(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            stressDayBean.insertUndueDataList(epochMilli, epochMilli2);
            stressDayBean.setStartTime(epochMilli);
            ArrayList arrayList2 = new ArrayList();
            int i3 = i;
            while (i3 < list.size()) {
                StressDataStat stressDataStat = list.get(i3);
                long j5 = j4;
                long date = stressDataStat.getDate() * j5;
                if (date >= epochMilli && date <= epochMilli2) {
                    arrayList2.add(stressDataStat);
                }
                i3++;
                j4 = j5;
            }
            stressDayBean.setHalfHourData(arrayList2);
            List<StressTSData> listE = e(arrayList2);
            if (listE.isEmpty()) {
                stressDayBean.insertEmptyData(epochMilli, epochMilli2);
            } else {
                stressDayBean.setDataList(listE);
            }
            arrayList.add(stressDayBean);
            i = 0;
        }
    }

    public static eil g(StressDataStat stressDataStat) {
        eil eilVar = new eil();
        eilVar.setMaximum(stressDataStat.getMaxStress());
        eilVar.setMinimum(stressDataStat.getMinStress());
        eilVar.b(stressDataStat.getAverageStress());
        eilVar.setTimestamp(h55.a(stressDataStat.getDate()));
        return eilVar;
    }

    public static StressTSData h(StressDataStat stressDataStat, @ColorInt int i) {
        StressTSData stressTSData = new StressTSData();
        stressTSData.setY(stressDataStat.getAverageStress());
        stressTSData.setTimestamp(stressDataStat.getDate() * 1000);
        stressTSData.setColor(i);
        stressTSData.setMinStress(stressDataStat.getMinStress());
        stressTSData.setMaxStress(stressDataStat.getMaxStress());
        return stressTSData;
    }

    public static List<eil> i(long j, List<eil> list, ChartType chartType) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(list.get(list.size() - 1).getTimestamp()), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        LocalDateTime localDateTimeAtStartOfDay2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        int totalMonths = chartType == ChartType.YEAR ? (int) (Period.between(localDateTimeAtStartOfDay2.toLocalDate().withDayOfMonth(1), LocalDateTime.now().with(TemporalAdjusters.lastDayOfYear()).toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1) : ((int) Math.ceil((localDateTimeAtStartOfDay.with(TemporalAdjusters.lastDayOfMonth()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)) + 1;
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i = 0; i < totalMonths; i++) {
            eil eilVar = new eil();
            eilVar.setMinimum(0);
            eilVar.setMaximum(0);
            eilVar.setTimestamp(chartType == ChartType.YEAR ? localDateTimeAtStartOfDay2.plusMonths(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : localDateTimeAtStartOfDay2.plusDays(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            arrayList.add(eilVar);
        }
        for (eil eilVar2 : list) {
            arrayList.set((int) (chartType == ChartType.YEAR ? Period.between(localDateTimeAtStartOfDay2.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(eilVar2.getTimestamp()), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r4.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)), eilVar2);
        }
        rnl.c("StressDataHelper", "insertEmptyData end, size = " + arrayList.size());
        return arrayList;
    }

    public static List<StressDataStat> j(List<StressDataStat> list, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        long jAbs = Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeAtStartOfDay.toLocalDate().toEpochDay()) + 1;
        int i = 0;
        while (true) {
            long j3 = i;
            if (j3 >= jAbs) {
                break;
            }
            StressDataStat stressDataStat = new StressDataStat();
            stressDataStat.setDate(h55.i(localDateTimeAtStartOfDay.plusDays(j3).withHour(0).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
            arrayList.add(stressDataStat);
            i++;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            for (int i3 = 0; i3 < jAbs; i3++) {
                if (list.get(i2).getDate() == ((StressDataStat) arrayList.get(i3)).getDate()) {
                    arrayList.set(i3, list.get(i2));
                }
            }
        }
        return arrayList;
    }
}
