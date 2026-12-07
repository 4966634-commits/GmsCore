package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class hv4 {

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ List i;
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ CountDownLatch l;

        public a(List list, long j, long j2, CountDownLatch countDownLatch) {
            this.i = list;
            this.j = j;
            this.k = j2;
            this.l = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            this.i.addAll((List) commonBackBean.getObj());
            f2b.b("getAccomplishDays: startTimeStamp: " + h55.i(this.j) + ",endTimeStamp: " + h55.i(System.currentTimeMillis()) + ",cost: " + (System.currentTimeMillis() - this.k));
            this.l.countDown();
        }
    }

    public static boolean[] a(long j) {
        return b(j, 200L);
    }

    public static boolean[] b(long j, long j2) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        String ssoid = bm.a().getSsoid();
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(-3);
        dataReadOption.setDataTable(1002);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(arrayList, j, System.currentTimeMillis(), countDownLatch));
        try {
            countDownLatch.await(j2, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            f2b.g("DailySportAccomplishUtil", e.toString());
        }
        return d(arrayList);
    }

    public static boolean c(SportDataStat sportDataStat) {
        return sportDataStat.getTotalSteps() >= sportDataStat.getCurrentDayStepsGoal() && sportDataStat.getTotalCalories() >= ((long) sportDataStat.getCurrentDayCaloriesGoal()) && sportDataStat.getTotalMoveAboutTimes() >= 12 && sportDataStat.getTotalWorkoutMinutes() >= 30;
    }

    public static boolean[] d(List<SportDataStat> list) {
        if (list == null || list.size() <= 0) {
            return new boolean[1];
        }
        boolean[] zArr = new boolean[list.size()];
        for (int i = 0; i < list.size(); i++) {
            if (c(list.get(i))) {
                zArr[i] = true;
            }
        }
        return zArr;
    }
}
