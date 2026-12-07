package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class j14 {
    public static final List<String> a = Collections.singletonList("Watch");

    public class a extends yv0<List<ConsumptionCompareData>> {
        public final /* synthetic */ kx9 i;

        public a(kx9 kx9Var) {
            this.i = kx9Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<ConsumptionCompareData> list) {
            f2b.c("ConsumptionHistoryRepository", "fetch consumption history data end, result : " + list.toString());
            this.i.a(list);
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public b(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List arrayList;
            f2b.o("ConsumptionHistoryRepository", "fetch consumption history stat data end： errorCode " + commonBackBean.getErrorCode());
            if (commonBackBean.getObj() != null) {
                f2b.c("ConsumptionHistoryRepository", "fetch consumption history stat data end :" + commonBackBean.getObj());
                arrayList = (List) commonBackBean.getObj();
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                f2b.o("ConsumptionHistoryRepository", "consumption history stat data list is null");
                arrayList = new ArrayList();
                SportDataStat sportDataStat = new SportDataStat();
                sportDataStat.setTotalCalories(0L);
                sportDataStat.setTotalSteps(0);
                sportDataStat.setTotalDistance(0);
                sportDataStat.setCaloriesGoalComplete(0);
                arrayList.add(sportDataStat);
            }
            this.i.postValue(arrayList);
        }
    }

    public static /* synthetic */ List a(CommonBackBean commonBackBean) {
        f2b.o("ConsumptionHistoryRepository", "fetch consumption day stat data end： errorCode " + commonBackBean.getErrorCode());
        List list = (List) commonBackBean.getObj();
        if (list != null) {
            return list;
        }
        f2b.o("ConsumptionHistoryRepository", "consumption day stat data list is null");
        ArrayList arrayList = new ArrayList();
        SportDataStat sportDataStat = new SportDataStat();
        sportDataStat.setTotalCalories(0L);
        sportDataStat.setCurrentDayCaloriesGoal(0);
        arrayList.add(sportDataStat);
        return arrayList;
    }

    public static /* synthetic */ List b(CommonBackBean commonBackBean) {
        if (commonBackBean == null || commonBackBean.getObj() == null) {
            return null;
        }
        f2b.c("ConsumptionHistoryRepository", "fetchSportDetailData result:" + commonBackBean.getObj());
        return (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List d(CommonBackBean commonBackBean) {
        if (commonBackBean == null || commonBackBean.getObj() == null) {
            return null;
        }
        f2b.c("ConsumptionHistoryRepository", "fetchSportDetailData result:" + commonBackBean.getObj());
        return (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List e(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ int f(TimeStampedData timeStampedData, TimeStampedData timeStampedData2) {
        long timestamp = timeStampedData.getTimestamp();
        long timestamp2 = timeStampedData2.getTimestamp();
        if (timestamp > timestamp2) {
            return 1;
        }
        return timestamp < timestamp2 ? -1 : 0;
    }

    public static /* synthetic */ List g(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List h(CommonBackBean commonBackBean) {
        ArrayList arrayList = new ArrayList();
        List<SportDataStat> list = (List) commonBackBean.getObj();
        if (list == null) {
            f2b.o("ConsumptionHistoryRepository", "consumption history data list is null");
            return arrayList;
        }
        if (list.isEmpty()) {
            f2b.o("ConsumptionHistoryRepository", "consumption history data list is empty");
            return arrayList;
        }
        for (SportDataStat sportDataStat : list) {
            ConsumptionCompareData consumptionCompareData = new ConsumptionCompareData();
            consumptionCompareData.setTimestamp(h55.a(sportDataStat.getDate()));
            if (sportDataStat.getTotalSteps() > 9999000) {
                consumptionCompareData.setY(9999000.0f);
            } else {
                consumptionCompareData.setY(sportDataStat.getTotalSteps());
            }
            consumptionCompareData.setColor(xt7.b(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color));
            consumptionCompareData.setCalorie(consumptionCompareData.getY() / 1000.0f);
            consumptionCompareData.setMonthTotalCalorie(sportDataStat.getTotalCalories() / 1000.0f);
            consumptionCompareData.setCalorieGoal(sportDataStat.getCurrentDayCaloriesGoal() / 1000);
            consumptionCompareData.setReachGoalDays(sportDataStat.getCaloriesGoalComplete());
            consumptionCompareData.setMonthTotalValidDays(sportDataStat.getSyncStatus());
            arrayList.add(consumptionCompareData);
        }
        return arrayList;
    }

    public static /* synthetic */ int j(TimeStampedData timeStampedData, TimeStampedData timeStampedData2) {
        long timestamp = timeStampedData.getTimestamp();
        long timestamp2 = timeStampedData2.getTimestamp();
        if (timestamp > timestamp2) {
            return 1;
        }
        return timestamp < timestamp2 ? -1 : 0;
    }

    public static /* synthetic */ List k(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List l(CommonBackBean commonBackBean) {
        if (commonBackBean == null || commonBackBean.getObj() == null) {
            return null;
        }
        f2b.c("ConsumptionHistoryRepository", "fetchSportRecoed result:" + commonBackBean.getObj());
        return (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List o(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List p(Throwable th) {
        return new ArrayList();
    }

    public final List<TimeStampedData> A(List<TimeStampedData> list, int i, long j, long j2) {
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            list.add(new TimeStampedData(j2, 0.0f));
        }
        ArrayList arrayList = new ArrayList();
        long jK = i55.k(j2) + 90000000;
        long jK2 = i55.k(j);
        if (!list.isEmpty()) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.g14
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return j14.f((TimeStampedData) obj, (TimeStampedData) obj2);
                }
            });
            jK2 = Math.min(jK2, i55.k(list.get(0).getTimestamp()));
        }
        for (long j3 = jK2; j3 < jK; j3 += 3600000) {
            arrayList.add(new TimeStampedData(j3, 0.0f));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            int timestamp = (int) ((list.get(i2).getTimestamp() - jK2) / 3600000);
            if (timestamp < 0) {
                return new ArrayList();
            }
            arrayList.set(timestamp, list.get(i2));
        }
        return arrayList;
    }

    public final List<SportDataDetail> B(List<SportRecord> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (SportRecord sportRecord : list) {
                if (sportRecord.getDisplay() != 2) {
                    List<String> list2 = a;
                    if (list2.contains(sportRecord.getDeviceType()) || TextUtils.equals(sportRecord.getDeviceType(), "Phone")) {
                        if (bfk.o.contains(Integer.valueOf(sportRecord.getTrackType())) || ((SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class)).getFitSourceType() != 1 || list2.contains(sportRecord.getDeviceType())) {
                            if (sportRecord.getTrackType() == 9 || sportRecord.getTrackType() == 12) {
                                SportMetaData sportMetaData = (SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class);
                                SportDataDetail sportDataDetail = new SportDataDetail();
                                sportDataDetail.setCalories(sportMetaData.getTrainedCalorie());
                                sportDataDetail.setStartTimestamp(sportRecord.getStartTime());
                                arrayList.add(sportDataDetail);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final /* synthetic */ List C(List list, List list2) throws Throwable {
        f2b.o("ConsumptionHistoryRepository", "merge data:" + list.size() + "/" + list2.size());
        return G(list, B(list2));
    }

    public final /* synthetic */ List D(long j, long j2, List list) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SportDataDetail sportDataDetail = (SportDataDetail) it.next();
            if (sportDataDetail.getCalories() >= 1000) {
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(sportDataDetail.getStartTimestamp());
                timeStampedData.setY(sportDataDetail.getCalories());
                timeStampedData.setColor(xt7.b(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color));
                arrayList.add(timeStampedData);
            }
        }
        return z(arrayList, 24, j, j2);
    }

    public final /* synthetic */ List E(long j, long j2, List list) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SportDataDetail sportDataDetail = (SportDataDetail) it.next();
            if (sportDataDetail.getCalories() >= 1000) {
                TimeStampedData timeStampedData = new TimeStampedData();
                timeStampedData.setTimestamp(sportDataDetail.getStartTimestamp());
                timeStampedData.setY(sportDataDetail.getCalories());
                timeStampedData.setColor(xt7.b(com.heytap.health.daily.R$color.lib_core_charts_daily_consumption_primary_color));
                arrayList.add(timeStampedData);
            }
        }
        return A(arrayList, 24, j, j2);
    }

    public final /* synthetic */ List F(List list, List list2) throws Throwable {
        f2b.o("ConsumptionHistoryRepository", "merge data:" + list.size() + "/" + list2.size());
        return G(list, B(list2));
    }

    public final List<SportDataDetail> G(@NonNull List<SportDataDetail> list, @NonNull List<SportDataDetail> list2) {
        HashMap map = new HashMap();
        for (SportDataDetail sportDataDetail : list) {
            String strW = h55.w(sportDataDetail.getStartTimestamp());
            SportDataDetail sportDataDetail2 = (SportDataDetail) map.get(strW);
            if (sportDataDetail2 == null) {
                map.put(strW, sportDataDetail);
            } else {
                sportDataDetail2.setCalories(sportDataDetail2.getCalories() + sportDataDetail.getCalories());
            }
        }
        for (SportDataDetail sportDataDetail3 : list2) {
            String strW2 = h55.w(sportDataDetail3.getStartTimestamp());
            SportDataDetail sportDataDetail4 = (SportDataDetail) map.get(strW2);
            if (sportDataDetail4 == null) {
                map.put(strW2, sportDataDetail3);
            } else {
                sportDataDetail4.setCalories(sportDataDetail4.getCalories() + sportDataDetail3.getCalories());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((SportDataDetail) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    @SuppressLint({"CheckResult"})
    public ocd<List<TimeStampedData>> r(long j, final long j2, int i, int i2) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        f2b.o("ConsumptionHistoryRepository", "fetchConsumptionDayData startTime:" + j + "/" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + "/endTime:" + j2 + "/" + i55.a(j2, "yyyy-MM-dd HH:mm:ss") + "/count:" + i + "/sortOrder:" + i2);
        final long j3 = j;
        return ocd.W0(w(j, j2, i, i2), y(j, j2, i, i2), new mk1() { // from class: com.oplus.aiunit.vision.u04
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.C((List) obj, (List) obj2);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.v04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.D(j3, j2, (List) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.w04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.p((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void s(final MutableLiveData<List<TimeStampedData>> mutableLiveData, long j, final long j2, int i, int i2) {
        long j3 = j < SlicePageUtil.CHART_DETAILS_START_TIME ? 1546272000000L : j;
        f2b.o("ConsumptionHistoryRepository", "fetchConsumptionDayData startTime:" + j3 + "/" + i55.a(j3, "yyyy-MM-dd HH:mm:ss") + "/endTime:" + j2 + "/" + i55.a(j3, "yyyy-MM-dd HH:mm:ss") + "/count:" + i + "/sortOrder:" + i2);
        final long j4 = j3;
        ocd ocdVarD0 = ocd.W0(x(j3, j2, i, i2), y(j3, j2, i, i2), new mk1() { // from class: com.oplus.aiunit.vision.r04
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.F((List) obj, (List) obj2);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.a14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E(j4, j2, (List) obj);
            }
        }).D0(mqh.d());
        Objects.requireNonNull(mutableLiveData);
        ocdVarD0.b(new b14(mutableLiveData), new a04() { // from class: com.oplus.aiunit.vision.c14
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                mutableLiveData.postValue(new ArrayList());
            }
        });
    }

    public ocd<List<SportDataStat>> t(long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        f2b.o("ConsumptionHistoryRepository", "fetch consumption day stat data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setReadSportMode(i);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.e14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.a((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.f14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.g((Throwable) obj);
            }
        });
    }

    public void u(int i, long j, long j2, kx9 kx9Var) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        f2b.o("ConsumptionHistoryRepository", "fetch consumption history data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setAggregateType(-2);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setGroupUnitType(i);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.d14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.h((CommonBackBean) obj);
            }
        }).subscribe(new a(kx9Var));
    }

    public void v(int i, MutableLiveData<List<SportDataStat>> mutableLiveData, long j, long j2) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        f2b.o("ConsumptionHistoryRepository", "fetch consumption history stat data begin" + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)) + "/type:" + i);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setSortOrder(1);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setAggregateType(-2);
        dataReadOption.setGroupUnitType(i);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new b(mutableLiveData));
    }

    public final ocd<List<SportDataDetail>> w(long j, long j2, int i, int i2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setDataTable(1001);
        dataReadOption.setGroupUnitType(11);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setSortOrder(i2);
        boolean z = h55.i(System.currentTimeMillis()) <= h55.i(j2);
        f2b.c("ConsumptionHistoryRepository", "fetchSportDetailData end is " + h55.i(j2) + " sameDay is " + z);
        if (z) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.y04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.d((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.z04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.e((Throwable) obj);
            }
        });
    }

    public final ocd<List<SportDataDetail>> x(long j, long j2, int i, int i2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setDataTable(1001);
        dataReadOption.setGroupUnitType(3);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setSortOrder(i2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.s04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.b((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.t04
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.k((Throwable) obj);
            }
        });
    }

    public final ocd<List<SportRecord>> y(long j, long j2, int i, int i2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setSortOrder(i2);
        dataReadOption.setDataTable(1003);
        boolean z = h55.i(System.currentTimeMillis()) <= h55.i(j2);
        f2b.c("ConsumptionHistoryRepository", "fetchSportRecoed end is " + h55.i(j2) + " sameDay is " + z);
        if (z) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.h14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.l((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.i14
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j14.o((Throwable) obj);
            }
        });
    }

    public final List<TimeStampedData> z(List<TimeStampedData> list, int i, long j, long j2) {
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            list.add(new TimeStampedData(j2, 0.0f));
        }
        ArrayList arrayList = new ArrayList();
        long jK = i55.k(j2) + 86400000;
        long jK2 = i55.k(j);
        if (!list.isEmpty()) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.x04
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return j14.j((TimeStampedData) obj, (TimeStampedData) obj2);
                }
            });
            jK2 = Math.min(jK2, i55.k(list.get(0).getTimestamp()));
        }
        for (long j3 = jK2; j3 < jK; j3 += 1800000) {
            arrayList.add(new TimeStampedData(j3, 0.0f));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            int timestamp = (int) ((list.get(i2).getTimestamp() - jK2) / 1800000);
            if (timestamp < 0) {
                return new ArrayList();
            }
            TimeStampedData timeStampedData = list.get(i2);
            timeStampedData.setTimestamp(((TimeStampedData) arrayList.get(timestamp)).getTimestamp());
            arrayList.set(timestamp, timeStampedData);
        }
        return arrayList;
    }
}
