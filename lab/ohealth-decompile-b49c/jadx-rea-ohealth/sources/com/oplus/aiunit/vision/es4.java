package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.bean.DailyActivityDetailBean;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class es4 {
    public static final List<String> c = Collections.singletonList("Watch");
    public final int a = 1800000;
    public final int b = 3600000;

    public static /* synthetic */ List a(CommonBackBean commonBackBean) {
        f2b.c("DailyActivityDetailRepo", "get fiveMinute  ： errorCode " + commonBackBean.getErrorCode());
        return y(commonBackBean.getObj() == null ? new ArrayList() : (List) commonBackBean.getObj(), hnh.l().p("daily_step_sport_mode", -2) == -3);
    }

    public static /* synthetic */ DailyActivityDayBean b(Throwable th) {
        DailyActivityDayBean dailyActivityDayBean = new DailyActivityDayBean();
        dailyActivityDayBean.setTargetCalorie(300);
        dailyActivityDayBean.setTargetStep(8000);
        dailyActivityDayBean.setTargetActive(12);
        dailyActivityDayBean.setTargetTime(30);
        return dailyActivityDayBean;
    }

    public static /* synthetic */ List f(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List g(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List h(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List i(CommonBackBean commonBackBean) {
        f2b.c("DailyActivityDetailRepo", "get Cur steps ： errorCode " + commonBackBean.getErrorCode());
        return commonBackBean.getObj() == null ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List j(CommonBackBean commonBackBean) {
        f2b.c("DailyActivityDetailRepo", "get Cur steps ： errorCode " + commonBackBean.getErrorCode());
        return commonBackBean.getObj() == null ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List k(CommonBackBean commonBackBean) {
        f2b.c("DailyActivityDetailRepo", "get fiveMinute  ： errorCode " + commonBackBean.getErrorCode());
        return y(commonBackBean.getObj() == null ? new ArrayList() : (List) commonBackBean.getObj(), hnh.l().p("daily_step_sport_mode", -2) == -3);
    }

    public static /* synthetic */ List l(Throwable th) {
        return new ArrayList();
    }

    public static List<SportRecord> y(List<SportRecord> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (SportRecord sportRecord : list) {
            if (sportRecord.getDisplay() != 2) {
                if (z) {
                    if (c.contains(sportRecord.getDeviceType())) {
                        if (!bfk.o.contains(Integer.valueOf(sportRecord.getTrackType())) || ((SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class)).getFitSourceType() != 1 || c.contains(sportRecord.getDeviceType())) {
                            if (sportRecord.getTrackType() != 9 || sportRecord.getTrackType() == 12) {
                                arrayList.add(sportRecord);
                            }
                        }
                    }
                } else if (c.contains(sportRecord.getDeviceType()) || TextUtils.equals(sportRecord.getDeviceType(), "Phone")) {
                    if (!bfk.o.contains(Integer.valueOf(sportRecord.getTrackType()))) {
                    }
                    if (sportRecord.getTrackType() != 9) {
                    }
                    arrayList.add(sportRecord);
                }
            }
        }
        return arrayList;
    }

    public void A(@NonNull String str) {
    }

    public final /* synthetic */ DailyActivityDetailBean B(long j, List list, List list2) throws Throwable {
        return p(list, j, TimeUnit.HOUR, list2, hnh.l().p("daily_step_sport_mode", -2) == -3);
    }

    public final /* synthetic */ DailyActivityDayBean C(CommonBackBean commonBackBean) throws Throwable {
        SportDataStat sportDataStat;
        List list = (List) commonBackBean.getObj();
        DailyActivityDayBean dailyActivityDayBean = new DailyActivityDayBean();
        dailyActivityDayBean.setTargetCalorie(300);
        dailyActivityDayBean.setTargetStep(8000);
        dailyActivityDayBean.setTargetActive(12);
        dailyActivityDayBean.setTargetTime(30);
        dailyActivityDayBean.setTargetStep(0);
        if (list != null && (sportDataStat = (SportDataStat) list.get(0)) != null) {
            dailyActivityDayBean.setCurrentCalorie((int) (sportDataStat.getTotalCalories() / 1000));
            dailyActivityDayBean.setCurrentStep(sportDataStat.getTotalSteps());
            dailyActivityDayBean.setCurrentActive(sportDataStat.getTotalMoveAboutTimes());
            dailyActivityDayBean.setCurrentTime(sportDataStat.getTotalWorkoutMinutes());
            dailyActivityDayBean.setTargetCalorie(sportDataStat.getCurrentDayCaloriesGoal() / 1000);
            dailyActivityDayBean.setTargetStep(sportDataStat.getCurrentDayStepsGoal());
            dailyActivityDayBean.setTargetActive(sportDataStat.getCurrentDayMoveAboutTimesGoal());
            dailyActivityDayBean.setTargetTime(sportDataStat.getCurrentDayWorkoutGoal());
            dailyActivityDayBean.setDistance(sportDataStat.getTotalDistance() / 1000.0f);
            dailyActivityDayBean.setFloor(sportDataStat.getTotalAltitudeOffset() / 30);
            dailyActivityDayBean.setLightExercise(sportDataStat.getTotalFragmentedWorkoutCount());
            if (sportDataStat.getTotalFragmentedWorkoutCount() != null && sportDataStat.getTotalFragmentedWorkoutCount().longValue() > 0) {
                o(bm.a().getSsoid());
            }
        }
        return dailyActivityDayBean;
    }

    public final /* synthetic */ DailyActivityDetailBean D(long j, List list, List list2) throws Throwable {
        return p(list, j, TimeUnit.HALF_AN_HOUR, list2, hnh.l().p("daily_step_sport_mode", -2) == -3);
    }

    public final /* synthetic */ Boolean E(String str, CommonBackBean commonBackBean) throws Throwable {
        List list = commonBackBean.getObj() instanceof List ? (List) commonBackBean.getObj() : null;
        boolean z = (list == null || list.isEmpty()) ? false : true;
        if (z) {
            o(str);
        }
        return Boolean.valueOf(z);
    }

    public final boolean F(String str) {
        return hnh.m("daily_comon_name").h("has_historical_light_exercise_" + str, false);
    }

    public final void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hnh.m("daily_comon_name").D("has_historical_light_exercise_" + str, true);
    }

    public final DailyActivityDetailBean p(List<SportDataDetail> list, long j, TimeUnit timeUnit, List<SportRecord> list2, boolean z) {
        DailyActivityDetailBean dailyActivityDetailBean = new DailyActivityDetailBean();
        dailyActivityDetailBean.setCalories(x(r(list, list2, j, z), j, timeUnit));
        dailyActivityDetailBean.setSteps(x(s(list, j), j, timeUnit));
        dailyActivityDetailBean.setActives(x(q(list, j), j, timeUnit));
        dailyActivityDetailBean.setTimes(x(t(list, list2, j), j, timeUnit));
        return dailyActivityDetailBean;
    }

    public final List<TimeStampedData> q(List<SportDataDetail> list, long j) {
        ArrayList arrayList = new ArrayList();
        HealthGradientColor healthGradientColorB = new jg3(jf8.a()).b();
        for (SportDataDetail sportDataDetail : list) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(((sportDataDetail.getStartTimestamp() - j) / 3600000) * 3600000);
            if (sportDataDetail.getMoveAbout() != 0) {
                timeStampedData.setY(1.0f);
                timeStampedData.setGradientColor(healthGradientColorB);
                arrayList.add(timeStampedData);
            }
        }
        return arrayList;
    }

    public final List<TimeStampedData> r(List<SportDataDetail> list, List<SportRecord> list2, long j, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HealthGradientColor healthGradientColorD = new jg3(jf8.a()).d();
        for (SportDataDetail sportDataDetail : list) {
            TimeStampedData timeStampedData = new TimeStampedData();
            long startTimestamp = ((sportDataDetail.getStartTimestamp() - j) / 1800000) * 1800000;
            timeStampedData.setTimestamp(startTimestamp);
            timeStampedData.setY(sportDataDetail.getCalories());
            timeStampedData.setGradientColor(healthGradientColorD);
            linkedHashMap.put(Long.valueOf(startTimestamp), timeStampedData);
        }
        for (SportRecord sportRecord : list2) {
            long startTime = ((sportRecord.getStartTime() - j) / 1800000) * 1800000;
            Long lValueOf = Long.valueOf(startTime);
            SportMetaData sportMetaData = (SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class);
            if (linkedHashMap.containsKey(lValueOf)) {
                TimeStampedData timeStampedData2 = (TimeStampedData) linkedHashMap.get(lValueOf);
                Objects.requireNonNull(timeStampedData2);
                TimeStampedData timeStampedData3 = (TimeStampedData) linkedHashMap.get(lValueOf);
                Objects.requireNonNull(timeStampedData3);
                timeStampedData2.setY(timeStampedData3.getY() + sportMetaData.getTrainedCalorie());
            } else {
                TimeStampedData timeStampedData4 = new TimeStampedData();
                timeStampedData4.setTimestamp(startTime);
                timeStampedData4.setY(sportMetaData.getTrainedCalorie());
                timeStampedData4.setGradientColor(healthGradientColorD);
                linkedHashMap.put(lValueOf, timeStampedData4);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public final List<TimeStampedData> s(List<SportDataDetail> list, long j) {
        ArrayList arrayList = new ArrayList();
        HealthGradientColor healthGradientColorH = new jg3(jf8.a()).h();
        for (SportDataDetail sportDataDetail : list) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(((sportDataDetail.getStartTimestamp() - j) / 1800000) * 1800000);
            timeStampedData.setY(sportDataDetail.getSteps());
            timeStampedData.setGradientColor(healthGradientColorH);
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    public final List<TimeStampedData> t(List<SportDataDetail> list, List<SportRecord> list2, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HealthGradientColor healthGradientColorF = new jg3(jf8.a()).f();
        for (SportDataDetail sportDataDetail : list) {
            TimeStampedData timeStampedData = new TimeStampedData();
            long startTimestamp = ((sportDataDetail.getStartTimestamp() - j) / 1800000) * 1800000;
            timeStampedData.setTimestamp(startTimestamp);
            timeStampedData.setY(sportDataDetail.getWorkout());
            timeStampedData.setGradientColor(healthGradientColorF);
            linkedHashMap.put(Long.valueOf(startTimestamp), timeStampedData);
        }
        Iterator<SportRecord> it = list2.iterator();
        while (it.hasNext()) {
            long startTime = ((it.next().getStartTime() - j) / 1800000) * 1800000;
            Long lValueOf = Long.valueOf(startTime);
            float trainedDuration = ((SportMetaData) nk8.a(r9.getMetaData(), SportMetaData.class)).getTrainedDuration() / 60000.0f;
            if (linkedHashMap.containsKey(lValueOf)) {
                TimeStampedData timeStampedData2 = (TimeStampedData) linkedHashMap.get(lValueOf);
                Objects.requireNonNull(timeStampedData2);
                TimeStampedData timeStampedData3 = (TimeStampedData) linkedHashMap.get(lValueOf);
                Objects.requireNonNull(timeStampedData3);
                timeStampedData2.setY(timeStampedData3.getY() + trainedDuration);
            } else {
                TimeStampedData timeStampedData4 = new TimeStampedData();
                timeStampedData4.setTimestamp(startTime);
                timeStampedData4.setY(trainedDuration);
                timeStampedData4.setGradientColor(healthGradientColorF);
                linkedHashMap.put(lValueOf, timeStampedData4);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((TimeStampedData) entry.getValue()).getY() > 30.0f) {
                ((TimeStampedData) entry.getValue()).setY(30.0f);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public ocd<DailyActivityDetailBean> u(LocalDate localDate, int i) {
        f2b.o("DailyActivityDetailRepo", "fetch calories  data begin");
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        final long epochMilli = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = localDateTimeAtStartOfDay.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(epochMilli2);
        dataReadOption.setReadSportMode(i);
        dataReadOption.setDataTable(1001);
        if (h55.i(System.currentTimeMillis()) <= h55.i(epochMilli2)) {
            dataReadOption.setIsParse(2);
        }
        dataReadOption.setGroupUnitType(3);
        ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.yr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.i((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.zr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.h((Throwable) obj);
            }
        });
        DataReadOption dataReadOption2 = new DataReadOption();
        dataReadOption2.setSsoid(bm.a().getSsoid());
        dataReadOption2.setStartTime(epochMilli);
        dataReadOption2.setEndTime(epochMilli2);
        dataReadOption2.setReadSportMode(-2);
        dataReadOption2.setDataTable(1003);
        dataReadOption2.setGroupUnitType(3);
        return ocd.W0(ocdVarN0, SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption2).e0(new g98() { // from class: com.oplus.aiunit.vision.as4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.k((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.bs4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.f((Throwable) obj);
            }
        }), new mk1() { // from class: com.oplus.aiunit.vision.cs4
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.B(epochMilli, (List) obj, (List) obj2);
            }
        });
    }

    public ocd<DailyActivityDayBean> v(LocalDate localDate, int i) {
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        long epochMilli = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = localDateTimeAtStartOfDay.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(epochMilli2);
        dataReadOption.setReadSportMode(i);
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        if (h55.i(System.currentTimeMillis()) <= h55.i(epochMilli2)) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.wr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.C((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.xr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.b((Throwable) obj);
            }
        });
    }

    public ocd<DailyActivityDetailBean> w(LocalDate localDate, int i) {
        f2b.o("DailyActivityDetailRepo", "fetch calories  data begin");
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        final long epochMilli = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = localDateTimeAtStartOfDay.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(epochMilli2);
        dataReadOption.setReadSportMode(i);
        dataReadOption.setDataTable(1001);
        dataReadOption.setGroupUnitType(11);
        if (h55.i(System.currentTimeMillis()) <= h55.i(epochMilli2)) {
            dataReadOption.setIsParse(2);
        }
        ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.ds4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.j((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.rr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.g((Throwable) obj);
            }
        });
        DataReadOption dataReadOption2 = new DataReadOption();
        dataReadOption2.setSsoid(bm.a().getSsoid());
        dataReadOption2.setStartTime(epochMilli);
        dataReadOption2.setEndTime(epochMilli2);
        dataReadOption2.setReadSportMode(-2);
        dataReadOption2.setDataTable(1003);
        dataReadOption2.setGroupUnitType(11);
        return ocd.W0(ocdVarN0, SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption2).e0(new g98() { // from class: com.oplus.aiunit.vision.sr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.a((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.tr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return es4.l((Throwable) obj);
            }
        }), new mk1() { // from class: com.oplus.aiunit.vision.ur4
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return this.i.D(epochMilli, (List) obj, (List) obj2);
            }
        });
    }

    public final List<TimeStampedData> x(List<TimeStampedData> list, long j, TimeUnit timeUnit) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        long unit = (long) timeUnit.getUnit();
        long j2 = j + ((timeUnit.equals(TimeUnit.HALF_AN_HOUR) ? 49 : timeUnit.equals(TimeUnit.HOUR) ? 25 : 0) * unit);
        for (long j3 = j; j3 < j2; j3 += unit) {
            arrayList.add(new TimeStampedData((long) (((j3 - j) / timeUnit.getUnit()) * timeUnit.getUnit()), 0.0f));
        }
        for (int i = 0; i < list.size(); i++) {
            int timestamp = (int) (list.get(i).getTimestamp() / unit);
            if (timestamp < 0) {
                return new ArrayList();
            }
            list.get(i).setTimestamp((list.get(i).getTimestamp() / unit) * unit);
            arrayList.set(timestamp, list.get(i));
        }
        return arrayList;
    }

    public ocd<Boolean> z(final String str) {
        if (TextUtils.isEmpty(str)) {
            str = bm.a().getSsoid();
        }
        if (TextUtils.isEmpty(str)) {
            return ocd.d0(Boolean.FALSE);
        }
        if (F(str)) {
            return ocd.d0(Boolean.TRUE);
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setDataTable(1002);
        dataReadOption.setAggregateType(114);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.qr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E(str, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.vr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        });
    }
}
