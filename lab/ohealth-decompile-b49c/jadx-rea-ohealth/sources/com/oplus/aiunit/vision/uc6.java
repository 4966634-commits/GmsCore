package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import com.heytap.health.sleep.disturb.bean.DisturbCombinedData;
import com.heytap.health.sleep.disturb.bean.DisturbDayBean;
import com.heytap.health.sleep.disturb.bean.DisturbDayData;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.bean.TopType;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.ToLongFunction;

/* loaded from: classes11.dex */
public class uc6 {
    public static /* synthetic */ int b(TopType topType, TopType topType2) {
        return Long.compare(topType.getDuration(), topType2.getDuration()) * (-1);
    }

    public static /* synthetic */ int c(DisturbSleepStat disturbSleepStat, DisturbSleepStat disturbSleepStat2) {
        return Long.compare(disturbSleepStat.getTotalDuration(), disturbSleepStat2.getTotalDuration()) * (-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DisturbDayBean d(List<DisturbSleepStat> list, long j, long j2, long j3) {
        List<TopType> listL = l(list, true);
        ArrayList<TopType> arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (TopType topType : listL) {
            arrayList.add(topType);
            arrayList2.add(Integer.valueOf(topType.getType()));
            if (arrayList.size() == 3) {
                break;
            }
        }
        Map<String, Integer> mapA = jl0.a();
        ArrayList<DisturbSleepStat> arrayList3 = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        sb.append("build details data startTime:");
        wv8 wv8Var = wv8.a;
        sb.append(wv8Var.x(j, "yyy-MMM-dd HH:mm"));
        sb.append("/endTime:");
        sb.append(wv8Var.x(j2, "yyy-MMM-dd HH:mm"));
        sb.append("/dayStartTime:");
        sb.append(wv8Var.x(j3, "yyy-MMM-dd HH:mm"));
        jd6.a("DisturbDataHelper", sb.toString());
        for (DisturbSleepStat disturbSleepStat : list) {
            f2b.c("DisturbDataHelper", "half an hour item:" + disturbSleepStat.toString());
            Integer num = mapA.get(disturbSleepStat.getPackageName());
            if (num == null) {
                num = 0;
                hashSet.add(disturbSleepStat.getPackageName());
            }
            if (arrayList2.contains(num)) {
                arrayList3.add(disturbSleepStat);
            }
        }
        int i = 0;
        u(hashSet);
        long j4 = 1800000;
        long j5 = j - (j % 1800000);
        int i2 = (int) ((((1800000 - (j2 % 1800000)) + j2) - j5) / 1800000);
        ArrayList arrayList4 = new ArrayList();
        int i3 = 0;
        while (i3 < i2) {
            long j6 = j4;
            long j7 = (i3 * j6) + j5;
            long j8 = j7 + j6;
            ArrayList arrayList5 = new ArrayList();
            for (DisturbSleepStat disturbSleepStat2 : arrayList3) {
                int i4 = i2;
                ArrayList arrayList6 = arrayList;
                long date = disturbSleepStat2.getDate() * 1000;
                if (date >= j7 && date < j8) {
                    arrayList5.add(disturbSleepStat2);
                }
                i2 = i4;
                arrayList = arrayList6;
            }
            int i5 = i2;
            ArrayList arrayList7 = arrayList;
            boolean z = i;
            List<TopType> listL2 = l(arrayList5, z);
            Collections.sort(listL2, new Comparator() { // from class: com.oplus.aiunit.vision.tc6
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    List list2 = arrayList2;
                    return Integer.compare(list2.indexOf(Integer.valueOf(((TopType) obj).getType())), list2.indexOf(Integer.valueOf(((TopType) obj2).getType())));
                }
            });
            ArrayList arrayList8 = new ArrayList(Arrays.asList(Integer.valueOf(z ? 1 : 0), Integer.valueOf(z ? 1 : 0), Integer.valueOf(i)));
            int i6 = 0;
            while (i6 < listL2.size()) {
                TopType topType2 = listL2.get(i6);
                arrayList8.set(arrayList2.indexOf(Integer.valueOf(topType2.getType())), Integer.valueOf((int) topType2.getDuration()));
                i6++;
                listL2 = listL2;
            }
            DisturbBarData disturbBarData = new DisturbBarData();
            disturbBarData.setTimestamp(j7);
            disturbBarData.setDurations(arrayList8);
            arrayList4.add(disturbBarData);
            i3++;
            i2 = i5;
            j4 = j6;
            arrayList = arrayList7;
            i = 0;
        }
        List<RankItem> listG = g(list, i);
        ArrayList arrayList9 = new ArrayList();
        for (TopType topType3 : arrayList) {
            RankItem rankItem = new RankItem();
            rankItem.setName(jl0.d(topType3.getType()));
            rankItem.setDuration((int) topType3.getDuration());
            arrayList9.add(rankItem);
        }
        DisturbDayBean disturbDayBean = new DisturbDayBean();
        disturbDayBean.inertUndueData(j5, j2);
        disturbDayBean.setCurrentDayStartTime(j3);
        disturbDayBean.setCurPageTimestamp(disturbDayBean.getCurrentDayStartTime());
        disturbDayBean.setDataList(arrayList4);
        disturbDayBean.setTypeRankList(arrayList9);
        disturbDayBean.setAppRankList(listG);
        return disturbDayBean;
    }

    public static List<DisturbDayBean> e(Object[] objArr, List<SleepMainData> list, DisturbDayBean[] disturbDayBeanArr) {
        long sleepOutTime;
        long jMax;
        for (Object obj : objArr) {
            List arrayList = (List) ((CommonBackBean) obj).getObj();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            List list2 = arrayList;
            int i = 0;
            while (true) {
                if (i >= disturbDayBeanArr.length) {
                    i = 0;
                    break;
                }
                if (disturbDayBeanArr[i] == null) {
                    break;
                }
                i++;
            }
            SleepMainData sleepMainData = list.get(i);
            long jF = wv8.a.f(sleepMainData.getDate());
            if (sleepMainData.getTotalSleepTime() > 0) {
                jMax = Math.max(h55.q(jF), sleepMainData.getSleepInTime() - 10800000);
                sleepOutTime = sleepMainData.getSleepOutTime();
            } else {
                long jQ = h55.q(jF);
                sleepOutTime = jQ + 43200000;
                jMax = GlobalBean.ACCOUNT_INTERVAL_TIME + jQ;
            }
            DisturbDayBean disturbDayBeanD = d(list2, jMax, sleepOutTime, jF);
            disturbDayBeanD.setSleepMainData(sleepMainData);
            disturbDayBeanArr[i] = disturbDayBeanD;
        }
        ArrayList arrayList2 = new ArrayList(Arrays.asList(disturbDayBeanArr));
        Collections.sort(arrayList2, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.sc6
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj2) {
                return ((DisturbDayBean) obj2).getCurrentDayStartTime();
            }
        }));
        return arrayList2;
    }

    public static DisturbCombinedData f(List<SleepMainData> list, List<DisturbSleepStat> list2) {
        float f;
        List<DisturbDayData> listK = k(list, list2);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < listK.size(); i2++) {
            DisturbDayData disturbDayData = listK.get(i2);
            int iT = t(disturbDayData.getStatList());
            arrayList.add(new BarEntry(i2, iT, disturbDayData));
            if (iT > i) {
                i = iT;
            }
        }
        float fO = o(i);
        BarDataSet barDataSet = new BarDataSet(arrayList, "Tendency");
        ArrayList arrayList2 = new ArrayList();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long sleepInTime = list.get(i3).getSleepInTime();
            if (sleepInTime > 0) {
                long jQ = sleepInTime - h55.q(sleepInTime);
                if (jQ > j3) {
                    j3 = jQ;
                }
                if (jQ < j2 || j2 == 0) {
                    j2 = jQ;
                }
            }
        }
        long j4 = j2 - (j2 % 3600000);
        long j5 = (j3 - (j3 % 3600000)) + 3600000;
        long j6 = j5 - j4;
        int i4 = 0;
        while (i4 < list.size()) {
            SleepMainData sleepMainData = list.get(i4);
            if (sleepMainData.getSleepInTime() > j) {
                float fQ = (((r16 - h55.q(r16)) - j4) / j6) * fO;
                f = fO;
                arrayList2.add(new Entry(i4, fQ, sleepMainData));
            } else {
                f = fO;
            }
            i4++;
            fO = f;
            j = 0;
        }
        LineDataSet lineDataSet = new LineDataSet(arrayList2, "fall sleep time");
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            SleepMainData sleepMainData2 = list.get(i5);
            if (sleepMainData2.getTotalSleepTime() > 0) {
                arrayList3.add(new Entry(i5, sleepMainData2.getTotalSleepTime() * 60, sleepMainData2));
            }
        }
        LineDataSet lineDataSet2 = new LineDataSet(arrayList3, "sleep duration");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(lineDataSet);
        arrayList4.add(lineDataSet2);
        DisturbCombinedData disturbCombinedData = new DisturbCombinedData(barDataSet, arrayList4);
        disturbCombinedData.setEmpty(i <= 0);
        disturbCombinedData.setFallSleepMin(j4);
        disturbCombinedData.setFallSleepMax(j5);
        r(disturbCombinedData, list, listK);
        return disturbCombinedData;
    }

    public static List<RankItem> g(List<DisturbSleepStat> list, int i) {
        HashMap map = new HashMap();
        int totalDuration = 0;
        for (DisturbSleepStat disturbSleepStat : list) {
            totalDuration = (int) (totalDuration + disturbSleepStat.getTotalDuration());
            if (map.containsKey(disturbSleepStat.getPackageName())) {
                DisturbSleepStat disturbSleepStat2 = (DisturbSleepStat) map.get(disturbSleepStat.getPackageName());
                disturbSleepStat2.setTotalDuration(disturbSleepStat2.getTotalDuration() + disturbSleepStat.getTotalDuration());
                map.put(disturbSleepStat.getPackageName(), disturbSleepStat2);
            } else {
                DisturbSleepStat disturbSleepStat3 = new DisturbSleepStat();
                disturbSleepStat3.setDate(disturbSleepStat.getDate());
                disturbSleepStat3.setTimezone(disturbSleepStat.getTimezone());
                disturbSleepStat3.setPackageName(disturbSleepStat.getPackageName());
                disturbSleepStat3.setAppName(disturbSleepStat.getAppName());
                disturbSleepStat3.setSsoid(disturbSleepStat.getSsoid());
                disturbSleepStat3.setTotalDuration(disturbSleepStat.getTotalDuration());
                map.put(disturbSleepStat3.getPackageName(), disturbSleepStat3);
            }
        }
        ArrayList arrayList = new ArrayList(map.values());
        Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.qc6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return uc6.c((DisturbSleepStat) obj, (DisturbSleepStat) obj2);
            }
        });
        List<RankItem> listQ = q(totalDuration, arrayList);
        if (i <= 0 || i >= listQ.size()) {
            return listQ;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList2.add(listQ.get(i2));
        }
        return arrayList2;
    }

    public static List<RankItem> h(List<DisturbSleepStat> list, int i, int i2) {
        return i2 == 0 ? g(list, i) : i(list, i);
    }

    public static List<RankItem> i(List<DisturbSleepStat> list, int i) {
        List<TopType> listL = l(list, true);
        Iterator<DisturbSleepStat> it = list.iterator();
        int totalDuration = 0;
        while (it.hasNext()) {
            totalDuration = (int) (totalDuration + it.next().getTotalDuration());
        }
        ArrayList arrayList = new ArrayList();
        for (TopType topType : listL) {
            RankItem rankItem = new RankItem();
            rankItem.setDuration((int) topType.getDuration());
            rankItem.setIcon(jl0.c(topType.getType()));
            rankItem.setName(jl0.d(topType.getType()));
            if (totalDuration == 0) {
                break;
            }
            rankItem.setPercent((int) (new BigDecimal(topType.getDuration()).divide(new BigDecimal(totalDuration), 2, RoundingMode.HALF_UP).floatValue() * 100.0f));
            arrayList.add(rankItem);
            if (i > 0 && arrayList.size() == i) {
                break;
            }
        }
        return arrayList;
    }

    public static DisturbWeekBean j(List<DisturbSleepStat> list, long j, long j2) {
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        LocalDateTime localDateTimeAtStartOfDay2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        LocalDateTime localDateTimeAtStartOfDay3 = localDateTimeAtStartOfDay.minusDays(6L).toLocalDate().atStartOfDay();
        if (localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() > localDateTimeAtStartOfDay3.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) {
            localDateTimeAtStartOfDay2 = localDateTimeAtStartOfDay3;
        }
        int iM = ((int) wv8.a.m(localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())) + 1;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iM; i++) {
            long epochMilli = localDateTimeAtStartOfDay2.plusDays(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            DisturbBarData disturbBarData = new DisturbBarData();
            disturbBarData.setTimestamp(epochMilli);
            disturbBarData.setDurations(new ArrayList());
            arrayList.add(disturbBarData);
        }
        for (DisturbSleepStat disturbSleepStat : list) {
            List<Integer> durations = ((DisturbBarData) arrayList.get((int) Math.ceil((LocalDateTime.ofInstant(Instant.ofEpochMilli(h55.a(disturbSleepStat.getDate())), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000))).getDurations();
            if (durations.isEmpty()) {
                durations.add(Integer.valueOf((int) disturbSleepStat.getTotalDuration()));
            } else {
                durations.set(0, Integer.valueOf(durations.get(0).intValue() + ((int) disturbSleepStat.getTotalDuration())));
            }
        }
        return new DisturbWeekBean(localDateTimeAtStartOfDay2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), false, arrayList);
    }

    public static List<DisturbDayData> k(List<SleepMainData> list, List<DisturbSleepStat> list2) {
        ArrayList arrayList = new ArrayList();
        for (SleepMainData sleepMainData : list) {
            DisturbDayData disturbDayData = new DisturbDayData();
            disturbDayData.setDayStartTime(wv8.a.f(sleepMainData.getDate()));
            ArrayList arrayList2 = new ArrayList();
            for (DisturbSleepStat disturbSleepStat : list2) {
                if (disturbSleepStat.getDate() == sleepMainData.getDate()) {
                    arrayList2.add(disturbSleepStat);
                }
            }
            disturbDayData.setStatList(arrayList2);
            disturbDayData.setMainSleepDuration(sleepMainData.getTotalSleepTime() * 60 * 1000);
            arrayList.add(disturbDayData);
        }
        return arrayList;
    }

    public static List<TopType> l(List<DisturbSleepStat> list, boolean z) {
        Map<String, Integer> mapA = jl0.a();
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        for (DisturbSleepStat disturbSleepStat : list) {
            Integer num = mapA.get(disturbSleepStat.getPackageName());
            if (num == null) {
                num = 0;
                hashSet.add(disturbSleepStat.getPackageName());
            }
            if (map.containsKey(num)) {
                map.put(num, Long.valueOf(((Long) map.get(num)).longValue() + disturbSleepStat.getTotalDuration()));
            } else {
                map.put(num, Long.valueOf(disturbSleepStat.getTotalDuration()));
            }
        }
        u(hashSet);
        ArrayList arrayList = new ArrayList();
        for (Integer num2 : map.keySet()) {
            TopType topType = new TopType();
            topType.setType(num2.intValue());
            Long l = (Long) map.get(num2);
            topType.setDuration(l != null ? l.longValue() : 0L);
            arrayList.add(topType);
        }
        if (z) {
            Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.rc6
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return uc6.b((TopType) obj, (TopType) obj2);
                }
            });
        }
        return arrayList;
    }

    public static int m(List<DisturbSleepStat> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        int i = 0;
        int totalDuration = 0;
        int date = 0;
        for (DisturbSleepStat disturbSleepStat : list) {
            if (disturbSleepStat.getTotalDuration() > 0) {
                totalDuration = (int) (totalDuration + disturbSleepStat.getTotalDuration());
                if (date != disturbSleepStat.getDate()) {
                    date = disturbSleepStat.getDate();
                    i++;
                }
            }
        }
        if (i == 0) {
            return 0;
        }
        return new BigDecimal(totalDuration).divide(new BigDecimal(i), 0, RoundingMode.HALF_UP).intValue();
    }

    public static int n(List<DisturbBarData> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        long timestamp = 0;
        int i = 0;
        int i2 = 0;
        for (DisturbBarData disturbBarData : list) {
            Iterator<Integer> it = disturbBarData.getDurations().iterator();
            while (it.hasNext()) {
                int iB = rzn.b(it.next());
                if (iB > 0) {
                    i2 += iB;
                    if (timestamp != disturbBarData.getTimestamp()) {
                        timestamp = disturbBarData.getTimestamp();
                        i++;
                    }
                }
            }
        }
        if (i == 0) {
            return 0;
        }
        return new BigDecimal(i2).divide(new BigDecimal(i), 0, RoundingMode.HALF_UP).intValue();
    }

    public static float o(int i) {
        long j = i * 1000;
        long j2 = 14400000;
        if (j > 14400000) {
            j2 = 21600000;
            if (j > 21600000) {
                j2 = 28800000;
                if (j > 28800000) {
                    j2 = 36000000;
                    if (j > 36000000) {
                        j2 = 43200000;
                        if (j > 43200000) {
                            j2 = 50400000;
                            if (j > 50400000) {
                                j2 = 57600000;
                                if (j > 57600000) {
                                    j2 = 64800000;
                                    if (j > 64800000) {
                                        j2 = GlobalBean.ACCOUNT_INTERVAL_TIME + (j - (j % GlobalBean.ACCOUNT_INTERVAL_TIME));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return j2 / 1000;
    }

    public static List<DisturbDayBean> p(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = GlobalBean.ACCOUNT_INTERVAL_TIME;
        while (true) {
            j += j3;
            if (j >= j2) {
                return arrayList;
            }
            long j4 = 36000000 + j;
            DisturbDayBean disturbDayBean = new DisturbDayBean();
            disturbDayBean.insertEmptyData(j, j4);
            disturbDayBean.inertUndueData(j, j4);
            disturbDayBean.setCurrentDayStartTime(h55.r(j4));
            disturbDayBean.setCurPageTimestamp(disturbDayBean.getCurrentDayStartTime());
            arrayList.add(disturbDayBean);
            j3 = 86400000;
        }
    }

    public static List<RankItem> q(int i, List<DisturbSleepStat> list) {
        ArrayList arrayList = new ArrayList();
        for (DisturbSleepStat disturbSleepStat : list) {
            RankItem rankItem = new RankItem();
            rankItem.setDuration((int) disturbSleepStat.getTotalDuration());
            rankItem.setName(disturbSleepStat.getAppName());
            if (TextUtils.isEmpty(disturbSleepStat.getAppName())) {
                rankItem.setName(b4e.b(disturbSleepStat.getPackageName()));
            }
            rankItem.setIcon(b4e.a(disturbSleepStat.getPackageName()));
            rankItem.setPercent((int) (new BigDecimal(disturbSleepStat.getTotalDuration()).divide(new BigDecimal(i), 2, RoundingMode.HALF_UP).floatValue() * 100.0f));
            arrayList.add(rankItem);
        }
        return arrayList;
    }

    public static void r(DisturbCombinedData disturbCombinedData, List<SleepMainData> list, List<DisturbDayData> list2) {
        String string;
        ArrayList<DisturbDayData> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SleepMainData sleepMainData = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            SleepMainData sleepMainData2 = list.get(i3);
            DisturbDayData disturbDayData = list2.get(i3);
            int iT = t(disturbDayData.getStatList());
            if (sleepMainData2.getTotalSleepTime() > 0 && iT > 0) {
                i++;
                long sleepInTime = sleepMainData2.getSleepInTime() - h55.q(sleepMainData2.getSleepInTime());
                if (sleepMainData == null) {
                    arrayList.add(disturbDayData);
                } else {
                    long sleepInTime2 = sleepMainData.getSleepInTime() - h55.q(sleepMainData.getSleepInTime());
                    if (sleepInTime > sleepInTime2) {
                        arrayList.clear();
                        arrayList.add(disturbDayData);
                    } else if (sleepInTime == sleepInTime2) {
                        arrayList.add(disturbDayData);
                    }
                }
                sleepMainData = sleepMainData2;
            }
            if (iT > i2) {
                i2 = iT;
            }
        }
        String str = "";
        if (i > 1) {
            String string2 = jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_1_title, op9.d(sleepMainData.getSleepInTime(), "HH:mm"));
            if (arrayList.size() > 1) {
                int iT2 = 0;
                String strE = "";
                for (DisturbDayData disturbDayData2 : arrayList) {
                    iT2 += t(disturbDayData2.getStatList());
                    strE = vgp.e(disturbDayData2.getDayStartTime());
                }
                string = jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_1_other_desc, strE, fd6.a(new BigDecimal(iT2).divide(new BigDecimal(arrayList.size()), 0, RoundingMode.HALF_UP).intValue()));
            } else {
                string = arrayList.size() == 1 ? jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_1_desc, vgp.e(((DisturbDayData) arrayList.get(0)).getDayStartTime()), fd6.a(t(((DisturbDayData) arrayList.get(0)).getStatList()))) : "";
            }
            disturbCombinedData.setFallSleepEvaluate1(string2);
            disturbCombinedData.setFallSleepEvaluate2(string);
        } else if (i == 1) {
            String string3 = jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_1_one, vgp.e(((DisturbDayData) arrayList.get(0)).getDayStartTime()), op9.d(sleepMainData.getSleepInTime(), "HH:mm"));
            String string4 = jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_1_one_desc, fd6.a(t(((DisturbDayData) arrayList.get(0)).getStatList())));
            disturbCombinedData.setFallSleepEvaluate1(string3);
            disturbCombinedData.setFallSleepEvaluate2(string4);
        }
        int i4 = 7200;
        if (i2 <= 7200) {
            i4 = 3600;
            if (i2 <= 3600) {
                i4 = i2 > 1800 ? 1800 : 0;
            }
        }
        if (i4 > 0) {
            for (int i5 = 0; i5 < list2.size(); i5++) {
                DisturbDayData disturbDayData3 = list2.get(i5);
                int iT3 = t(disturbDayData3.getStatList());
                if (iT3 >= i4) {
                    arrayList2.add(disturbDayData3);
                }
                if (iT3 > 0 && iT3 < 1800) {
                    arrayList3.add(disturbDayData3);
                }
            }
            StringBuilder sb = new StringBuilder();
            if (arrayList2.size() > 0) {
                String string5 = i4 == 1800 ? jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute, UserGoalInfo.WORKOUT_GOAL_DEFAULT) : jf8.a().getString(com.heytap.health.health_base.R$string.health_base_time_hour, String.valueOf(i4 / 3600));
                str = String.format(jf8.a().getResources().getQuantityString(com.heytap.health.sleep.R$plurals.health_sleep_disturb_fall_sleep_evaluate_2_title, arrayList2.size()), Integer.valueOf(arrayList2.size()), string5);
                Iterator it = arrayList2.iterator();
                long mainSleepDuration = 0;
                long mainSleepDuration2 = 0;
                while (it.hasNext()) {
                    mainSleepDuration2 += ((DisturbDayData) it.next()).getMainSleepDuration();
                }
                sb.append(jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_2_desc_1, string5, fd6.a(new BigDecimal(mainSleepDuration2).divide(new BigDecimal(arrayList2.size()), 0, RoundingMode.HALF_UP).intValue() / 1000)));
                if (arrayList3.size() > 0) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        mainSleepDuration += ((DisturbDayData) it2.next()).getMainSleepDuration();
                    }
                    String strA = fd6.a(new BigDecimal(mainSleepDuration).divide(new BigDecimal(arrayList3.size()), 0, RoundingMode.HALF_UP).intValue() / 1000);
                    sb.append("，");
                    if (i4 == 1800) {
                        sb.append(jf8.a().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_fall_sleep_evaluate_2_desc_3, strA));
                    } else {
                        sb.append(String.format(jf8.a().getResources().getQuantityString(com.heytap.health.sleep.R$plurals.health_sleep_disturb_fall_sleep_evaluate_2_desc_2, arrayList3.size()), Integer.valueOf(arrayList3.size()), strA));
                    }
                }
            }
            disturbCombinedData.setSleepDurationEvaluate1(str);
            disturbCombinedData.setSleepDurationEvaluate2(sb.toString());
        }
    }

    public static int s(List<DisturbSleep> list) {
        int useTime = 0;
        if (list == null) {
            return 0;
        }
        Iterator<DisturbSleep> it = list.iterator();
        while (it.hasNext()) {
            useTime += it.next().getUseTime();
        }
        return useTime;
    }

    public static int t(List<DisturbSleepStat> list) {
        int totalDuration = 0;
        if (list == null) {
            return 0;
        }
        Iterator<DisturbSleepStat> it = list.iterator();
        while (it.hasNext()) {
            totalDuration = (int) (totalDuration + it.next().getTotalDuration());
        }
        return totalDuration;
    }

    public static void u(Set<String> set) {
        if (set.isEmpty()) {
            return;
        }
        new oe6().i(set);
    }
}
