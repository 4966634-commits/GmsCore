package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.daily.bean.DailyActivityCalendarDayBean;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class jm2 {

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ LocalDate i;
        public final /* synthetic */ int j;
        public final /* synthetic */ MutableLiveData k;

        public a(LocalDate localDate, int i, MutableLiveData mutableLiveData) {
            this.i = localDate;
            this.j = i;
            this.k = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List<SportDataStat> list = (List) commonBackBean.getObj();
            HashMap map = new HashMap();
            LocalDate localDate = this.i;
            for (int i = 0; i < this.j; i++) {
                int iLengthOfMonth = localDate.lengthOfMonth();
                for (int i2 = 0; i2 < iLengthOfMonth; i2++) {
                    DailyActivityCalendarDayBean dailyActivityCalendarDayBean = new DailyActivityCalendarDayBean();
                    dailyActivityCalendarDayBean.setCalories(0);
                    dailyActivityCalendarDayBean.setSteps(0);
                    dailyActivityCalendarDayBean.setActives(0);
                    dailyActivityCalendarDayBean.setTimes(0);
                    dailyActivityCalendarDayBean.setCaloriesTarget(100);
                    dailyActivityCalendarDayBean.setStepsTarget(100);
                    dailyActivityCalendarDayBean.setActivesTarget(100);
                    dailyActivityCalendarDayBean.setTimesTarget(100);
                    dailyActivityCalendarDayBean.setDate(localDate);
                    map.put(localDate, dailyActivityCalendarDayBean);
                    localDate.plusDays(1L);
                }
            }
            if (list != null) {
                for (SportDataStat sportDataStat : list) {
                    LocalDate localDateOf = LocalDate.of(sportDataStat.getDate() / 10000, (sportDataStat.getDate() / 100) % 100, sportDataStat.getDate() % 100);
                    DailyActivityCalendarDayBean dailyActivityCalendarDayBean2 = new DailyActivityCalendarDayBean();
                    dailyActivityCalendarDayBean2.setCalories((int) (sportDataStat.getTotalCalories() / 1000));
                    dailyActivityCalendarDayBean2.setSteps(sportDataStat.getTotalSteps());
                    dailyActivityCalendarDayBean2.setActives(sportDataStat.getTotalMoveAboutTimes());
                    dailyActivityCalendarDayBean2.setTimes(sportDataStat.getTotalWorkoutMinutes());
                    dailyActivityCalendarDayBean2.setCaloriesTarget(sportDataStat.getCurrentDayCaloriesGoal() / 1000);
                    dailyActivityCalendarDayBean2.setStepsTarget(sportDataStat.getCurrentDayStepsGoal());
                    dailyActivityCalendarDayBean2.setActivesTarget(sportDataStat.getCurrentDayMoveAboutTimesGoal());
                    dailyActivityCalendarDayBean2.setTimesTarget(sportDataStat.getCurrentDayWorkoutGoal());
                    dailyActivityCalendarDayBean2.setDate(localDateOf);
                    dailyActivityCalendarDayBean2.setGoalComplete(sportDataStat.getDayGoalComplete());
                    map.put(localDateOf, dailyActivityCalendarDayBean2);
                }
            }
            this.k.postValue(map);
        }
    }

    public class b extends yv0<CommonBackBean> {
        public final /* synthetic */ LocalDate i;
        public final /* synthetic */ int j;
        public final /* synthetic */ MutableLiveData k;

        public b(LocalDate localDate, int i, MutableLiveData mutableLiveData) {
            this.i = localDate;
            this.j = i;
            this.k = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list;
            int i;
            HashMap map;
            LocalDate localDate;
            b bVar = this;
            List list2 = (List) commonBackBean.getObj();
            HashMap map2 = new HashMap();
            LocalDate localDatePlusMonths = bVar.i;
            int i2 = 0;
            int i3 = 0;
            while (i3 < bVar.j) {
                br4 br4Var = new br4();
                br4Var.k(i2);
                br4Var.n(i2);
                br4Var.m(i2);
                br4Var.o(i2);
                br4Var.l(i2);
                br4Var.j(localDatePlusMonths);
                br4Var.r(i2);
                br4Var.s(i2);
                br4Var.q(i2);
                br4Var.p(i2);
                br4Var.t(i2);
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    list = list2;
                    int i4 = i2;
                    int dayGoalComplete = i4;
                    int totalSteps = dayGoalComplete;
                    int totalCalories = totalSteps;
                    int totalWorkoutMinutes = totalCalories;
                    int totalMoveAboutTimes = totalWorkoutMinutes;
                    int i5 = totalMoveAboutTimes;
                    int i6 = i5;
                    int i7 = i6;
                    while (it.hasNext()) {
                        SportDataStat sportDataStat = (SportDataStat) it.next();
                        int i8 = i3;
                        int date = (sportDataStat.getDate() / 100) % 100;
                        Iterator it2 = it;
                        int date2 = sportDataStat.getDate() / 10000;
                        int monthValue = localDatePlusMonths.getMonthValue();
                        HashMap map3 = map2;
                        int year = localDatePlusMonths.getYear();
                        if (date == monthValue && date2 == year) {
                            totalSteps += sportDataStat.getTotalSteps();
                            localDate = localDatePlusMonths;
                            totalCalories += (int) (sportDataStat.getTotalCalories() / 1000);
                            totalWorkoutMinutes += sportDataStat.getTotalWorkoutMinutes();
                            totalMoveAboutTimes += sportDataStat.getTotalMoveAboutTimes();
                            if (sportDataStat.getTotalSteps() > 0 || ((int) (sportDataStat.getTotalCalories() / 1000)) > 0 || sportDataStat.getTotalWorkoutMinutes() > 0 || sportDataStat.getTotalMoveAboutTimes() > 0) {
                                i5++;
                            }
                            if (sportDataStat.getTotalSteps() > 0) {
                                i6++;
                            }
                            if (sportDataStat.getTotalCalories() > 1000) {
                                i7++;
                            }
                            if (sportDataStat.getTotalWorkoutMinutes() > 0) {
                                i4++;
                            }
                            if (sportDataStat.getTotalMoveAboutTimes() > 0) {
                                i2++;
                            }
                            dayGoalComplete += sportDataStat.getDayGoalComplete();
                        } else {
                            localDate = localDatePlusMonths;
                        }
                        localDatePlusMonths = localDate;
                        it = it2;
                        i3 = i8;
                        map2 = map3;
                    }
                    i = i3;
                    br4Var.k(dayGoalComplete);
                    br4Var.n(totalSteps);
                    br4Var.m(totalCalories);
                    br4Var.o(totalWorkoutMinutes);
                    br4Var.l(totalMoveAboutTimes);
                    br4Var.r(i5);
                    br4Var.s(i6);
                    br4Var.q(i7);
                    br4Var.p(i2);
                    br4Var.t(i4);
                    map = map2;
                } else {
                    list = list2;
                    i = i3;
                    map = map2;
                }
                map.put(localDatePlusMonths, br4Var);
                localDatePlusMonths = localDatePlusMonths.plusMonths(1L);
                i3 = i + 1;
                map2 = map;
                list2 = list;
                i2 = 0;
                bVar = this;
            }
            bVar.k.postValue(map2);
        }
    }

    public void a(MutableLiveData<Map<LocalDate, DailyActivityCalendarDayBean>> mutableLiveData) {
        LocalDate localDateOf = LocalDate.of(2019, 1, 1);
        long epochMilli = localDateOf.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        int iB = u45.INSTANCE.b(localDateOf, LocalDate.now()) + 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(hnh.l().p("daily_step_sport_mode", -2));
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new a(localDateOf, iB, mutableLiveData));
    }

    public void b(MutableLiveData<Map<LocalDate, br4>> mutableLiveData) {
        LocalDate localDateOf = LocalDate.of(2019, 1, 1);
        long epochMilli = localDateOf.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        int iB = u45.INSTANCE.b(localDateOf, LocalDate.now()) + 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(hnh.l().p("daily_step_sport_mode", -2));
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new b(localDateOf, iB, mutableLiveData));
    }

    public void c(@NonNull String str) {
    }
}
