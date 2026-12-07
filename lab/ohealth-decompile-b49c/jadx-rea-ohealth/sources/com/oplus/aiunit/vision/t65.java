package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes7.dex */
public class t65 {
    public static final String a = "t65";

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.c(t65.a, "queryStepData onError errorMsg : " + th.getMessage());
            this.i.postValue(t65.this.d(null, 24));
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() == 0) {
                List<SportDataDetail> list = (List) commonBackBean.getObj();
                if (commonBackBean.getObj() == null || list.isEmpty()) {
                    f2b.c(t65.a, "queryStepData Fail");
                    this.i.postValue(t65.this.d(null, 24));
                } else {
                    f2b.c(t65.a, "queryStepData Success:");
                    ArrayList arrayList = new ArrayList();
                    for (SportDataDetail sportDataDetail : list) {
                        TimeStampedData timeStampedData = new TimeStampedData();
                        timeStampedData.setTimestamp(sportDataDetail.getStartTimestamp());
                        timeStampedData.setY(sportDataDetail.getSteps());
                        timeStampedData.setGradientColor(new HealthGradientColor(v9k.a().getResources().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_start), v9k.a().getResources().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_step_achieve_goal_end)));
                        arrayList.add(timeStampedData);
                    }
                    this.i.postValue(t65.this.d(arrayList, 24));
                }
            } else {
                f2b.c(t65.a, "queryStepData error " + commonBackBean.getErrorCode());
                this.i.postValue(t65.this.d(null, 24));
            }
            f2b.c(t65.a, "queryStepData finish");
        }
    }

    public static /* synthetic */ int a(TimeStampedData timeStampedData, TimeStampedData timeStampedData2) {
        long timestamp = timeStampedData.getTimestamp();
        long timestamp2 = timeStampedData2.getTimestamp();
        if (timestamp > timestamp2) {
            return 1;
        }
        return timestamp < timestamp2 ? -1 : 0;
    }

    public final List<TimeStampedData> d(List<TimeStampedData> list, int i) {
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            list.add(new TimeStampedData(System.currentTimeMillis(), 0.0f));
        }
        ArrayList arrayList = new ArrayList();
        long jK = i55.k(System.currentTimeMillis()) + 90000000;
        long jMin = jK - (i * 3600000);
        if (!list.isEmpty()) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.s65
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return t65.a((TimeStampedData) obj, (TimeStampedData) obj2);
                }
            });
            jMin = Math.min(jMin, i55.k(list.get(0).getTimestamp()));
        }
        for (long j = jMin; j < jK; j += 3600000) {
            arrayList.add(new TimeStampedData(j, 0.0f));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.set((int) ((list.get(i2).getTimestamp() - jMin) / 3600000), list.get(i2));
        }
        return arrayList;
    }

    public void e(MutableLiveData<List<TimeStampedData>> mutableLiveData, long j, long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1001);
        dataReadOption.setGroupUnitType(3);
        dataReadOption.setReadSportMode(-2);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new a(mutableLiveData));
    }
}
