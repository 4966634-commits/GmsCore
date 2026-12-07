package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class cel {
    public static final String a = "cel";

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g(cel.a, "fetch step day stat data error, msg : " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            String str = cel.a;
            f2b.o(str, "fetch step day stat data end： errorCode " + commonBackBean.getErrorCode());
            List<SportDataStat> list = (List) commonBackBean.getObj();
            ArrayList arrayList = new ArrayList();
            if (list == null) {
                f2b.o(str, "step day stat data list is null");
                new ArrayList();
                SportDataStat sportDataStat = new SportDataStat();
                sportDataStat.setTotalSteps(0);
                sportDataStat.setCurrentDayStepsGoal(8000);
                arrayList.add(sportDataStat);
            } else {
                f2b.o(str, "step day stat data list : " + list.toString());
                SportDataStat sportDataStat2 = new SportDataStat();
                for (SportDataStat sportDataStat3 : list) {
                    sportDataStat2.setTotalSteps(sportDataStat2.getTotalSteps() + sportDataStat3.getTotalSteps());
                    sportDataStat2.setTotalDistance(sportDataStat2.getTotalDistance() + sportDataStat3.getTotalDistance());
                    sportDataStat2.setTotalCalories(sportDataStat2.getTotalCalories() + sportDataStat3.getTotalCalories());
                    sportDataStat2.setTotalDuration(sportDataStat2.getTotalDuration() + sportDataStat3.getTotalDuration());
                    if (sportDataStat3.getStepsGoalComplete() == 1) {
                        sportDataStat2.setStepsGoalComplete(sportDataStat2.getStepsGoalComplete() + 1);
                    }
                }
                if (list.size() == 1) {
                    sportDataStat2.setCurrentDayStepsGoal(((SportDataStat) list.get(0)).getCurrentDayStepsGoal());
                }
                sportDataStat2.setTotalSteps(Math.min(sportDataStat2.getTotalSteps() / list.size(), 99999));
                sportDataStat2.setTotalCalories(sportDataStat2.getTotalCalories() / list.size());
                arrayList.add(sportDataStat2);
            }
            this.i.postValue(arrayList);
        }
    }

    public class b extends yv0<List<TimeStampedData>> {
        public final /* synthetic */ MutableLiveData i;

        public b(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<TimeStampedData> list) {
            f2b.c(cel.a, "fetch step history data end, result : " + list.toString());
            this.i.postValue(list);
        }
    }

    public static /* synthetic */ List a(int i, CommonBackBean commonBackBean) {
        ArrayList arrayList = new ArrayList();
        List<SportDataStat> list = (List) commonBackBean.getObj();
        if (list == null) {
            f2b.o(a, "step stat history data list is null");
            return arrayList;
        }
        if (list.isEmpty()) {
            f2b.o(a, "step history data list is empty");
            return arrayList;
        }
        for (SportDataStat sportDataStat : list) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(h55.a(sportDataStat.getDate()));
            timeStampedData.setY(sportDataStat.getTotalSteps() > 99999 ? 99999.0f : sportDataStat.getTotalSteps());
            boolean z = false;
            if (i != 4 ? sportDataStat.getTotalSteps() >= sportDataStat.getCurrentDayStepsGoal() : sportDataStat.getStepsGoalComplete() > 0) {
                z = true;
            }
            if (ml0.o(v9k.a())) {
                timeStampedData.setGradientColor(z ? new HealthGradientColor(v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_start), v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_end)) : new HealthGradientColor(v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_not_achieve_goal_start_night), v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_not_achieve_goal_end_night)));
            } else {
                timeStampedData.setGradientColor(z ? new HealthGradientColor(v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_start), v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_end)) : new HealthGradientColor(v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_not_achieve_goal_start), v9k.a().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_not_achieve_goal_end)));
            }
            f2b.c(a, timeStampedData.getGradientColor().toString());
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    public void b(MutableLiveData<List<SportDataStat>> mutableLiveData, long j, long j2) {
        f2b.o(a, "fetch step day stat data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setGroupUnitType(4);
        if (j < h55.r(System.currentTimeMillis())) {
            dataReadOption.setReadSportMode(-2);
        } else if (hnh.l().h("open_phone_step_counter", true)) {
            dataReadOption.setReadSportMode(-4);
        } else {
            dataReadOption.setReadSportMode(-3);
        }
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new a(mutableLiveData));
    }

    public void c(final int i, MutableLiveData<List<TimeStampedData>> mutableLiveData, long j, long j2) {
        f2b.o(a, "fetch step stat history data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setAggregateType(-1);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setGroupUnitType(i);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.bel
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return cel.a(i, (CommonBackBean) obj);
            }
        }).D0(mqh.d()).subscribe(new b(mutableLiveData));
    }
}
