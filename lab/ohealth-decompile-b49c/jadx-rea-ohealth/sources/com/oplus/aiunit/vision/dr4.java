package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

/* loaded from: classes10.dex */
public class dr4 {
    public ocd<DailyActivityDayBean> b(String str, LocalDate localDate, int i) {
        f2b.c("DailyActivityCardRepository", "fetchDayData() called with: ssoid = [" + str + "], date = [" + localDate + "], sportMode = [" + i + "]");
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        long epochMilli = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = localDateTimeAtStartOfDay.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(epochMilli2);
        dataReadOption.setReadSportMode(i);
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.cr4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.d((CommonBackBean) obj);
            }
        });
    }

    public DailyActivityDayBean c() {
        DailyActivityDayBean dailyActivityDayBean = new DailyActivityDayBean();
        dailyActivityDayBean.setCurrentCalorie(0);
        dailyActivityDayBean.setCurrentStep(0);
        dailyActivityDayBean.setCurrentActive(0);
        dailyActivityDayBean.setCurrentTime(0);
        dailyActivityDayBean.setTargetCalorie(300);
        dailyActivityDayBean.setTargetStep(8000);
        dailyActivityDayBean.setTargetActive(12);
        dailyActivityDayBean.setTargetTime(30);
        return dailyActivityDayBean;
    }

    public final /* synthetic */ DailyActivityDayBean d(CommonBackBean commonBackBean) throws Throwable {
        List list = (List) commonBackBean.getObj();
        DailyActivityDayBean dailyActivityDayBean = new DailyActivityDayBean();
        if (list == null || list.isEmpty()) {
            f2b.g("DailyActivityCardRepository", "fetchDayData is null");
            DailyActivityDayBean dailyActivityDayBeanC = c();
            dailyActivityDayBeanC.setTargetStep(0);
            return dailyActivityDayBeanC;
        }
        SportDataStat sportDataStat = (SportDataStat) list.get(0);
        dailyActivityDayBean.setCurrentCalorie((int) (sportDataStat.getTotalCalories() / 1000));
        dailyActivityDayBean.setCurrentStep(sportDataStat.getTotalSteps());
        dailyActivityDayBean.setCurrentActive(sportDataStat.getTotalMoveAboutTimes());
        dailyActivityDayBean.setCurrentTime(sportDataStat.getTotalWorkoutMinutes());
        dailyActivityDayBean.setTargetCalorie(sportDataStat.getCurrentDayCaloriesGoal() / 1000);
        dailyActivityDayBean.setTargetStep(sportDataStat.getCurrentDayStepsGoal());
        dailyActivityDayBean.setTargetActive(sportDataStat.getCurrentDayMoveAboutTimesGoal());
        dailyActivityDayBean.setTargetTime(sportDataStat.getCurrentDayWorkoutGoal());
        return dailyActivityDayBean;
    }
}
