package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class ltb extends nb1 {
    public static final String d = "ltb";

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MedalListBean i;
        public final /* synthetic */ List j;
        public final /* synthetic */ List k;
        public final /* synthetic */ CountDownLatch l;

        public a(MedalListBean medalListBean, List list, List list2, CountDownLatch countDownLatch) {
            this.i = medalListBean;
            this.j = list;
            this.k = list2;
            this.l = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                Iterator it = list.iterator();
                int currentDayStepsGoal = 0;
                while (it.hasNext()) {
                    currentDayStepsGoal += ((SportDataStat) it.next()).getCurrentDayStepsGoal();
                }
                if (currentDayStepsGoal == cao.e(this.i.getCode()) && cao.a(this.i)) {
                    if (k48.k().l()) {
                        this.j.add(cao.c(this.i, String.valueOf(currentDayStepsGoal), 1));
                        this.k.add(this.i);
                    } else {
                        f2b.o(ltb.d, "MedalNotificationHelper");
                        new rmb(jf8.a(), this.i.getName());
                    }
                }
            }
            this.l.countDown();
        }
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) throws InterruptedException {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        String ssoid = bm.a().getSsoid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - ((iE - 1) * 86400000);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(jCurrentTimeMillis);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setAggregateType(-1);
        dataReadOption.setGroupUnitType(7);
        dataReadOption.setSortOrder(0);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(medalListBeanG, list, list2, countDownLatch));
        try {
            countDownLatch.await(200L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            f2b.g(d, e.toString());
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_all_sportup");
    }
}
